package org.example.service;

import org.example.dto.CourseReviewDTO;

import java.util.List;
import java.util.Optional;

public interface CourseReviewService {
    CourseReviewDTO create(CourseReviewDTO d);

    Optional<CourseReviewDTO> get(Long id);

    List<CourseReviewDTO> list();

    Optional<CourseReviewDTO> update(Long id, CourseReviewDTO d);

    void delete(Long id);
}
