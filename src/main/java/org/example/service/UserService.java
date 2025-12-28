package org.example.service;

import org.example.dto.CreateUserDTO;

import java.util.List;
import java.util.Optional;

public interface UserService {
    CreateUserDTO create(CreateUserDTO d);

    Optional<CreateUserDTO> get(Long id);

    List<CreateUserDTO> list();

    Optional<CreateUserDTO> update(Long id, CreateUserDTO d);

    void delete(Long id);
}
