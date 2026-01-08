package com.gmail.merikbest2015.userservice.controller;

import com.gmail.merikbest2015.userservice.dto.HeaderResponse;
import com.gmail.merikbest2015.userservice.dto.user.BaseUserResponse;
import com.gmail.merikbest2015.userservice.dto.user.UpdateUserRequest;
import com.gmail.merikbest2015.userservice.dto.user.UserResponse;
import com.gmail.merikbest2015.userservice.mapper.UserMapper;
import com.gmail.merikbest2015.userservice.security.JwtProvider;
import com.gmail.merikbest2015.userservice.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

import static com.gmail.merikbest2015.userservice.constants.PathConstants.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(API_V1_USERS)
public class UserController {

    private final UserMapper userMapper;
    private final JwtProvider jwtProvider;

    @GetMapping
    public ResponseEntity<UserResponse> getUserInfo(@AuthenticationPrincipal UserPrincipal user) {
        return ResponseEntity.ok(userMapper.getUserInfo(user.getEmail()));
    }

    @PutMapping
    public ResponseEntity<UserResponse> updateUserInfo(@AuthenticationPrincipal UserPrincipal user,
                                                       @Valid @RequestBody UpdateUserRequest request,
                                                       BindingResult bindingResult) {
        return ResponseEntity.ok(userMapper.updateUserInfo(user.getEmail(), request, bindingResult));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping(USER_BY_ID)
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(userMapper.getUserById(userId));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping(USER_ALL)
    public ResponseEntity<List<BaseUserResponse>> getAllUsers(@PageableDefault(size = 10) Pageable pageable) {
        HeaderResponse<BaseUserResponse> response = userMapper.getAllUsers(pageable);
        return ResponseEntity.ok().headers(response.getHeaders()).body(response.getItems());
    }

    // Internal endpoints for other services
    @GetMapping(INTERNAL + BY_EMAIL)
    public ResponseEntity<UserResponse> getUserByEmail(@RequestParam String email) {
        return ResponseEntity.ok(userMapper.getUserInfo(email));
    }

    @GetMapping(INTERNAL + VALIDATE_TOKEN)
    public ResponseEntity<Boolean> validateToken(@RequestParam String token) {
        try {
            return ResponseEntity.ok(jwtProvider.validateToken(token));
        } catch (Exception e) {
            return ResponseEntity.ok(false);
        }
    }

    @GetMapping(INTERNAL + "/all")
    public ResponseEntity<List<UserResponse>> getAllUsersInternal() {
        return ResponseEntity.ok(userMapper.getAllUsers());
    }
}
