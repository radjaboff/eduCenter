package com.educenter.assignment.repository;

import com.educenter.assignment.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Submission uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface SubmissionRepository extends JpaRepository<Submission, Integer> {

    List<Submission> findAllByAssignmentId(Integer assignmentId);

    List<Submission> findAllByStudentId(Integer studentId);

    boolean existsByAssignmentIdAndStudentId(Integer assignmentId, Integer studentId);
}
