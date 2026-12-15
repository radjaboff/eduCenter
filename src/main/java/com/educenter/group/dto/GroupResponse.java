package com.educenter.group.dto;

import com.educenter.group.enums.GroupStatus;

/** Guruh: chiquvchi ma'lumot. */
public record GroupResponse(
        Integer id,
        Integer courseId,
        String courseName,
        Integer teacherId,
        String teacherName,
        String name,
        int lessonsPerModule,
        GroupStatus status
) {
}
