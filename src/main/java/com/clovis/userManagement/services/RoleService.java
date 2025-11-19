package com.clovis.userManagement.services;

import com.clovis.userManagement.dtos.UserRoleDTO;

import java.util.List;

public interface RoleService {
    List<UserRoleDTO> getAllUserRoles();
}
