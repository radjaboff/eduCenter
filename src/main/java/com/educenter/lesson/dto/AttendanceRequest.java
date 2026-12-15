package com.educenter.lesson.dto;

import com.educenter.lesson.entity.AttendanceStatus;


/** Davomat: kiruvchi ma'lumot. */
public record AttendanceRequest(
        Integer studentId,
        Integer groupId,
        AttendanceStatus status
) {
}
