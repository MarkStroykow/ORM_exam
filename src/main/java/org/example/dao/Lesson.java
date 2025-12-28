package org.example.dao;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String content;

    private String videoURL;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "lesson")
    private Assignment assignment;

    @ManyToOne(fetch = FetchType.LAZY)
    private Module module;
}
