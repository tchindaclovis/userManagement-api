package com.clovis.userManagement.services;

import com.clovis.userManagement.dtos.SignupRequest;
import com.clovis.userManagement.dtos.UpdateUserRequest;
import com.clovis.userManagement.dtos.UserDTO;
import jakarta.validation.Valid;

public interface AuthService {
    UserDTO registerUser(@Valid SignupRequest request);

    UserDTO updateUser(Long userId, UpdateUserRequest request);
}
