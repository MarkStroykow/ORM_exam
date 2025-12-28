package org.example.service;

import org.example.dao.Category;
import org.example.dao.Course;
import org.example.dto.CategoryDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.CategoryRepository;
import org.example.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository repo;
    private final CourseRepository courseRepo;

    CategoryServiceImpl(CategoryRepository repo, CourseRepository courseRepo) {
        this.repo = repo;
        this.courseRepo = courseRepo;
    }

    @Transactional
    public CategoryDTO create(CategoryDTO d) {
        Category c = new Category();
        c.setName(d.name);
        if (d.courseId != null) {
            Course course = courseRepo.findById(d.courseId).orElseThrow(
                    () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
            );
            c.setCourse(course);
        }
        repo.save(c);
        return CategoryDTO.from(c);
    }

    public Optional<CategoryDTO> get(Long id) {
        return repo.findById(id).map(CategoryDTO::from);
    }

    public List<CategoryDTO> list() {
        return repo.findAll().stream().map(CategoryDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<CategoryDTO> update(Long id, CategoryDTO d) {
        return repo.findById(id).map(c -> {
            if (d.name != null) c.setName(d.name);
            if (d.courseId != null) {
                Course course = courseRepo.findById(d.courseId).orElseThrow(
                        () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
                );
                c.setCourse(course);
            }
            repo.save(c);
            return CategoryDTO.from(c);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
