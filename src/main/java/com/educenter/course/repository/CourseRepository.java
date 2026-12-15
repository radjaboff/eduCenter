package com.educenter.course.repository;

import com.educenter.course.dto.CourseResponse;
import com.educenter.course.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

/** Course uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface CourseRepository extends JpaRepository<Course, Integer> {

     boolean existByNameIgnoreCase(String name);



}
