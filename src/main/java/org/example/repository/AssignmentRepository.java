package org.example.repository;

import org.example.dao.AnswerOption;
import org.example.dao.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface AssignmentRepository  extends JpaRepository<Assignment, Long> {
}
