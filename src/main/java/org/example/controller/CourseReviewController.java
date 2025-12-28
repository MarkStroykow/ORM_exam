package org.example.controller;

import org.example.dto.CourseReviewDTO;
import org.example.service.CourseReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== COURSE REVIEW ====================
@RestController
@RequestMapping("/api/course-reviews")
class CourseReviewController {
    private final CourseReviewService service;

    CourseReviewController(CourseReviewService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<CourseReviewDTO> create(@RequestBody CourseReviewDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<CourseReviewDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseReviewDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseReviewDTO> update(@PathVariable Long id, @RequestBody CourseReviewDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
