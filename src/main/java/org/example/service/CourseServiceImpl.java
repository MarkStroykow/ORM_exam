package org.example.service;

import org.example.controller.CourseController;
import org.example.dao.Category;
import org.example.dao.Course;
import org.example.dao.Tag;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.CategoryRepository;
import org.example.repository.CourseRepository;
import org.example.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final TagRepository tagRepository;
    private final CategoryRepository categoryRepository;

    CourseServiceImpl(CourseRepository courseRepository,
                      TagRepository tagRepository,
                      CategoryRepository categoryRepository) {
        this.courseRepository = courseRepository;
        this.tagRepository = tagRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public CourseController.CourseDTO create(CourseController.CourseDTO dto) {
        Course c = new Course();
        c.setTitle(dto.title);
        c.setDescription(dto.description);
        c.setDuration(dto.duration);
        c.setStartDate(dto.startDate);

        // tags
        if (dto.tagIds != null && !dto.tagIds.isEmpty()) {
            Set<Tag> tags = new HashSet<>(tagRepository.findAllById(dto.tagIds));
            c.setTags(tags);
        }

        courseRepository.save(c);

        // category (Category is owner of relation)
        if (dto.categoryId != null) {
            Category cat = categoryRepository.findById(dto.categoryId)
                    .orElseThrow(
                            () -> new EntityNotFoundException("Category with id " + dto.categoryId + " not found")
                    );
            cat.setCourse(c);
            categoryRepository.save(cat);
        }

        return CourseController.CourseDTO.fromEntity(c);
    }

    @Override
    public Optional<CourseController.CourseDTO> get(Long id) {
        return courseRepository.findById(id).map(CourseController.CourseDTO::fromEntity);
    }

    @Override
    public List<CourseController.CourseDTO> list() {
        return courseRepository.findAll().stream()
                .map(CourseController.CourseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Optional<CourseController.CourseDTO> update(Long id, CourseController.CourseDTO dto) {
        return courseRepository.findById(id).map(existing -> {
            if (dto.title != null) existing.setTitle(dto.title);
            if (dto.description != null) existing.setDescription(dto.description);
            if (dto.duration != null) existing.setDuration(dto.duration);
            if (dto.startDate != null) existing.setStartDate(dto.startDate);

            if (dto.tagIds != null) {
                Set<Tag> tags = new HashSet<>(tagRepository.findAllById(dto.tagIds));
                existing.setTags(tags);
            }

            courseRepository.save(existing);

            if (dto.categoryId != null) {
                Category cat = categoryRepository.findById(dto.categoryId)
                        .orElseThrow(
                                () -> new EntityNotFoundException("Category with id " + dto.categoryId + " not found")
                        );
                cat.setCourse(existing);
                categoryRepository.save(cat);
            }

            return CourseController.CourseDTO.fromEntity(existing);
        });
    }

    @Override
    @Transactional
    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}
