package org.example.controller;

import jakarta.validation.Valid;
import org.example.dao.Profile;
import org.example.dao.User;
import org.example.dto.CreateUserDTO;
import org.example.dto.UpdateProfileDTO;
import org.example.repository.ProfileRepository;
import org.example.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    public UserController(UserRepository userRepository, ProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    @PostMapping("/create")
    public ResponseEntity<User> createUser(
            @RequestBody @Valid CreateUserDTO dto
    ) {
        return ResponseEntity.ok(userRepository.save(new User(dto.name, dto.email, dto.role)));
    }

    @PostMapping("/{userID}/bio")
    public ResponseEntity<User> addBio(
            @PathVariable Long userID,
            @RequestBody UpdateProfileDTO dto
    ) {
        profileRepository.findById(userID).ifPresent(profile -> {
            profile.setBio(dto.bio);
            profile.setAvatarURL(dto.avatarURL);
            profileRepository.save(profile);
        });
        return ResponseEntity.ok(userRepository.findById(userID).orElse(null));
    }
}
