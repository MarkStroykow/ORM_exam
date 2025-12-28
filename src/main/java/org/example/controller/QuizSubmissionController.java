package org.example.controller;

import org.example.dto.QuizSubmissionDTO;
import org.example.service.QuizSubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== QUIZ SUBMISSION ====================
@RestController
@RequestMapping("/api/quiz-submissions")
class QuizSubmissionController {
    private final QuizSubmissionService service;

    QuizSubmissionController(QuizSubmissionService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<QuizSubmissionDTO> create(@RequestBody QuizSubmissionDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<QuizSubmissionDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizSubmissionDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuizSubmissionDTO> update(@PathVariable Long id, @RequestBody QuizSubmissionDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
