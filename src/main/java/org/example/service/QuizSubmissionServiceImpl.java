package org.example.service;

import org.example.dao.Quiz;
import org.example.dao.QuizSubmission;
import org.example.dao.User;
import org.example.dto.QuizSubmissionDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.QuizRepository;
import org.example.repository.QuizSubmissionRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class QuizSubmissionServiceImpl implements QuizSubmissionService {
    private final QuizSubmissionRepository repo;
    private final QuizRepository quizRepo;
    private final UserRepository userRepo;

    QuizSubmissionServiceImpl(QuizSubmissionRepository repo, QuizRepository quizRepo, UserRepository userRepo) {
        this.repo = repo;
        this.quizRepo = quizRepo;
        this.userRepo = userRepo;
    }

    @Transactional
    public QuizSubmissionDTO create(QuizSubmissionDTO d) {
        QuizSubmission s = new QuizSubmission();
        s.setScore(d.score);
        s.setTakenAt(d.takenAt);
        if (d.quizId != null) {
            Quiz q = quizRepo.findById(d.quizId).orElseThrow(
                    () -> new EntityNotFoundException("Quiz with id " + d.quizId + " not found")
            );
            s.setQuiz(q);
        }
        if (d.userId != null) {
            User u = userRepo.findById(d.userId).orElseThrow(
                    () -> new EntityNotFoundException("User with id " + d.userId + " not found")
            );
            s.setUser(u);
        }
        repo.save(s);
        return QuizSubmissionDTO.from(s);
    }

    public Optional<QuizSubmissionDTO> get(Long id) {
        return repo.findById(id).map(QuizSubmissionDTO::from);
    }

    public List<QuizSubmissionDTO> list() {
        return repo.findAll().stream().map(QuizSubmissionDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<QuizSubmissionDTO> update(Long id, QuizSubmissionDTO d) {
        return repo.findById(id).map(s -> {
            if (d.score != null) s.setScore(d.score);
            if (d.takenAt != null) s.setTakenAt(d.takenAt);
            if (d.quizId != null) {
                Quiz q = quizRepo.findById(d.quizId).orElseThrow(
                        () -> new EntityNotFoundException("Quiz with id " + d.quizId + " not found")
                );
                s.setQuiz(q);
            }
            if (d.userId != null) {
                User u = userRepo.findById(d.userId).orElseThrow(
                        () -> new EntityNotFoundException("User with id " + d.userId + " not found")
                );
                s.setUser(u);
            }
            repo.save(s);
            return QuizSubmissionDTO.from(s);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
