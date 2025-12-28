package org.example.integration;

import org.example.dao.AnswerOption; import org.example.dao.Question; import org.example.dao.Quiz; import org.example.repository.AnswerOptionRepository; import org.example.repository.QuestionRepository; import org.example.repository.QuizRepository; import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.context.SpringBootTest; import org.springframework.test.context.ActiveProfiles; import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays; import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class QuizQuestionIntegrationTest {

    @Autowired
    private QuizRepository quizRepository;
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private AnswerOptionRepository answerOptionRepository;

    @Test
    void create_quiz_with_question_and_answer_options_then_crud() {
        Quiz quiz = new Quiz();
        quiz.setTitle("Sample Quiz");
        quiz.setTimeLimit(15);
        quizRepository.save(quiz);

        Question q = new Question();
        q.setId(2001L);
        q.setText("What is JVM?");
        q.setType("MCQ");
        questionRepository.save(q);

        AnswerOption a1 = new AnswerOption();
        a1.setQuestionId(q.getId());
        a1.setText("Java Virtual Machine");
        a1.setIsCorrect(true);
        AnswerOption a2 = new AnswerOption();
        a2.setQuestionId(q.getId());
        a2.setText("Java Version Manager");
        a2.setIsCorrect(false);
        answerOptionRepository.saveAll(Arrays.asList(a1, a2));

        q.setAnswerOptions(Arrays.asList(a1, a2));
        questionRepository.save(q);

        Optional<Question> loadedQ = questionRepository.findById(2001L);
        assertThat(loadedQ).isPresent();
        assertThat(loadedQ.get().getAnswerOptions()).hasSize(2);

        loadedQ.get().setText("JVM stands for?");
        questionRepository.save(loadedQ.get());
        assertThat(questionRepository.findById(2001L).get().getText()).contains("stands");

        answerOptionRepository.deleteById(a2.getId());
        assertThat(answerOptionRepository.findById(a2.getId())).isNotPresent();

        questionRepository.deleteById(2001L);
        assertThat(questionRepository.findById(2001L)).isNotPresent();
    }
}