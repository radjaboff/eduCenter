package com.educenter.grade.mapper;

import com.educenter.assignment.entity.Assignment;
import com.educenter.grade.dto.GradeRequest;
import com.educenter.grade.dto.GradeResponse;
import com.educenter.grade.entity.Grade;
import com.educenter.group.entity.Group;
import com.educenter.user.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/** Grade entity va DTO o'rtasida o'giradi. */
@Component
public class GradeMapper {

    public Grade toEntity(GradeRequest request, User student, Group group, Assignment assignment) {
        return Grade.builder()
                .student(student)
                .group(group)
                .assignment(assignment)
                .type(request.type())
                .score(request.score())
                .comment(request.comment())
                .gradedAt(LocalDateTime.now())
                .build();
    }

    public void updateEntity(Grade grade, GradeRequest request, User student, Group group, Assignment assignment) {
        grade.setStudent(student);
        grade.setGroup(group);
        grade.setAssignment(assignment);
        grade.setType(request.type());
        grade.setScore(request.score());
        grade.setComment(request.comment());
        grade.setGradedAt(LocalDateTime.now());
    }

    public GradeResponse toResponse(Grade grade) {
        Assignment assignment = grade.getAssignment();
        return new GradeResponse(
                grade.getId(),
                grade.getStudent().getId(),
                grade.getStudent().getFullName(),
                grade.getGroup().getId(),
                grade.getGroup().getName(),
                assignment != null ? assignment.getId() : null,
                assignment != null ? assignment.getTitle() : null,
                grade.getType(),
                grade.getScore(),
                grade.getComment(),
                grade.getGradedAt()
        );
    }
}
