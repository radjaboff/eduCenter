package com.educenter.group.controller;

import com.educenter.group.dto.GroupRequest;
import com.educenter.group.dto.GroupResponse;
import com.educenter.group.enums.GroupStatus;
import com.educenter.group.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Guruh bo'yicha HTTP endpointlar. */
@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    /** Yangi guruh yaratish. */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody GroupRequest request) {
        groupService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /** Barcha guruhlar ro'yxatini olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping
    public ResponseEntity<List<GroupResponse>> getAll() {
        return ResponseEntity.ok(groupService.getAll());
    }

    /** ID bo'yicha bitta guruhni olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping("/{id}")
    public ResponseEntity<GroupResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(groupService.getById(id));
    }

    /** Kurs ID bo'yicha guruhlarni olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')")
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<GroupResponse>> getByCourseId(@PathVariable Integer courseId) {
        return ResponseEntity.ok(groupService.getByCourseId(courseId));
    }

    /** O'qituvchi ID bo'yicha guruhlarni olish. */
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<GroupResponse>> getByTeacherId(@PathVariable Integer teacherId) {
        return ResponseEntity.ok(groupService.getByTeacherId(teacherId));
    }

    /** Guruh ma'lumotlarini yangilash. */
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Integer id, @Valid @RequestBody GroupRequest request) {
        groupService.update(id, request);
        return ResponseEntity.ok().build();
    }

    /** Guruh holatini o'zgartirish. */
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> changeStatus(@PathVariable Integer id, @RequestParam GroupStatus status) {
        groupService.changeStatus(id, status);
        return ResponseEntity.ok().build();
    }

    /** Guruhni o'chirish. */
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        groupService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
