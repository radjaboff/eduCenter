package com.educenter.group.service.impl;

import com.educenter.common.exception.exceptions.ConflictException;
import com.educenter.common.exception.exceptions.NotFoundException;
import com.educenter.course.entity.Course;
import com.educenter.course.repository.CourseRepository;
import com.educenter.group.dto.GroupRequest;
import com.educenter.group.dto.GroupResponse;
import com.educenter.group.entity.Group;
import com.educenter.group.enums.GroupStatus;
import com.educenter.group.mapper.GroupMapper;
import com.educenter.group.repository.GroupRepository;
import com.educenter.group.service.GroupService;
import com.educenter.user.entity.User;
import com.educenter.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final GroupMapper groupMapper;

    @Override
    @Transactional
    public void create(GroupRequest request) {
        if (groupRepository.existsByNameAndCourseId(request.name(), request.courseId())) {
            throw new ConflictException("Bu kursda bunday nomli guruh allaqachon mavjud");
        }

        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new NotFoundException("Kurs topilmadi: " + request.courseId()));
        User teacher = userRepository.findById(request.teacherId())
                .orElseThrow(() -> new NotFoundException("O'qituvchi topilmadi: " + request.teacherId()));

        Group group = groupMapper.toEntity(request, course, teacher);
        groupRepository.save(group);
    }

    @Override
    @Transactional(readOnly = true)
    public GroupResponse getById(Integer id) {
        Group group = findGroup(id);
        return groupMapper.toResponse(group);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroupResponse> getAll() {
        return groupRepository.findAll()
                .stream()
                .map(groupMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroupResponse> getByCourseId(Integer courseId) {
        return groupRepository.findAllByCourseId(courseId)
                .stream()
                .map(groupMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroupResponse> getByTeacherId(Integer teacherId) {
        return groupRepository.findAllByTeacherId(teacherId)
                .stream()
                .map(groupMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void update(Integer id, GroupRequest request) {
        Group group = findGroup(id);
        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new NotFoundException("Kurs topilmadi: " + request.courseId()));
        User teacher = userRepository.findById(request.teacherId())
                .orElseThrow(() -> new NotFoundException("O'qituvchi topilmadi: " + request.teacherId()));

        groupMapper.updateEntity(group, request, course, teacher);
        groupRepository.save(group);
    }

    @Override
    @Transactional
    public void changeStatus(Integer id, GroupStatus status) {
        Group group = findGroup(id);
        group.setStatus(status);
        groupRepository.save(group);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!groupRepository.existsById(id)) {
            throw new NotFoundException("Guruh topilmadi: " + id);
        }
        groupRepository.deleteById(id);
    }

    private Group findGroup(Integer id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Guruh topilmadi: " + id));
    }
}
