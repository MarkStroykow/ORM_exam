package org.example.service;

import org.example.dao.AnswerOption;
import org.example.dto.AnswerOptionDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.AnswerOptionRepository;
import org.example.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class AnswerOptionServiceImpl implements AnswerOptionService {
    private final AnswerOptionRepository repo;
    private final QuestionRepository questionRepo;

    AnswerOptionServiceImpl(AnswerOptionRepository repo, QuestionRepository questionRepo) {
        this.repo = repo;
        this.questionRepo = questionRepo;
    }

    @Transactional
    public AnswerOptionDTO create(AnswerOptionDTO d) {
        if (d.questionId != null) { // ensure question exists
            questionRepo.findById(d.questionId).orElseThrow(
                    () -> new EntityNotFoundException("Question with id " + d.questionId + " not found")
            );
        }
        AnswerOption a = new AnswerOption();
        a.setQuestionId(d.questionId);
        a.setText(d.text);
        a.setIsCorrect(d.isCorrect);
        repo.save(a);
        return AnswerOptionDTO.from(a);
    }

    public Optional<AnswerOptionDTO> get(Long id) {
        return repo.findById(id).map(AnswerOptionDTO::from);
    }

    public List<AnswerOptionDTO> list() {
        return repo.findAll().stream().map(AnswerOptionDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<AnswerOptionDTO> update(Long id, AnswerOptionDTO d) {
        return repo.findById(id).map(a -> {
            if (d.questionId != null) {
                questionRepo.findById(d.questionId).orElseThrow(
                        () -> new EntityNotFoundException("Question with id " + d.questionId + " not found")
                );
                a.setQuestionId(d.questionId);
            }
            if (d.text != null) a.setText(d.text);
            if (d.isCorrect != null) a.setIsCorrect(d.isCorrect);
            repo.save(a);
            return AnswerOptionDTO.from(a);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
