package com.educenter.assignment.dto;

import java.time.LocalDateTime;

/** Vazifa javobi: chiquvchi ma'lumot. */
public record SubmissionResponse(
        Integer id,
        Integer assignmentId,
        String assignmentTitle,
        Integer studentId,
        String studentName,
        String answer,
        LocalDateTime submittedAt
) {
}
