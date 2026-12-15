package com.educenter.lesson.repository;

import com.educenter.lesson.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

/** Attendance uchun baza so'rovlari. JpaRepository'dan meros oladi. */
public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
}
