package com.educenter.assignment.dto;

import java.time.LocalDate;

/** Vazifa: chiquvchi ma'lumot. */
public record AssignmentResponse(
        Integer id,
        Integer groupId,
        String groupName,
        String title,
        String description,
        LocalDate deadline,
        int maxScore
) {
}
