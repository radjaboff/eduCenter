package com.educenter.assignment.mapper;

import com.educenter.assignment.dto.AssignmentRequest;
import com.educenter.assignment.dto.AssignmentResponse;
import com.educenter.assignment.entity.Assignment;
import com.educenter.group.entity.Group;
import org.springframework.stereotype.Component;

/** Assignment entity va DTO o'rtasida o'giradi. */
@Component
public class AssignmentMapper {

    public Assignment toEntity(AssignmentRequest request, Group group) {
        return Assignment.builder()
                .group(group)
                .title(request.title())
                .description(request.description())
                .deadline(request.deadline())
                .maxScore(request.maxScore() != null ? request.maxScore() : 100)
                .build();
    }

    public void updateEntity(Assignment assignment, AssignmentRequest request, Group group) {
        assignment.setGroup(group);
        assignment.setTitle(request.title());
        assignment.setDescription(request.description());
        assignment.setDeadline(request.deadline());
        if (request.maxScore() != null) {
            assignment.setMaxScore(request.maxScore());
        }
    }

    public AssignmentResponse toResponse(Assignment assignment) {
        return new AssignmentResponse(
                assignment.getId(),
                assignment.getGroup().getId(),
                assignment.getGroup().getName(),
                assignment.getTitle(),
                assignment.getDescription(),
                assignment.getDeadline(),
                assignment.getMaxScore()
        );
    }
}
