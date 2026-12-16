package com.educenter.assignment.controller;

import com.educenter.assignment.dto.SubmissionRequest;
import com.educenter.assignment.dto.SubmissionResponse;
import com.educenter.assignment.service.SubmissionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Vazifa javobi bo'yicha HTTP endpointlar. */
@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    /** Vazifaga javob topshirish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    @PostMapping
    public ResponseEntity<Void> submit(@Valid @RequestBody SubmissionRequest request) {
        submissionService.submit(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /** Barcha topshirilgan javoblarni olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @GetMapping
    public ResponseEntity<List<SubmissionResponse>> getAll() {
        return ResponseEntity.ok(submissionService.getAll());
    }

    /** ID bo'yicha bitta javobni olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping("/{id}")
    public ResponseEntity<SubmissionResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(submissionService.getById(id));
    }

    /** Vazifa ID bo'yicha javoblarni olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @GetMapping("/assignment/{assignmentId}")
    public ResponseEntity<List<SubmissionResponse>> getByAssignmentId(@PathVariable Integer assignmentId) {
        return ResponseEntity.ok(submissionService.getByAssignmentId(assignmentId));
    }

    /** O'quvchi ID bo'yicha javoblarni olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<SubmissionResponse>> getByStudentId(@PathVariable Integer studentId) {
        return ResponseEntity.ok(submissionService.getByStudentId(studentId));
    }

    /** Topshirilgan javobni yangilash. */
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateAnswer(@PathVariable Integer id, @RequestParam @NotBlank String answer) {
        submissionService.updateAnswer(id, answer);
        return ResponseEntity.ok().build();
    }

    /** Topshirilgan javobni o'chirish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        submissionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
