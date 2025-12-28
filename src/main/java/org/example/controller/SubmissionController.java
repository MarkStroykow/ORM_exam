package org.example.controller;

import org.example.dto.SubmissionDTO;
import org.example.service.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== SUBMISSION ====================
@RestController
@RequestMapping("/api/submissions")
class SubmissionController {
    private final SubmissionService service;

    SubmissionController(SubmissionService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<SubmissionDTO> create(@RequestBody SubmissionDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<SubmissionDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubmissionDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubmissionDTO> update(@PathVariable Long id, @RequestBody SubmissionDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
