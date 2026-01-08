package com.gmail.merikbest2015.userservice.service;

import com.gmail.merikbest2015.userservice.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    User getUserById(Long userId);
    User getUserInfo(String email);
    Page<User> getAllUsers(Pageable pageable);
    List<User> getAllUsers();
    User updateUserInfo(String email, User user);
}
