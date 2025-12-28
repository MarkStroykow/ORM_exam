package org.example.service;

import org.example.controller.CourseController;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    CourseController.CourseDTO create(CourseController.CourseDTO dto);

    Optional<CourseController.CourseDTO> get(Long id);

    List<CourseController.CourseDTO> list();

    Optional<CourseController.CourseDTO> update(Long id, CourseController.CourseDTO dto);

    void delete(Long id);
}
