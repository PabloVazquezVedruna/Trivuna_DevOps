package com.trivuna.domain.port.out;

import com.trivuna.domain.model.Role;

import java.util.Optional;

public interface RoleRepositoryPort {
    Optional<Role> findById(Long id);

    Optional<Role> findByName(String name);
}
