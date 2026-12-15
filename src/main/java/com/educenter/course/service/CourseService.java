package com.educenter.course.service;

import com.educenter.common.exception.ResourceNotFoundException;
import com.educenter.common.exception.exceptions.ConflictException;
import com.educenter.course.dto.CourseRequest;
import com.educenter.course.dto.CourseResponse;
import com.educenter.course.entity.Course;
import com.educenter.course.mapper.CourseMapper;
import com.educenter.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/** Kurs bo'yicha biznes-mantiq. */
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseResponse create(CourseRequest request) {
        if (courseRepository.existsByNameIgnoreCase(request.name())) {
            throw new ConflictException("Bunday kurs Allaqachon mavjud");
        }
        Course saved =  courseRepository.save(courseMapper.toEntity(request));
        return courseMapper.toResponse(saved);
    }

    public CourseResponse getById(Integer id) {
        return courseMapper.toResponse(findOrThrow(id));
    }

    public List<CourseResponse> getAll() {
        return courseRepository.findAll().stream()
                .map(courseMapper::toResponse)
                .toList();
    }

    public CourseResponse update(Integer id, CourseRequest request) {
        Course course = findOrThrow(id);
        course.setName(request.name());
        course.setPrice(request.price());
        course.setDurationMonths(request.duration());
        courseRepository.save(course);
        return courseMapper.toResponse(course);
    }

    public void delete(Integer id ) {
        courseRepository.deleteById(id);
    }

    private Course findOrThrow(Integer id) {
        return courseRepository.findById(id).
                orElseThrow( () -> new ResourceNotFoundException("Kurs topilmadi "+id));
    }

}
