package org.example.integration;

import org.example.dao.*;
import org.example.dao.Module;
import org.example.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CourseIntegrationTest {

    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private TagRepository tagRepository;
    @Autowired
    private ModuleRepository moduleRepository;
    @Autowired
    private LessonRepository lessonRepository;

    @Test
    void schema_and_crud_flow_for_course_modules_lessons() {
        // tags
        Tag tJava = new Tag();
        tJava.setName("Java");
        Tag tSpring = new Tag();
        tSpring.setName("Spring");
        tagRepository.saveAll(Arrays.asList(tJava, tSpring));

        Course c = new Course();
        c.setTitle("Integration Testing");
        c.setDescription("Verify JPA mapping and cascades");
        c.setDuration("4 weeks");
        c.setStartDate(new Date());
        c.setTags(new HashSet<>(tagRepository.findAll()));
        courseRepository.save(c);

        Category cat = new Category();
        cat.setName("Testing");
        cat.setCourse(c);
        categoryRepository.save(cat);

        Module m1 = new Module();
        m1.setTitle("M1");
        m1.setOrderIndex(1);
        m1.setDescription("Desc1");
        m1.setCourse(c);
        Module m2 = new Module();
        m2.setTitle("M2");
        m2.setOrderIndex(2);
        m2.setDescription("Desc2");
        m2.setCourse(c);
        moduleRepository.saveAll(Arrays.asList(m1, m2));

        Lesson l11 = new Lesson();
        l11.setTitle("L11");
        l11.setContent("C11");
        l11.setVideoURL("url");
        l11.setModule(m1);
        Lesson l12 = new Lesson();
        l12.setTitle("L12");
        l12.setContent("C12");
        l12.setVideoURL("url");
        l12.setModule(m1);
        lessonRepository.saveAll(Arrays.asList(l11, l12));

        Course loaded = courseRepository.findById(c.getId()).orElseThrow();
        assertThat(loaded.getId()).isNotNull();
        assertThat(loaded.getTags()).hasSize(2);
        assertThat(categoryRepository.findById(cat.getId())).isPresent();

        loaded.setTitle("Integration Testing Updated");
        courseRepository.save(loaded);
        assertThat(courseRepository.findById(c.getId()).get().getTitle()).contains("Updated");

        courseRepository.deleteById(c.getId());
        assertThat(courseRepository.findById(c.getId())).isNotPresent();
    }
}