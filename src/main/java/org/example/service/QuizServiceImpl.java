package org.example.service;

import org.example.dao.Quiz;
import org.example.dto.QuizDTO;
import org.example.repository.ModuleRepository;
import org.example.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class QuizServiceImpl implements QuizService {
    private final QuizRepository repo;
    private final ModuleRepository moduleRepo;

    QuizServiceImpl(QuizRepository repo, ModuleRepository moduleRepo) {
        this.repo = repo;
        this.moduleRepo = moduleRepo;
    }

    @Transactional
    public QuizDTO create(QuizDTO d) {
        Quiz q = new Quiz();
        q.setTitle(d.title);
        q.setTimeLimit(d.timeLimit);
        q.setModuleID(d.moduleId);
        repo.save(q);
        return QuizDTO.from(q);
    }

    public Optional<QuizDTO> get(Long id) {
        return repo.findById(id).map(QuizDTO::from);
    }

    public List<QuizDTO> list() {
        return repo.findAll().stream().map(QuizDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<QuizDTO> update(Long id, QuizDTO d) {
        return repo.findById(id).map(q -> {
            if (d.title != null) q.setTitle(d.title);
            if (d.timeLimit != null) q.setTimeLimit(d.timeLimit);
            if (d.moduleId != null) q.setModuleID(d.moduleId);
            repo.save(q);
            return QuizDTO.from(q);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
