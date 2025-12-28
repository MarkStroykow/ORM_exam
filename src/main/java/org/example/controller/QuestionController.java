package org.example.controller;

import jakarta.validation.Valid;
import org.example.dao.Question;
import org.example.dto.CreateQuestionDTO;
import org.example.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/questions")
public class QuestionController {

    private final QuestionRepository questionRepository;

    public QuestionController(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @PostMapping("/create")
    public ResponseEntity<Question> createQuestion(
            @RequestBody @Valid CreateQuestionDTO dto
    ) {
        // Implement the logic to create a new question
        return ResponseEntity.ok(questionRepository.save(new Question(dto.id, dto.text, dto.type, null)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        // Implement the logic to retrieve a question by its ID
        return ResponseEntity.ok(questionRepository.findById(id).orElse(null));
    }
    @GetMapping("/ping")
    public ResponseEntity<Question> ping() {
        // Implement the logic to retrieve a question by its ID
        return ResponseEntity.ok(questionRepository.findById(1L).orElse(null));
    }
}
