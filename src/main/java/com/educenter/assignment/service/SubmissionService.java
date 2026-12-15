package com.educenter.assignment.service;

import com.educenter.assignment.dto.SubmissionRequest;
import com.educenter.assignment.dto.SubmissionResponse;
import com.educenter.assignment.entity.Assignment;
import com.educenter.assignment.entity.Submission;
import com.educenter.assignment.mapper.SubmissionMapper;
import com.educenter.assignment.repository.AssignmentRepository;
import com.educenter.assignment.repository.SubmissionRepository;
import com.educenter.common.exception.exceptions.ConflictException;
import com.educenter.common.exception.exceptions.NotFoundException;
import com.educenter.user.entity.User;
import com.educenter.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/** Vazifa javobi bo'yicha biznes-mantiq. */
@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final SubmissionMapper submissionMapper;

    @Transactional
    public void submit(SubmissionRequest request) {
        if (submissionRepository.existsByAssignmentIdAndStudentId(request.assignmentId(), request.studentId())) {
            throw new ConflictException("Bu o'quvchi ushbu vazifani allaqachon topshirgan");
        }

        Assignment assignment = assignmentRepository.findById(request.assignmentId())
                .orElseThrow(() -> new NotFoundException("Vazifa topilmadi: " + request.assignmentId()));
        User student = userRepository.findById(request.studentId())
                .orElseThrow(() -> new NotFoundException("O'quvchi topilmadi: " + request.studentId()));

        Submission submission = submissionMapper.toEntity(request, assignment, student);
        submissionRepository.save(submission);
    }

    @Transactional(readOnly = true)
    public SubmissionResponse getById(Integer id) {
        return submissionMapper.toResponse(findSubmission(id));
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> getAll() {
        return submissionRepository.findAll()
                .stream()
                .map(submissionMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> getByAssignmentId(Integer assignmentId) {
        return submissionRepository.findAllByAssignmentId(assignmentId)
                .stream()
                .map(submissionMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> getByStudentId(Integer studentId) {
        return submissionRepository.findAllByStudentId(studentId)
                .stream()
                .map(submissionMapper::toResponse)
                .toList();
    }

    @Transactional
    public void updateAnswer(Integer id, String answer) {
        Submission submission = findSubmission(id);
        submission.setAnswer(answer);
        submission.setSubmittedAt(LocalDateTime.now());
        submissionRepository.save(submission);
    }

    @Transactional
    public void delete(Integer id) {
        if (!submissionRepository.existsById(id)) {
            throw new NotFoundException("Topshirilgan javob topilmadi: " + id);
        }
        submissionRepository.deleteById(id);
    }

    private Submission findSubmission(Integer id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Topshirilgan javob topilmadi: " + id));
    }
}
