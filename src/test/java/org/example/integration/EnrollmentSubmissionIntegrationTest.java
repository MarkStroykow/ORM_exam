package org.example.integration;

import org.example.dao.*;
import org.example.dao.Module;
import org.example.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EnrollmentSubmissionIntegrationTest {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private LessonRepository lessonRepository;
    @Autowired
    private AssignmentRepository assignmentRepository;
    @Autowired
    private SubmissionRepository submissionRepository;

    @Test
    void user_enrolls_submits_assignment_and_deletion_cascade() {
        User u = new User();
        u.setName("Alice");
        u.setEmail("alice@example.com");
        u.setRole("STUDENT");
        userRepository.save(u);

        Course c = new Course();
        c.setTitle("Course X");
        courseRepository.save(c);

        Enrollment e = new Enrollment();
        e.setUser(u);
        e.setCourse(c);
        e.setStatus("ENROLLED");
        e.setEnrollDate(new Date());
        e = enrollmentRepository.save(e);

        Lesson l = new Lesson();
        l.setTitle("Lesson 1");
        l = lessonRepository.save(l);
        Assignment a = new Assignment();
        a.setTitle("HW 1");
        a.setLesson(l);
        a.setSubmissions(new ArrayList<>());

        Submission s = new Submission();
        s.setAssignment(a);
        s.setStudent(u);
        s.setSubmittedAt(new Date());
        s.setContent("answer");
        submissionRepository.save(s);
        a.getSubmissions().add(s);

        assignmentRepository.save(a);

        // verify
        assertThat(enrollmentRepository.findById(e.getId())).isPresent();
        assertThat(assignmentRepository.findById(a.getId())).isPresent();
        assertThat(submissionRepository.findById(s.getId())).isPresent();

        Assignment delA = assignmentRepository.findById(a.getId()).orElseThrow();

        assignmentRepository.delete(delA);

        assertThat(assignmentRepository.findById(a.getId())).isNotPresent();
        assertThat(submissionRepository.findById(s.getId())).isNotPresent();
    }
}