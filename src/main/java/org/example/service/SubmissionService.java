package org.example.service;

import org.example.dto.SubmissionDTO;

import java.util.List;
import java.util.Optional;

public interface SubmissionService {
    SubmissionDTO create(SubmissionDTO d);

    Optional<SubmissionDTO> get(Long id);

    List<SubmissionDTO> list();

    Optional<SubmissionDTO> update(Long id, SubmissionDTO d);

    void delete(Long id);
}
