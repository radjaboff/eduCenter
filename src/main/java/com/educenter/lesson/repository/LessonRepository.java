package com.educenter.lesson.repository;

import com.educenter.lesson.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

/** Lesson uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface LessonRepository extends JpaRepository<Lesson, Integer> {
}
