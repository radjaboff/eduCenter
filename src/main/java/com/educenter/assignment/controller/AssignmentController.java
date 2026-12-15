package com.educenter.assignment.controller;

import com.educenter.assignment.dto.AssignmentRequest;
import com.educenter.assignment.dto.AssignmentResponse;
import com.educenter.assignment.service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Vazifa bo'yicha HTTP endpointlar. */
@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    /** Yangi vazifa yaratish. */
    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody AssignmentRequest request) {
        assignmentService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /** Barcha vazifalarni olish. */
    @GetMapping
    public ResponseEntity<List<AssignmentResponse>> getAll() {
        return ResponseEntity.ok(assignmentService.getAll());
    }

    /** ID bo'yicha vazifani olish. */
    @GetMapping("/{id}")
    public ResponseEntity<AssignmentResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(assignmentService.getById(id));
    }

    /** Guruh ID bo'yicha vazifalarni olish. */
    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<AssignmentResponse>> getByGroupId(@PathVariable Integer groupId) {
        return ResponseEntity.ok(assignmentService.getByGroupId(groupId));
    }

    /** Vazifani yangilash. */
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Integer id, @Valid @RequestBody AssignmentRequest request) {
        assignmentService.update(id, request);
        return ResponseEntity.ok().build();
    }

    /** Vazifani o'chirish. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        assignmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
