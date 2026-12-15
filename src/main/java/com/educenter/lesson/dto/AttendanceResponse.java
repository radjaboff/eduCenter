package com.educenter.lesson.dto;

import com.educenter.lesson.entity.AttendanceStatus;

/** Davomat: chiquvchi ma'lumot. */
public record AttendanceResponse(
        Integer studentId,
        Integer groupId,
        AttendanceStatus status
) {
}
