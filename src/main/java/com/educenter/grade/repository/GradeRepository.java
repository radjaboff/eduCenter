package com.educenter.grade.repository;

import com.educenter.grade.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Grade uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface GradeRepository extends JpaRepository<Grade, Integer> {

    List<Grade> findAllByStudentId(Integer studentId);

    List<Grade> findAllByGroupId(Integer groupId);

    List<Grade> findAllByAssignmentId(Integer assignmentId);
}
