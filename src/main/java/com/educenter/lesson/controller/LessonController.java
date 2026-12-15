package com.educenter.lesson.controller;

import com.educenter.lesson.dto.AttendanceRequest;
import com.educenter.lesson.enums.LessonStatus;
import com.educenter.lesson.service.LessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Dars bo'yicha HTTP endpointlar. */

@RestController
@RequestMapping("/api/lesson")
public class LessonController {


    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @PreAuthorize("hasRole('ROLE_TEACHER')")
    @PostMapping("/start/{lessonId}")
    public ResponseEntity<Void> startLesson(
            @PathVariable Integer lessonId) {
        lessonService.startLesson(lessonId);
        return ResponseEntity.ok().build();
    }


    @PreAuthorize("hasRole('ROLE_TEACHER')")
    @PostMapping("interact/{lessonId}")
    public ResponseEntity<Void> lessonInteraction(@PathVariable Integer lessonId,
                                                  @RequestBody LessonStatus lessonStatus) {
        lessonService.lessonInteraction(lessonId, lessonStatus);
        return ResponseEntity.ok().build();
    }








}
