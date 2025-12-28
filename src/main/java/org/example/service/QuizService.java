package org.example.service;

import org.example.dto.QuizDTO;

import java.util.List;
import java.util.Optional;

public interface QuizService {
    QuizDTO create(QuizDTO d);

    Optional<QuizDTO> get(Long id);

    List<QuizDTO> list();

    Optional<QuizDTO> update(Long id, QuizDTO d);

    void delete(Long id);
}
