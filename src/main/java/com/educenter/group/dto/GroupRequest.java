package com.educenter.group.dto;

import com.educenter.group.enums.GroupStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Guruh: kiruvchi ma'lumot. */
public record GroupRequest(
        @NotNull(message = "Course id bo'sh bo'lmasligi kerak")
        Integer courseId,

        @NotNull(message = "Teacher id bo'sh bo'lmasligi kerak")
        Integer teacherId,

        @NotBlank(message = "Guruh nomi bo'sh bo'lmasligi kerak")
        String name,

        @Min(value = 1, message = "Darslar soni kamida 1 bo'lishi kerak")
        Integer lessonsPerModule,

        GroupStatus status
) {
}
