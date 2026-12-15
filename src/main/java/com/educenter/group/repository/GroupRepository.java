package com.educenter.group.repository;

import com.educenter.group.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Group uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface GroupRepository extends JpaRepository<Group, Integer> {

    List<Group> findAllByCourseId(Integer courseId);

    List<Group> findAllByTeacherId(Integer teacherId);

    boolean existsByNameAndCourseId(String name, Integer courseId);
}
