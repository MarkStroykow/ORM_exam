package org.example.service;

import org.example.dao.User;
import org.example.dto.CreateUserDTO;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class UserServiceImpl implements UserService {
    private final UserRepository repo;

    UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public CreateUserDTO create(CreateUserDTO d) {
        User u = new User();
        u.setName(d.name);
        u.setEmail(d.email);
        u.setRole(d.role);
        repo.save(u);
        return CreateUserDTO.from(u);
    }

    public Optional<CreateUserDTO> get(Long id) {
        return repo.findById(id).map(CreateUserDTO::from);
    }

    public List<CreateUserDTO> list() {
        return repo.findAll().stream().map(CreateUserDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<CreateUserDTO> update(Long id, CreateUserDTO d) {
        return repo.findById(id).map(u -> {
            if (d.name != null) u.setName(d.name);
            if (d.email != null) u.setEmail(d.email);
            if (d.role != null) u.setRole(d.role);
            repo.save(u);
            return CreateUserDTO.from(u);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
