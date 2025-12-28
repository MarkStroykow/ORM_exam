package org.example.service;

import org.example.dao.Course;
import org.example.dao.CourseReview;
import org.example.dao.User;
import org.example.dto.CourseReviewDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.CourseRepository;
import org.example.repository.CourseReviewRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class CourseReviewServiceImpl implements CourseReviewService {
    private final CourseReviewRepository repo;
    private final CourseRepository courseRepo;
    private final UserRepository userRepo;

    CourseReviewServiceImpl(CourseReviewRepository repo, CourseRepository courseRepo, UserRepository userRepo) {
        this.repo = repo;
        this.courseRepo = courseRepo;
        this.userRepo = userRepo;
    }

    @Transactional
    public CourseReviewDTO create(CourseReviewDTO d) {
        CourseReview r = new CourseReview();
        r.setRating(d.rating);
        r.setComment(d.comment);
        r.setCreatedAt(d.createdAt);
        if (d.courseId != null) {
            Course c = courseRepo.findById(d.courseId).orElseThrow(
                    () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
            );
            r.setCourse(c);
        }
        if (d.studentId != null) {
            User u = userRepo.findById(d.studentId).orElseThrow();
            r.setStudent(u);
        }
        repo.save(r);
        return CourseReviewDTO.from(r);
    }

    public Optional<CourseReviewDTO> get(Long id) {
        return repo.findById(id).map(CourseReviewDTO::from);
    }

    public List<CourseReviewDTO> list() {
        return repo.findAll().stream().map(CourseReviewDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<CourseReviewDTO> update(Long id, CourseReviewDTO d) {
        return repo.findById(id).map(r -> {
            if (d.rating != null) r.setRating(d.rating);
            if (d.comment != null) r.setComment(d.comment);
            if (d.createdAt != null) r.setCreatedAt(d.createdAt);
            if (d.courseId != null) {
                Course c = courseRepo.findById(d.courseId).orElseThrow(
                        () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
                );
                r.setCourse(c);
            }
            if (d.studentId != null) {
                User u = userRepo.findById(d.studentId).orElseThrow();
                r.setStudent(u);
            }
            repo.save(r);
            return CourseReviewDTO.from(r);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
