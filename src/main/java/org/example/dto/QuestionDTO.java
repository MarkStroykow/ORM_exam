package org.example.dto;

import org.example.dao.Question;

public class QuestionDTO {
    public Long id;
    public String text;
    public String type;

    public static QuestionDTO from(Question q) {
        QuestionDTO d = new QuestionDTO();
        d.id = q.getId();
        d.text = q.getText();
        d.type = q.getType();
        return d;
    }
}
