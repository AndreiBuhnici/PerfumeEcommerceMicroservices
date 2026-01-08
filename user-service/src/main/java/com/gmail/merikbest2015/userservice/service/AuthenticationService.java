package com.gmail.merikbest2015.userservice.service;

import com.gmail.merikbest2015.userservice.domain.User;

import java.util.Map;

public interface AuthenticationService {
    Map<String, Object> login(String email, String password);
    String registerUser(User user, String captcha, String password2);
    String activateUser(String code);
    String getEmailByPasswordResetCode(String code);
    String sendPasswordResetCode(String email);
    String passwordReset(String email, String password, String password2);
}
