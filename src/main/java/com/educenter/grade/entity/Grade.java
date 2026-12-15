package com.educenter.grade.entity;

import com.educenter.assignment.entity.Assignment;
import com.educenter.group.entity.Group;
import com.educenter.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/** Baho jadvali. */
@Entity
@Table(name = "grades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Baholangan o'quvchi */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    /** Qaysi guruh bo'yicha baho */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    /** Qaysi vazifa bo'yicha (EXAM bo'lsa null bo'lishi mumkin) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    /** Baho turi (ASSIGNMENT yoki EXAM) */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private GradeType type;

    /** Qo'yilgan ball */
    @Column(nullable = false)
    private int score;

    /** O'qituvchi izohi */
    @Column(length = 500)
    private String comment;

    /** Baholangan vaqt */
    @Column(name = "graded_at", nullable = false)
    private LocalDateTime gradedAt;
}
