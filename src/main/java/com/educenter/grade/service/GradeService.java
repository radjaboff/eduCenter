package com.educenter.grade.service;

import com.educenter.assignment.entity.Assignment;
import com.educenter.assignment.repository.AssignmentRepository;
import com.educenter.common.exception.exceptions.ConflictException;
import com.educenter.common.exception.exceptions.NotFoundException;
import com.educenter.grade.dto.GradeRequest;
import com.educenter.grade.dto.GradeResponse;
import com.educenter.grade.entity.Grade;
import com.educenter.grade.mapper.GradeMapper;
import com.educenter.grade.repository.GradeRepository;
import com.educenter.group.entity.Group;
import com.educenter.group.repository.GroupRepository;
import com.educenter.user.entity.User;
import com.educenter.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Baho bo'yicha biznes-mantiq. */
@Service
@RequiredArgsConstructor
public class GradeService {

    private final GradeRepository gradeRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final AssignmentRepository assignmentRepository;
    private final GradeMapper gradeMapper;

    @Transactional
    public void create(GradeRequest request) {
        User student = findStudent(request.studentId());
        Group group = findGroup(request.groupId());
        Assignment assignment = resolveAssignment(request.assignmentId(), request.score());

        Grade grade = gradeMapper.toEntity(request, student, group, assignment);
        gradeRepository.save(grade);
    }

    @Transactional(readOnly = true)
    public GradeResponse getById(Integer id) {
        return gradeMapper.toResponse(findGrade(id));
    }

    @Transactional(readOnly = true)
    public List<GradeResponse> getAll() {
        return gradeRepository.findAll()
                .stream()
                .map(gradeMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<GradeResponse> getByStudentId(Integer studentId) {
        return gradeRepository.findAllByStudentId(studentId)
                .stream()
                .map(gradeMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<GradeResponse> getByGroupId(Integer groupId) {
        return gradeRepository.findAllByGroupId(groupId)
                .stream()
                .map(gradeMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<GradeResponse> getByAssignmentId(Integer assignmentId) {
        return gradeRepository.findAllByAssignmentId(assignmentId)
                .stream()
                .map(gradeMapper::toResponse)
                .toList();
    }

    @Transactional
    public void update(Integer id, GradeRequest request) {
        Grade grade = findGrade(id);
        User student = findStudent(request.studentId());
        Group group = findGroup(request.groupId());
        Assignment assignment = resolveAssignment(request.assignmentId(), request.score());

        gradeMapper.updateEntity(grade, request, student, group, assignment);
        gradeRepository.save(grade);
    }

    @Transactional
    public void delete(Integer id) {
        if (!gradeRepository.existsById(id)) {
            throw new NotFoundException("Baho topilmadi: " + id);
        }
        gradeRepository.deleteById(id);
    }

    private Grade findGrade(Integer id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Baho topilmadi: " + id));
    }

    private User findStudent(Integer studentId) {
        return userRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("O'quvchi topilmadi: " + studentId));
    }

    private Group findGroup(Integer groupId) {
        return groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Guruh topilmadi: " + groupId));
    }

    private Assignment resolveAssignment(Integer assignmentId, int score) {
        if (assignmentId == null) {
            return null;
        }
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new NotFoundException("Vazifa topilmadi: " + assignmentId));
        if (score > assignment.getMaxScore()) {
            throw new ConflictException("Ball vazifaning maksimal ballidan (" + assignment.getMaxScore() + ") katta bo'lmasligi kerak");
        }
        return assignment;
    }
}
