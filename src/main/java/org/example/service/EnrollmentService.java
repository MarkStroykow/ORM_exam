package org.example.service;

import org.example.dto.EnrollmentDTO;

import java.util.List;
import java.util.Optional;

public interface EnrollmentService {
    EnrollmentDTO create(EnrollmentDTO d);

    Optional<EnrollmentDTO> get(Long id);

    List<EnrollmentDTO> list();

    Optional<EnrollmentDTO> update(Long id, EnrollmentDTO d);

    void delete(Long id);
}
