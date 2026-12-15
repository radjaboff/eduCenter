package com.educenter.assignment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Vazifa javobi: kiruvchi ma'lumot. */
public record SubmissionRequest(
        @NotNull(message = "Assignment id bo'sh bo'lmasligi kerak")
        Integer assignmentId,

        @NotNull(message = "Student id bo'sh bo'lmasligi kerak")
        Integer studentId,

        @NotBlank(message = "Javob matni yoki linki bo'sh bo'lmasligi kerak")
        String answer
) {
}
