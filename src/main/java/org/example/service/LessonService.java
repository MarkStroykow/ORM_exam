package org.example.service;

import org.example.dto.LessonDTO;

import java.util.List;
import java.util.Optional;

public interface LessonService {
    LessonDTO create(LessonDTO d);

    Optional<LessonDTO> get(Long id);

    List<LessonDTO> list();

    Optional<LessonDTO> update(Long id, LessonDTO d);

    void delete(Long id);
}
