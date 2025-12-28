package org.example.service;

import org.example.dao.Assignment;
import org.example.dao.Submission;
import org.example.dao.User;
import org.example.dto.SubmissionDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.AssignmentRepository;
import org.example.repository.SubmissionRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class SubmissionServiceImpl implements SubmissionService {
    private final SubmissionRepository repo;
    private final AssignmentRepository assignmentRepo;
    private final UserRepository userRepo;

    SubmissionServiceImpl(SubmissionRepository repo, AssignmentRepository assignmentRepo, UserRepository userRepo) {
        this.repo = repo;
        this.assignmentRepo = assignmentRepo;
        this.userRepo = userRepo;
    }

    @Transactional
    public SubmissionDTO create(SubmissionDTO d) {
        Submission s = new Submission();
        s.setSubmittedAt(d.submittedAt);
        s.setContent(d.content);
        s.setScore(d.score);
        s.setFeedback(d.feedback);
        if (d.assignmentId != null) {
            Assignment a = assignmentRepo.findById(d.assignmentId).orElseThrow(
                    () -> new EntityNotFoundException("Assignment with id " + d.assignmentId + " not found")
            );
            s.setAssignment(a);
        }
        if (d.studentId != null) {
            User u = userRepo.findById(d.studentId).orElseThrow(
                    () -> new EntityNotFoundException("User with id " + d.studentId + " not found")
            );
            s.setStudent(u);
        }
        repo.save(s);
        return SubmissionDTO.from(s);
    }

    public Optional<SubmissionDTO> get(Long id) {
        return repo.findById(id).map(SubmissionDTO::from);
    }

    public List<SubmissionDTO> list() {
        return repo.findAll().stream().map(SubmissionDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<SubmissionDTO> update(Long id, SubmissionDTO d) {
        return repo.findById(id).map(s -> {
            if (d.submittedAt != null) s.setSubmittedAt(d.submittedAt);
            if (d.content != null) s.setContent(d.content);
            if (d.score != null) s.setScore(d.score);
            if (d.feedback != null) s.setFeedback(d.feedback);
            if (d.assignmentId != null) {
                Assignment a = assignmentRepo.findById(d.assignmentId).orElseThrow(
                        () -> new EntityNotFoundException("Assignment with id " + d.assignmentId + " not found")
                );
                s.setAssignment(a);
            }
            if (d.studentId != null) {
                User u = userRepo.findById(d.studentId).orElseThrow();
                s.setStudent(u);
            }
            repo.save(s);
            return SubmissionDTO.from(s);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
