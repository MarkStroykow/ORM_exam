package org.example.service;

import org.example.dto.ProfileDTO;

import java.util.List;
import java.util.Optional;

public interface ProfileService {
    ProfileDTO create(ProfileDTO d);

    Optional<ProfileDTO> get(Long id);

    List<ProfileDTO> list();

    Optional<ProfileDTO> update(Long id, ProfileDTO d);

    void delete(Long id);
}
