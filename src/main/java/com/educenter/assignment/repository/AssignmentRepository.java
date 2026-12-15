package com.educenter.assignment.repository;

import com.educenter.assignment.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Assignment uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface AssignmentRepository extends JpaRepository<Assignment, Integer> {

    List<Assignment> findAllByGroupId(Integer groupId);
}
