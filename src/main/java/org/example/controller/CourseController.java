package org.example.controller;

import org.example.dao.Course;
import org.example.dao.Tag;
import org.example.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<CourseDTO> create(@RequestBody CourseDTO dto) {
        return ResponseEntity.ok(courseService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> get(@PathVariable Long id) {
        return courseService.get(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<CourseDTO>> list() {
        return ResponseEntity.ok(courseService.list());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDTO> update(@PathVariable Long id, @RequestBody CourseDTO dto) {
        return courseService.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    public static class CourseDTO {
        public Long id;
        public String title;
        public String description;
        public String duration;
        public Date startDate;
        public Long teacherId; // not managed here
        public Long categoryId; // Category owns 1-1
        public Set<Long> tagIds;

        public static CourseDTO fromEntity(Course c) {
            CourseDTO d = new CourseDTO();
            d.id = c.getId();
            d.title = c.getTitle();
            d.description = c.getDescription();
            d.duration = c.getDuration();
            d.startDate = c.getStartDate();
            d.teacherId = c.getTeacher() != null ? c.getTeacher().getId() : null;
            d.categoryId = c.getCategory() != null ? c.getCategory().getId() : null;
            d.tagIds = c.getTags() != null ? c.getTags().stream().map(Tag::getId).collect(Collectors.toSet()) : Collections.emptySet();
            return d;
        }
    }
}

