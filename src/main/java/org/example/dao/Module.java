package org.example.dao;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Module{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private Integer orderIndex;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    private Course course;

    @OneToMany(targetEntity = Lesson.class, cascade = CascadeType.ALL)
    private List<Lesson> lessons;

    @OneToMany(targetEntity = Quiz.class, cascade = CascadeType.ALL)
    private List<Quiz> quizzes;
}
