package org.example.dto;

import org.example.dao.Assignment;

import java.util.Date;

public class AssignmentDTO {
    public Long id;
    public String title;
    public String description;
    public Date dueDate;
    public Integer maxScore;
    public Long lessonId;

    public static AssignmentDTO from(Assignment a) {
        AssignmentDTO d = new AssignmentDTO();
        d.id = a.getId();
        d.title = a.getTitle();
        d.description = a.getDescription();
        d.dueDate = a.getDueDate();
        d.maxScore = a.getMaxScore();
        d.lessonId = a.getLesson() != null ? a.getLesson().getId() : null;
        return d;
    }
}
