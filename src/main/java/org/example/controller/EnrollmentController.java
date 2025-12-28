package org.example.controller;

import org.example.dto.EnrollmentDTO;
import org.example.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== ENROLLMENT ====================
@RestController
@RequestMapping("/api/enrollments")
class EnrollmentController {
    private final EnrollmentService service;

    EnrollmentController(EnrollmentService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<EnrollmentDTO> create(@RequestBody EnrollmentDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<EnrollmentDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> update(@PathVariable Long id, @RequestBody EnrollmentDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
