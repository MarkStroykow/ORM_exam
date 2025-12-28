package org.example.dto;

import org.example.dao.QuizSubmission;

import java.util.Date;

public class QuizSubmissionDTO {
    public Long id;
    public Integer score;
    public Date takenAt;
    public Long quizId;
    public Long userId;

    public static QuizSubmissionDTO from(QuizSubmission s) {
        QuizSubmissionDTO d = new QuizSubmissionDTO();
        d.id = s.getId();
        d.score = s.getScore();
        d.takenAt = s.getTakenAt();
        d.quizId = s.getQuiz() != null ? s.getQuiz().getId() : null;
        d.userId = s.getUser() != null ? s.getUser().getId() : null;
        return d;
    }
}
