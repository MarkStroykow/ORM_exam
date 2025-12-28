package org.example.service;

import org.example.dao.Course;
import org.example.dao.Enrollment;
import org.example.dao.User;
import org.example.dto.EnrollmentDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.CourseRepository;
import org.example.repository.EnrollmentRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class EnrollmentServiceImpl implements EnrollmentService {
    private final EnrollmentRepository repo;
    private final UserRepository userRepo;
    private final CourseRepository courseRepo;

    EnrollmentServiceImpl(EnrollmentRepository repo, UserRepository userRepo, CourseRepository courseRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
        this.courseRepo = courseRepo;
    }

    @Transactional
    public EnrollmentDTO create(EnrollmentDTO d) {
        Enrollment e = new Enrollment();
        e.setEnrollDate(d.enrollDate);
        e.setStatus(d.status);
        if (d.userId != null) {
            User u = userRepo.findById(d.userId).orElseThrow(
                    () -> new EntityNotFoundException("User with id " + d.userId + " not found")
            );
            e.setUser(u);
        }
        if (d.courseId != null) {
            Course c = courseRepo.findById(d.courseId).orElseThrow(
                    () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
            );
            e.setCourse(c);
        }
        repo.save(e);
        return EnrollmentDTO.from(e);
    }

    public Optional<EnrollmentDTO> get(Long id) {
        return repo.findById(id).map(EnrollmentDTO::from);
    }

    public List<EnrollmentDTO> list() {
        return repo.findAll().stream().map(EnrollmentDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<EnrollmentDTO> update(Long id, EnrollmentDTO d) {
        return repo.findById(id).map(e -> {
            if (d.enrollDate != null) e.setEnrollDate(d.enrollDate);
            if (d.status != null) e.setStatus(d.status);
            if (d.userId != null) {
                User u = userRepo.findById(d.userId).orElseThrow(
                        () -> new EntityNotFoundException("User with id " + d.userId + " not found")
                );
                e.setUser(u);
            }
            if (d.courseId != null) {
                Course c = courseRepo.findById(d.courseId).orElseThrow(
                        () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
                );
                e.setCourse(c);
            }
            repo.save(e);
            return EnrollmentDTO.from(e);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
