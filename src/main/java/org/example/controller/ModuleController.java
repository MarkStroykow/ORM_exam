package org.example.controller;

import org.example.dto.ModuleDTO;
import org.example.service.ModuleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ==================== MODULE ====================
@RestController
@RequestMapping("/api/modules")
class ModuleController {
    private final ModuleService service;

    ModuleController(ModuleService s) {
        this.service = s;
    }

    @PostMapping
    public ResponseEntity<ModuleDTO> create(@RequestBody ModuleDTO d) {
        return ResponseEntity.ok(service.create(d));
    }

    @GetMapping
    public List<ModuleDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModuleDTO> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModuleDTO> update(@PathVariable Long id, @RequestBody ModuleDTO d) {
        return service.update(id, d).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
