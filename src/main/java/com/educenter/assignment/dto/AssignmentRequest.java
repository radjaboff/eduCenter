package com.educenter.assignment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/** Vazifa: kiruvchi ma'lumot. */
public record AssignmentRequest(
        @NotNull(message = "Group id bo'sh bo'lmasligi kerak")
        Integer groupId,

        @NotBlank(message = "Vazifa nomi bo'sh bo'lmasligi kerak")
        String title,

        String description,

        @NotNull(message = "Deadline bo'sh bo'lmasligi kerak")
        LocalDate deadline,

        @Min(value = 1, message = "Maksimal ball kamida 1 bo'lishi kerak")
        Integer maxScore
) {
}
