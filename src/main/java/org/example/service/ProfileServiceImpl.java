package org.example.service;

import org.example.dao.Profile;
import org.example.dao.User;
import org.example.dto.ProfileDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.ProfileRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class ProfileServiceImpl implements ProfileService {
    private final ProfileRepository repo;
    private final UserRepository userRepo;

    ProfileServiceImpl(ProfileRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    @Transactional
    public ProfileDTO create(ProfileDTO d) {
        Profile p = new Profile();
        p.setBio(d.bio);
        p.setAvatarURL(d.avatarURL);
        if (d.userId != null) {
            User u = userRepo.findById(d.userId).orElseThrow(
                    () -> new EntityNotFoundException("User with id " + d.userId + " not found")
            );
            p.setUser(u);
        }
        repo.save(p);
        return ProfileDTO.from(p);
    }

    public Optional<ProfileDTO> get(Long id) {
        return repo.findById(id).map(ProfileDTO::from);
    }

    public List<ProfileDTO> list() {
        return repo.findAll().stream().map(ProfileDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<ProfileDTO> update(Long id, ProfileDTO d) {
        return repo.findById(id).map(p -> {
            if (d.bio != null) p.setBio(d.bio);
            if (d.avatarURL != null) p.setAvatarURL(d.avatarURL);
            if (d.userId != null) {
                User u = userRepo.findById(d.userId).orElseThrow(
                        () -> new EntityNotFoundException("User with id " + d.userId + " not found")
                );
                p.setUser(u);
            }
            repo.save(p);
            return ProfileDTO.from(p);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
