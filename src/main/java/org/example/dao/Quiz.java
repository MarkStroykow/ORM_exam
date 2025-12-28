package org.example.dao;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long moduleID;

    private String title;

    private Integer timeLimit;

    @OneToMany(targetEntity = Question.class, cascade = CascadeType.ALL)
    private List<Question> questions;

    @OneToMany(targetEntity = QuizSubmission.class, cascade = CascadeType.ALL)
    private List<QuizSubmission> submissions;
}
