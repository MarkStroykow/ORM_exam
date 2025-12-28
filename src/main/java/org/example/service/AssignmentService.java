package org.example.service;

import org.example.dto.AssignmentDTO;

import java.util.List;
import java.util.Optional;

public interface AssignmentService {
    AssignmentDTO create(AssignmentDTO d);

    Optional<AssignmentDTO> get(Long id);

    List<AssignmentDTO> list();

    Optional<AssignmentDTO> update(Long id, AssignmentDTO d);

    void delete(Long id);
}
