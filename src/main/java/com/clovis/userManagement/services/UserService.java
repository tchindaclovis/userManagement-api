package com.clovis.userManagement.services;

import com.clovis.userManagement.dtos.UserDTO;
import com.clovis.userManagement.dtos.UserResponse;

public interface UserService {
    UserResponse getAllUsers();

    UserDTO deleteUser(Long userId);

    UserDTO getUserById(Long userId);

    UserDTO updateUserRole(Long userId, String roleName);


}
