package org.example.service;

import org.example.dto.QuestionDTO;

import java.util.List;
import java.util.Optional;

public interface QuestionService {
    QuestionDTO create(QuestionDTO d);

    Optional<QuestionDTO> get(Long id);

    List<QuestionDTO> list();

    Optional<QuestionDTO> update(Long id, QuestionDTO d);

    void delete(Long id);
}
