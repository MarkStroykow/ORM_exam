package org.example.dto;

import org.example.dao.Submission;

import java.util.Date;

public class SubmissionDTO {
    public Long id;
    public Date submittedAt;
    public String content;
    public Integer score;
    public String feedback;
    public Long assignmentId;
    public Long studentId;

    public static SubmissionDTO from(Submission s) {
        SubmissionDTO d = new SubmissionDTO();
        d.id = s.getId();
        d.submittedAt = s.getSubmittedAt();
        d.content = s.getContent();
        d.score = s.getScore();
        d.feedback = s.getFeedback();
        d.assignmentId = s.getAssignment() != null ? s.getAssignment().getId() : null;
        d.studentId = s.getStudent() != null ? s.getStudent().getId() : null;
        return d;
    }
}
