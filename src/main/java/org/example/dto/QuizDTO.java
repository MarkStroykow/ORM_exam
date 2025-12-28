package org.example.dto;

import org.example.dao.Quiz;

public class QuizDTO {
    public Long id;
    public Long moduleId;
    public String title;
    public Integer timeLimit;

    public static QuizDTO from(Quiz q) {
        QuizDTO d = new QuizDTO();
        d.id = q.getId();
        d.moduleId = q.getModuleID();
        d.title = q.getTitle();
        d.timeLimit = q.getTimeLimit();
        return d;
    }
}
