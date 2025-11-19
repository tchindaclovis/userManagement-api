package com.clovis.userManagement.repositories;

import com.clovis.userManagement.model.AppRole;
import com.clovis.userManagement.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(AppRole appRole);

}
