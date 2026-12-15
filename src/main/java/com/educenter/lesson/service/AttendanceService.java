package com.educenter.lesson.service;

import com.educenter.common.exception.exceptions.UserNotFoundException;
import com.educenter.group.entity.Group;
import com.educenter.lesson.dto.AttendanceRequest;
import com.educenter.lesson.entity.Attendance;
import com.educenter.lesson.repository.AttendanceRepository;
import com.educenter.user.entity.User;
import com.educenter.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {


    private final AttendanceRepository attendanceRepository;
    private final UserRepository userRepository;


    public void attend(AttendanceRequest attendanceRequest) {

    }



}
