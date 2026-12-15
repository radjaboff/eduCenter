package com.educenter.grade.dto;

import com.educenter.grade.entity.GradeType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** Baho: kiruvchi ma'lumot. */
public record GradeRequest(
        @NotNull(message = "Student id bo'sh bo'lmasligi kerak")
        Integer studentId,

        @NotNull(message = "Group id bo'sh bo'lmasligi kerak")
        Integer groupId,

        Integer assignmentId,

        @NotNull(message = "Baho turi bo'sh bo'lmasligi kerak")
        GradeType type,

        @NotNull(message = "Ball bo'sh bo'lmasligi kerak")
        @Min(value = 0, message = "Ball 0 dan kam bo'lmasligi kerak")
        @Max(value = 100, message = "Ball 100 dan oshmasligi kerak")
        Integer score,

        String comment
) {
}
