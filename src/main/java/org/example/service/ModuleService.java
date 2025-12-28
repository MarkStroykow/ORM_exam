package org.example.service;

import org.example.dto.ModuleDTO;

import java.util.List;
import java.util.Optional;

public interface ModuleService {
    ModuleDTO create(ModuleDTO d);

    Optional<ModuleDTO> get(Long id);

    List<ModuleDTO> list();

    Optional<ModuleDTO> update(Long id, ModuleDTO d);

    void delete(Long id);
}
