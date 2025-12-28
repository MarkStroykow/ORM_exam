package org.example.service;

import org.example.dto.QuizSubmissionDTO;

import java.util.List;
import java.util.Optional;

public interface QuizSubmissionService {
    QuizSubmissionDTO create(QuizSubmissionDTO d);

    Optional<QuizSubmissionDTO> get(Long id);

    List<QuizSubmissionDTO> list();

    Optional<QuizSubmissionDTO> update(Long id, QuizSubmissionDTO d);

    void delete(Long id);
}
