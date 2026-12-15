package com.educenter.lesson.service;

import com.educenter.common.exception.exceptions.NotFoundException;
import com.educenter.common.exception.exceptions.UserNotFoundException;
import com.educenter.group.entity.Group;
import com.educenter.group.repository.GroupRepository;
import com.educenter.lesson.dto.AttendanceRequest;
import com.educenter.lesson.entity.Attendance;
import com.educenter.lesson.entity.Lesson;
import com.educenter.lesson.enums.LessonStatus;
import com.educenter.lesson.repository.AttendanceRepository;
import com.educenter.lesson.repository.LessonRepository;
import com.educenter.user.entity.User;
import com.educenter.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Dars bo'yicha biznes-mantiq. */
@Service
public class LessonService {

    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final AttendanceRepository attendanceRepository;
    private final AttendanceService attendanceService;
    private final LessonRepository lessonRepository;

    public LessonService(UserRepository userRepository, GroupRepository groupRepository, AttendanceRepository attendanceRepository, AttendanceService attendanceService, LessonRepository lessonRepository) {
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
        this.attendanceRepository = attendanceRepository;
        this.attendanceService = attendanceService;
        this.lessonRepository = lessonRepository;
    }

    @Transactional
    public void startLesson(Integer groupId) {

        Group group = groupRepository.findById(groupId).orElseThrow(() -> new NotFoundException("Group not found"));

        Lesson lesson = Lesson.builder()
                .group(group)
                .lessonDate(LocalDate.now())
                .status(LessonStatus.ONGOING)
                .build();
        group.getLessons().add(lesson);


    }


    public void lessonInteraction(Integer lessonId, LessonStatus lessonStatus) {
        Lesson lesson = lessonRepository.findById(lessonId).orElseThrow(() -> new NotFoundException("Lesson not found"));
        lesson.setStatus(lessonStatus);
        Group group = lesson.getGroup();

        switch(lessonStatus) {
            case CANCELED -> group.getLessons().remove(lesson);
            case FINISHED -> {
                if (isModuleOver(group)) {
                    group.setCurrentModule(group.getCurrentModule()+1);
                }
            }
        }

    }




    public boolean isModuleOver(Group group) {
        return group.getLessons().size()  % 12 == 0;
    }



}
