package com.educenter.grade.dto;

import com.educenter.grade.entity.GradeType;

import java.time.LocalDateTime;

/** Baho: chiquvchi ma'lumot. */
public record GradeResponse(
        Integer id,
        Integer studentId,
        String studentName,
        Integer groupId,
        String groupName,
        Integer assignmentId,
        String assignmentTitle,
        GradeType type,
        int score,
        String comment,
        LocalDateTime gradedAt
) {
}
