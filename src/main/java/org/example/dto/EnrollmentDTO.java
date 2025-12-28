package org.example.dto;

import org.example.dao.Enrollment;

import java.util.Date;

public class EnrollmentDTO {
    public Long id;
    public Date enrollDate;
    public String status;
    public Long userId;
    public Long courseId;

    public static EnrollmentDTO from(Enrollment e) {
        EnrollmentDTO d = new EnrollmentDTO();
        d.id = e.getId();
        d.enrollDate = e.getEnrollDate();
        d.status = e.getStatus();
        d.userId = e.getUser() != null ? e.getUser().getId() : null;
        d.courseId = e.getCourse() != null ? e.getCourse().getId() : null;
        return d;
    }
}
