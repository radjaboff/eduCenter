package com.educenter.grade.controller;

import com.educenter.grade.dto.GradeRequest;
import com.educenter.grade.dto.GradeResponse;
import com.educenter.grade.service.GradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Baho bo'yicha HTTP endpointlar. */
@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    /** Yangi baho qo'yish. */
    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody GradeRequest request) {
        gradeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /** Barcha baholarni olish. */
    @GetMapping
    public ResponseEntity<List<GradeResponse>> getAll() {
        return ResponseEntity.ok(gradeService.getAll());
    }

    /** ID bo'yicha bitta bahoni olish. */
    @GetMapping("/{id}")
    public ResponseEntity<GradeResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(gradeService.getById(id));
    }

    /** O'quvchi ID bo'yicha baholarni olish. */
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<GradeResponse>> getByStudentId(@PathVariable Integer studentId) {
        return ResponseEntity.ok(gradeService.getByStudentId(studentId));
    }

    /** Guruh ID bo'yicha baholarni olish. */
    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<GradeResponse>> getByGroupId(@PathVariable Integer groupId) {
        return ResponseEntity.ok(gradeService.getByGroupId(groupId));
    }

    /** Vazifa ID bo'yicha baholarni olish. */
    @GetMapping("/assignment/{assignmentId}")
    public ResponseEntity<List<GradeResponse>> getByAssignmentId(@PathVariable Integer assignmentId) {
        return ResponseEntity.ok(gradeService.getByAssignmentId(assignmentId));
    }

    /** Bahoni yangilash. */
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Integer id, @Valid @RequestBody GradeRequest request) {
        gradeService.update(id, request);
        return ResponseEntity.ok().build();
    }

    /** Bahoni o'chirish. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        gradeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
