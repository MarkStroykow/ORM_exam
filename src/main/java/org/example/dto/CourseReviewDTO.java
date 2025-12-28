package org.example.dto;

import org.example.dao.CourseReview;

import java.util.Date;

public class CourseReviewDTO {
    public Long id;
    public Integer rating;
    public String comment;
    public Date createdAt;
    public Long courseId;
    public Long studentId;

    public static CourseReviewDTO from(CourseReview r) {
        CourseReviewDTO d = new CourseReviewDTO();
        d.id = r.getId();
        d.rating = r.getRating();
        d.comment = r.getComment();
        d.createdAt = r.getCreatedAt();
        d.courseId = r.getCourse() != null ? r.getCourse().getId() : null;
        d.studentId = r.getStudent() != null ? r.getStudent().getId() : null;
        return d;
    }
}
