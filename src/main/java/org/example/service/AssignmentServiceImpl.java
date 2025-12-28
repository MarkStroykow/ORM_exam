package org.example.service;

import org.example.dao.Assignment;
import org.example.dao.Lesson;
import org.example.dto.AssignmentDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.AssignmentRepository;
import org.example.repository.LessonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class AssignmentServiceImpl implements AssignmentService {
    private final AssignmentRepository repo;
    private final LessonRepository lessonRepo;

    AssignmentServiceImpl(AssignmentRepository repo, LessonRepository lessonRepo) {
        this.repo = repo;
        this.lessonRepo = lessonRepo;
    }

    @Transactional
    public AssignmentDTO create(AssignmentDTO d) {
        Assignment a = new Assignment();
        a.setTitle(d.title);
        a.setDescription(d.description);
        a.setDueDate(d.dueDate);
        a.setMaxScore(d.maxScore);
        if (d.lessonId != null) {
            Lesson l = lessonRepo.findById(d.lessonId).orElseThrow(
                    () -> new EntityNotFoundException("Lesson with id " + d.lessonId + " not found")
            );
            a.setLesson(l);
        }
        repo.save(a);
        return AssignmentDTO.from(a);
    }

    public Optional<AssignmentDTO> get(Long id) {
        return repo.findById(id).map(AssignmentDTO::from);
    }

    public List<AssignmentDTO> list() {
        return repo.findAll().stream().map(AssignmentDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<AssignmentDTO> update(Long id, AssignmentDTO d) {
        return repo.findById(id).map(a -> {
            if (d.title != null) a.setTitle(d.title);
            if (d.description != null) a.setDescription(d.description);
            if (d.dueDate != null) a.setDueDate(d.dueDate);
            if (d.maxScore != null) a.setMaxScore(d.maxScore);
            if (d.lessonId != null) {
                Lesson l = lessonRepo.findById(d.lessonId).orElseThrow(
                        () -> new EntityNotFoundException("Lesson with id " + d.lessonId + " not found")
                );
                a.setLesson(l);
            }
            repo.save(a);
            return AssignmentDTO.from(a);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
