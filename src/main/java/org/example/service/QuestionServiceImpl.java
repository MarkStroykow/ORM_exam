package org.example.service;

import org.example.dao.Question;
import org.example.dto.QuestionDTO;
import org.example.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository repo;

    QuestionServiceImpl(QuestionRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public QuestionDTO create(QuestionDTO d) {
        if (d.id == null) {
            throw new IllegalArgumentException("Question.id is required (no @GeneratedValue)");
        }
        Question q = new Question();
        q.setId(d.id);
        q.setText(d.text);
        q.setType(d.type);
        repo.save(q);
        return QuestionDTO.from(q);
    }

    public Optional<QuestionDTO> get(Long id) {
        return repo.findById(id).map(QuestionDTO::from);
    }

    public List<QuestionDTO> list() {
        return repo.findAll().stream().map(QuestionDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<QuestionDTO> update(Long id, QuestionDTO d) {
        return repo.findById(id).map(q -> {
            if (d.text != null) q.setText(d.text);
            if (d.type != null) q.setType(d.type);
            repo.save(q);
            return QuestionDTO.from(q);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
