package org.example.service;

import org.example.dto.AnswerOptionDTO;

import java.util.List;
import java.util.Optional;

public interface AnswerOptionService {
    AnswerOptionDTO create(AnswerOptionDTO d);

    Optional<AnswerOptionDTO> get(Long id);

    List<AnswerOptionDTO> list();

    Optional<AnswerOptionDTO> update(Long id, AnswerOptionDTO d);

    void delete(Long id);
}
