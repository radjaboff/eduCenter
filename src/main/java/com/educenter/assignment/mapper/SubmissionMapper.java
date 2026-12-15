package com.educenter.assignment.mapper;

import com.educenter.assignment.dto.SubmissionRequest;
import com.educenter.assignment.dto.SubmissionResponse;
import com.educenter.assignment.entity.Assignment;
import com.educenter.assignment.entity.Submission;
import com.educenter.user.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/** Submission entity va DTO o'rtasida o'giradi. */
@Component
public class SubmissionMapper {

    public Submission toEntity(SubmissionRequest request, Assignment assignment, User student) {
        return Submission.builder()
                .assignment(assignment)
                .student(student)
                .answer(request.answer())
                .submittedAt(LocalDateTime.now())
                .build();
    }

    public SubmissionResponse toResponse(Submission submission) {
        return new SubmissionResponse(
                submission.getId(),
                submission.getAssignment().getId(),
                submission.getAssignment().getTitle(),
                submission.getStudent().getId(),
                submission.getStudent().getFullName(),
                submission.getAnswer(),
                submission.getSubmittedAt()
        );
    }
}
