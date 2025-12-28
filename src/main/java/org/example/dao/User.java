package org.example.dao;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String role;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user")
    private Profile profile;

    @OneToMany(targetEntity = Enrollment.class, cascade = CascadeType.ALL, mappedBy = "user")
    private List<Enrollment> enrollments;

    @OneToMany(targetEntity = Course.class, cascade = CascadeType.ALL, mappedBy = "teacher")
    private List<Course> courses;

    @OneToMany(targetEntity = CourseReview.class, cascade = CascadeType.ALL, mappedBy = "student")
    private List<CourseReview> courseReviews;

    @OneToMany(targetEntity = QuizSubmission.class, cascade = CascadeType.ALL, mappedBy = "user")
    private List<QuizSubmission> quizSubmissions;

    @OneToMany(targetEntity = Submission.class, cascade = CascadeType.ALL, mappedBy = "student")
    private List<Submission> submissions;

    public User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.profile = new Profile();
    }
}
