package org.example.controller;

import org.example.dto.LessonDTO;
import org.example.service.LessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== LESSON ====================
@RestController
@RequestMapping("/api/lessons")
class LessonController {
    private final LessonService service;

    LessonController(LessonService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<LessonDTO> create(@RequestBody LessonDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<LessonDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LessonDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<LessonDTO> update(@PathVariable Long id, @RequestBody LessonDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
