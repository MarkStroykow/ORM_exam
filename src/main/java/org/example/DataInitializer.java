package org.example;

import org.example.dao.*;
import org.example.dao.Module;
import org.example.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Configuration
@Profile("!test")
public class DataInitializer {

    @Bean
    @Transactional
    public CommandLineRunner seedData(
            CategoryRepository categoryRepository,
            TagRepository tagRepository,
            CourseRepository courseRepository,
            ModuleRepository moduleRepository,
            LessonRepository lessonRepository,
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            AnswerOptionRepository answerOptionRepository
    ) {
        return args -> {
            if (courseRepository.count() > 0) {
                return; // already seeded
            }

            // Tags
            Tag tagJava = new Tag();
            tagJava.setName("Java");
            Tag tagSpring = new Tag();
            tagSpring.setName("Spring");
            Tag tagSQL = new Tag();
            tagSQL.setName("SQL");
            tagRepository.save(tagJava);
            tagRepository.save(tagSpring);
            tagRepository.save(tagSQL);

            // Categories
            Category catProgramming = new Category();
            catProgramming.setName("Programming");
            categoryRepository.save(catProgramming);

            Category catBackend = new Category();
            catBackend.setName("Backend");
            categoryRepository.save(catBackend);

            // Course 1
            Course course1 = new Course();
            course1.setTitle("Java Basics");
            course1.setDescription("Introductory Java course covering syntax and OOP");
            course1.setDuration("6 weeks");
            course1.setStartDate(new Date());
            Set<Tag> tags1 = new HashSet<>();
            tags1.add(tagJava);
            course1.setTags(tags1);
            courseRepository.save(course1);

            // link category to course (Category is owner of the 1-1 relation)
            catProgramming.setCourse(course1);
            categoryRepository.save(catProgramming);

            // Modules for course 1
            Module m1 = new Module();
            m1.setTitle("Getting Started");
            m1.setOrderIndex(1);
            m1.setDescription("Setup and Hello World");
            m1.setCourse(course1);
            moduleRepository.save(m1);

            Module m2 = new Module();
            m2.setTitle("OOP Fundamentals");
            m2.setOrderIndex(2);
            m2.setDescription("Classes, Objects, Inheritance");
            m2.setCourse(course1);
            moduleRepository.save(m2);

            List<Module> course1Modules = new ArrayList<>();
            course1Modules.add(m1);
            course1Modules.add(m2);
            course1.setModules(course1Modules);
            courseRepository.save(course1);

            // Lessons for modules
            Lesson l11 = new Lesson();
            l11.setTitle("Install JDK and IDE");
            l11.setContent("Step by step installation");
            l11.setVideoURL("https://example.com/java/install");
            l11.setModule(m1);
            lessonRepository.save(l11);

            Lesson l12 = new Lesson();
            l12.setTitle("Hello World");
            l12.setContent("First Java program");
            l12.setVideoURL("https://example.com/java/hello");
            l12.setModule(m1);
            lessonRepository.save(l12);

            List<Lesson> m1Lessons = new ArrayList<>();
            m1Lessons.add(l11);
            m1Lessons.add(l12);
            m1.setLessons(m1Lessons);
            moduleRepository.save(m1);

            Lesson l21 = new Lesson();
            l21.setTitle("Classes and Objects");
            l21.setContent("Defining classes and creating objects");
            l21.setVideoURL("https://example.com/java/oop/classes");
            l21.setModule(m2);
            lessonRepository.save(l21);

            Lesson l22 = new Lesson();
            l22.setTitle("Inheritance and Polymorphism");
            l22.setContent("Extending classes and overriding methods");
            l22.setVideoURL("https://example.com/java/oop/inheritance");
            l22.setModule(m2);
            lessonRepository.save(l22);

            List<Lesson> m2Lessons = new ArrayList<>();
            m2Lessons.add(l21);
            m2Lessons.add(l22);
            m2.setLessons(m2Lessons);
            moduleRepository.save(m2);

            // Quiz for module 2
            Quiz quiz = new Quiz();
            quiz.setModuleID(m2.getId());
            quiz.setTitle("OOP Quiz");
            quiz.setTimeLimit(20);
            quizRepository.save(quiz);

            // Questions for quiz
            Question q1 = new Question();
            q1.setId(1001L); // Question entity uses manual @Id
            q1.setText("What is inheritance in Java?");
            q1.setType("MCQ");
            questionRepository.save(q1);

            AnswerOption a11 = new AnswerOption();
            a11.setQuestionId(q1.getId());
            a11.setText("A mechanism where one class acquires properties of another");
            a11.setIsCorrect(true);
            answerOptionRepository.save(a11);

            AnswerOption a12 = new AnswerOption();
            a12.setQuestionId(q1.getId());
            a12.setText("A type of interface implementation");
            a12.setIsCorrect(false);
            answerOptionRepository.save(a12);

            List<AnswerOption> q1Opts = new ArrayList<>();
            q1Opts.add(a11);
            q1Opts.add(a12);
            q1.setAnswerOptions(q1Opts);
            questionRepository.save(q1);

            List<Question> quizQuestions = new ArrayList<>();
            quizQuestions.add(q1);
            quiz.setQuestions(quizQuestions);
            quizRepository.save(quiz);

            // Course 2
            Course course2 = new Course();
            course2.setTitle("Spring Boot Fundamentals");
            course2.setDescription("Building REST APIs with Spring Boot");
            course2.setDuration("8 weeks");
            course2.setStartDate(new Date());
            Set<Tag> tags2 = new HashSet<>();
            tags2.add(tagJava);
            tags2.add(tagSpring);
            tags2.add(tagSQL);
            course2.setTags(tags2);
            courseRepository.save(course2);

            catBackend.setCourse(course2);
            categoryRepository.save(catBackend);

            Module sm1 = new Module();
            sm1.setTitle("Spring Boot Intro");
            sm1.setOrderIndex(1);
            sm1.setDescription("Starters, auto-config, application properties");
            sm1.setCourse(course2);
            moduleRepository.save(sm1);

            Module sm2 = new Module();
            sm2.setTitle("Data Access with JPA");
            sm2.setOrderIndex(2);
            sm2.setDescription("Entities, Repositories, Transactions");
            sm2.setCourse(course2);
            moduleRepository.save(sm2);

            List<Module> c2Modules = new ArrayList<>();
            c2Modules.add(sm1);
            c2Modules.add(sm2);
            course2.setModules(c2Modules);
            courseRepository.save(course2);

            Lesson s11 = new Lesson();
            s11.setTitle("Project Setup");
            s11.setContent("Create Spring Boot project");
            s11.setVideoURL("https://example.com/spring/setup");
            s11.setModule(sm1);
            lessonRepository.save(s11);

            Lesson s12 = new Lesson();
            s12.setTitle("Configuration and Profiles");
            s12.setContent("Manage environments");
            s12.setVideoURL("https://example.com/spring/profiles");
            s12.setModule(sm1);
            lessonRepository.save(s12);

            List<Lesson> sm1Lessons = new ArrayList<>();
            sm1Lessons.add(s11);
            sm1Lessons.add(s12);
            sm1.setLessons(sm1Lessons);
            moduleRepository.save(sm1);

            Lesson s21 = new Lesson();
            s21.setTitle("Entities and Repositories");
            s21.setContent("Define entities and Spring Data repositories");
            s21.setVideoURL("https://example.com/spring/jpa/entities");
            s21.setModule(sm2);
            lessonRepository.save(s21);

            Lesson s22 = new Lesson();
            s22.setTitle("Transactions");
            s22.setContent("Transactional boundaries and pitfalls");
            s22.setVideoURL("https://example.com/spring/jpa/tx");
            s22.setModule(sm2);
            lessonRepository.save(s22);

            List<Lesson> sm2Lessons = new ArrayList<>();
            sm2Lessons.add(s21);
            sm2Lessons.add(s22);
            sm2.setLessons(sm2Lessons);
            moduleRepository.save(sm2);
        };
    }
}
