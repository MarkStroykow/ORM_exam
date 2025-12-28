package org.example.controller;

import org.example.dto.AnswerOptionDTO;
import org.example.service.AnswerOptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== ANSWER OPTION ====================
@RestController
@RequestMapping("/api/answer-options")
class AnswerOptionController {
    private final AnswerOptionService service;

    AnswerOptionController(AnswerOptionService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<AnswerOptionDTO> create(@RequestBody AnswerOptionDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<AnswerOptionDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnswerOptionDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnswerOptionDTO> update(@PathVariable Long id, @RequestBody AnswerOptionDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
