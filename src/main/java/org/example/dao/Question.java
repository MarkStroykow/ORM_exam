package org.example.dao;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.*;


import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Question {
    @Id
    private Long id;

    private String text;

    private String type;

    @OneToMany(targetEntity = AnswerOption.class, cascade = CascadeType.ALL)
    private List<AnswerOption> answerOptions;

}
