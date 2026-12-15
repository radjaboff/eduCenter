package com.educenter.assignment.service;

import com.educenter.assignment.dto.AssignmentRequest;
import com.educenter.assignment.dto.AssignmentResponse;
import com.educenter.assignment.entity.Assignment;
import com.educenter.assignment.mapper.AssignmentMapper;
import com.educenter.assignment.repository.AssignmentRepository;
import com.educenter.common.exception.exceptions.NotFoundException;
import com.educenter.group.entity.Group;
import com.educenter.group.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Vazifa bo'yicha biznes-mantiq. */
@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final GroupRepository groupRepository;
    private final AssignmentMapper assignmentMapper;

    @Transactional
    public void create(AssignmentRequest request) {
        Group group = findGroup(request.groupId());
        Assignment assignment = assignmentMapper.toEntity(request, group);
        assignmentRepository.save(assignment);
    }

    @Transactional(readOnly = true)
    public AssignmentResponse getById(Integer id) {
        return assignmentMapper.toResponse(findAssignment(id));
    }

    @Transactional(readOnly = true)
    public List<AssignmentResponse> getAll() {
        return assignmentRepository.findAll()
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AssignmentResponse> getByGroupId(Integer groupId) {
        return assignmentRepository.findAllByGroupId(groupId)
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    @Transactional
    public void update(Integer id, AssignmentRequest request) {
        Assignment assignment = findAssignment(id);
        Group group = findGroup(request.groupId());
        assignmentMapper.updateEntity(assignment, request, group);
        assignmentRepository.save(assignment);
    }

    @Transactional
    public void delete(Integer id) {
        if (!assignmentRepository.existsById(id)) {
            throw new NotFoundException("Vazifa topilmadi: " + id);
        }
        assignmentRepository.deleteById(id);
    }

    private Assignment findAssignment(Integer id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vazifa topilmadi: " + id));
    }

    private Group findGroup(Integer groupId) {
        return groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Guruh topilmadi: " + groupId));
    }
}
