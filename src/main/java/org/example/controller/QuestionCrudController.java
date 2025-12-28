package org.example.controller;

import org.example.dto.QuestionDTO;
import org.example.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== QUESTION ====================
@RestController
@RequestMapping("/api/questions")
class QuestionCrudController {
    private final QuestionService service;

    QuestionCrudController(QuestionService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<QuestionDTO> create(@RequestBody QuestionDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<QuestionDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionDTO> update(@PathVariable Long id, @RequestBody QuestionDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
