package com.gmail.merikbest2015.userservice.service.impl;

import com.gmail.merikbest2015.userservice.domain.User;
import com.gmail.merikbest2015.userservice.dto.CaptchaResponse;
import com.gmail.merikbest2015.userservice.dto.MailRequest;
import com.gmail.merikbest2015.userservice.enums.AuthProvider;
import com.gmail.merikbest2015.userservice.enums.Role;
import com.gmail.merikbest2015.userservice.exception.ApiRequestException;
import com.gmail.merikbest2015.userservice.exception.EmailException;
import com.gmail.merikbest2015.userservice.exception.PasswordConfirmationException;
import com.gmail.merikbest2015.userservice.exception.PasswordException;
import com.gmail.merikbest2015.userservice.repository.UserRepository;
import com.gmail.merikbest2015.userservice.security.JwtProvider;
import com.gmail.merikbest2015.userservice.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.gmail.merikbest2015.userservice.constants.ErrorMessage.*;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private static final Logger log = LoggerFactory.getLogger(AuthenticationServiceImpl.class);

    private final AuthenticationManager authenticationManager;
    private final RestTemplate restTemplate;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Value("${app_hostname}")
    private String hostname;

    @Value("${recaptcha.secret}")
    private String secret;

    @Value("${recaptcha.url}")
    private String captchaUrl;

    @Value("${notificationServiceHost}")
    private String notificationServiceHost;

    @Override
    public Map<String, Object> login(String email, String password) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new ApiRequestException(EMAIL_NOT_FOUND, HttpStatus.NOT_FOUND));
            String userRole = user.getRoles().iterator().next().name();
            String token = jwtProvider.createToken(email, userRole);
            Map<String, Object> response = new HashMap<>();
            response.put("user", user);
            response.put("token", token);
            return response;
        } catch (AuthenticationException e) {
            throw new ApiRequestException(INCORRECT_PASSWORD, HttpStatus.FORBIDDEN);
        }
    }

    @Override
    @Transactional
    public String registerUser(User user, String captcha, String password2) {
        String url = String.format(captchaUrl, secret, captcha);
        restTemplate.postForObject(url, Collections.emptyList(), CaptchaResponse.class);

        if (user.getPassword() != null && !user.getPassword().equals(password2)) {
            throw new PasswordException(PASSWORDS_DO_NOT_MATCH);
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new EmailException(EMAIL_IN_USE);
        }
        user.setRoles(Collections.singleton(Role.USER));
        user.setProvider(AuthProvider.LOCAL);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // For development: activate user directly without email verification
        user.setActive(true);
        user.setActivationCode(null);
        userRepository.save(user);

        // Optionally try to send welcome email, but don't fail if it doesn't work
        Map<String, Object> attributes = new HashMap<>();
        attributes.put("firstName", user.getFirstName());
        attributes.put("registrationUrl", "http://" + hostname + "/login");

        sendEmail(user.getEmail(), "Welcome!", "registration-template", attributes);

        return "User successfully registered.";
    }

    @Override
    public String getEmailByPasswordResetCode(String code) {
        return userRepository.getEmailByPasswordResetCode(code)
                .orElseThrow(() -> new ApiRequestException(INVALID_PASSWORD_CODE, HttpStatus.BAD_REQUEST));
    }

    @Override
    @Transactional
    public String sendPasswordResetCode(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiRequestException(EMAIL_NOT_FOUND, HttpStatus.NOT_FOUND));
        user.setPasswordResetCode(UUID.randomUUID().toString());
        userRepository.save(user);

        Map<String, Object> attributes = new HashMap<>();
        attributes.put("resetUrl", "http://" + hostname + "/reset/" + user.getPasswordResetCode());

        sendEmail(user.getEmail(), "Password reset", "password-reset-template", attributes);
        return "Reset password code is send to your E-mail";
    }

    @Override
    @Transactional
    public String passwordReset(String email, String password, String password2) {
        if (StringUtils.isEmpty(password2)) {
            throw new PasswordConfirmationException(EMPTY_PASSWORD_CONFIRMATION);
        }
        if (password != null && !password.equals(password2)) {
            throw new PasswordException(PASSWORDS_DO_NOT_MATCH);
        }
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiRequestException(EMAIL_NOT_FOUND, HttpStatus.NOT_FOUND));
        user.setPassword(passwordEncoder.encode(password));
        user.setPasswordResetCode(null);
        userRepository.save(user);
        return "Password successfully changed!";
    }

    @Override
    @Transactional
    public String activateUser(String code) {
        User user = userRepository.findByActivationCode(code)
                .orElseThrow(() -> new ApiRequestException(ACTIVATION_CODE_NOT_FOUND, HttpStatus.NOT_FOUND));
        user.setActivationCode(null);
        user.setActive(true);
        userRepository.save(user);
        return "User successfully activated.";
    }


    private void sendEmail(String to, String subject, String template, Map<String, Object> attributes) {
        MailRequest mailRequest = new MailRequest();
        mailRequest.setTo(to);
        mailRequest.setSubject(subject);
        mailRequest.setTemplate(template);
        mailRequest.setAttributes(attributes);

        String token = jwtProvider.createMailToken();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<MailRequest> entity = new HttpEntity<>(mailRequest, headers);
        String mailUrl = "http://" + notificationServiceHost + "/api/v1/notification/mail";

        // Send POST request
        ResponseEntity<Void> responseEntity = restTemplate.postForEntity(mailUrl, entity, Void.class);

        if (responseEntity.getStatusCode() != HttpStatus.ACCEPTED){
            throw new ApiRequestException(MAIL_NOT_SENT, HttpStatus.NOT_FOUND);
        }
    }
}
