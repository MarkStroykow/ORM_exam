package org.example.controller;

import org.example.dto.QuizDTO;
import org.example.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== QUIZ ====================
@RestController
@RequestMapping("/api/quizzes")
class QuizController {
    private final QuizService service;

    QuizController(QuizService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<QuizDTO> create(@RequestBody QuizDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<QuizDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuizDTO> update(@PathVariable Long id, @RequestBody QuizDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
