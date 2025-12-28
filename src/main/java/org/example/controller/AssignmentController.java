package org.example.controller;

import org.example.dto.AssignmentDTO;
import org.example.service.AssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== ASSIGNMENT ====================
@RestController
@RequestMapping("/api/assignments")
class AssignmentController {
    private final AssignmentService service;

    AssignmentController(AssignmentService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<AssignmentDTO> create(@RequestBody AssignmentDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<AssignmentDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssignmentDTO> update(@PathVariable Long id, @RequestBody AssignmentDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
