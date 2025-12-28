package org.example.dto;

import org.example.dao.AnswerOption;

public class AnswerOptionDTO {
    public Long id;
    public Long questionId;
    public String text;
    public Boolean isCorrect;

    public static AnswerOptionDTO from(AnswerOption a) {
        AnswerOptionDTO d = new AnswerOptionDTO();
        d.id = a.getId();
        d.questionId = a.getQuestionId();
        d.text = a.getText();
        d.isCorrect = a.getIsCorrect();
        return d;
    }
}
