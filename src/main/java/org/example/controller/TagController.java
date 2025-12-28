package org.example.controller;

import org.example.dto.*;
import org.example.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/*
 This file aggregates controllers, DTOs, and services for multiple entities
 to reduce file count. All classes here are package-private; Spring can still
 discover them via component scanning.
 Endpoints follow the pattern:
  - POST   /api/{entity}
  - GET    /api/{entity}/{id}
  - GET    /api/{entity}
  - PUT    /api/{entity}/{id}
  - DELETE /api/{entity}/{id}
*/

// ==================== TAG ====================
@RestController
@RequestMapping("/api/tags")
class TagController {
    private final TagService service;
    TagController(TagService service) { this.service = service; }

    @PostMapping public ResponseEntity<TagDTO> create(@RequestBody TagDTO dto) { return ResponseEntity.ok(service.create(dto)); }
    @GetMapping("/{id}") public ResponseEntity<TagDTO> get(@PathVariable Long id){ return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping public List<TagDTO> list(){ return service.list(); }
    @PutMapping("/{id}") public ResponseEntity<TagDTO> update(@PathVariable Long id, @RequestBody TagDTO dto){ return service.update(id, dto).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}


