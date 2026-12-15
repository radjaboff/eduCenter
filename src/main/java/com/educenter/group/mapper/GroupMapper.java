package com.educenter.group.mapper;

import com.educenter.course.entity.Course;
import com.educenter.group.dto.GroupRequest;
import com.educenter.group.dto.GroupResponse;
import com.educenter.group.entity.Group;
import com.educenter.group.enums.GroupStatus;
import com.educenter.user.entity.User;
import org.springframework.stereotype.Component;

/** Group entity va DTO o'rtasida o'giradi. */
@Component
public class GroupMapper {

    public Group toEntity(GroupRequest request, Course course, User teacher) {
        return Group.builder()
                .course(course)
                .teacher(teacher)
                .name(request.name())
                .lessonsPerModule(request.lessonsPerModule() != null ? request.lessonsPerModule() : 12)
                .status(request.status() != null ? request.status() : GroupStatus.TRUE)
                .build();
    }

    public void updateEntity(Group group, GroupRequest request, Course course, User teacher) {
        group.setCourse(course);
        group.setTeacher(teacher);
        group.setName(request.name());
        if (request.lessonsPerModule() != null) {
            group.setLessonsPerModule(request.lessonsPerModule());
        }
        if (request.status() != null) {
            group.setStatus(request.status());
        }
    }

    public GroupResponse toResponse(Group group) {
        return new GroupResponse(
                group.getId(),
                group.getCourse().getId(),
                group.getCourse().getName(),
                group.getTeacher().getId(),
                group.getTeacher().getFullName(),
                group.getName(),
                group.getLessonsPerModule(),
                group.getStatus()
        );
    }
}
