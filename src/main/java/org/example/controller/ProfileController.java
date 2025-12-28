package org.example.controller;

import org.example.dto.ProfileDTO;
import org.example.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== PROFILE ====================
@RestController
@RequestMapping("/api/profiles")
class ProfileController {
    private final ProfileService service;

    ProfileController(ProfileService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<ProfileDTO> create(@RequestBody ProfileDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<ProfileDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfileDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfileDTO> update(@PathVariable Long id, @RequestBody ProfileDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
