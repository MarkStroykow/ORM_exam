package org.example.dao;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String duration;

    private Date startDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", referencedColumnName = "id")
    private User teacher;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "course")
    private Category category;

    @OneToMany(targetEntity = Module.class, cascade = CascadeType.ALL)
    private List<Module> modules;

    @OneToMany(targetEntity = CourseReview.class, cascade = CascadeType.ALL)
    private List<CourseReview> reviews;

    @OneToMany(targetEntity = Enrollment.class, cascade = CascadeType.ALL)
    private List<Enrollment> enrollments;

    @ManyToMany()
    @JoinTable(
            name = "course_tag",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private Set<Tag> tags = new HashSet<>();
}
