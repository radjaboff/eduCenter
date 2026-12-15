package com.educenter.assignment.entity;

import com.educenter.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/** Vazifa javobi jadvali. */
@Entity
@Table(name = "submissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Qaysi vazifaga topshirilgani */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assignment_id", nullable = false)
    private Assignment assignment;

    /** Qaysi o'quvchi topshirgani */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    /** Javob matni yoki linki */
    @Column(nullable = false, length = 2000)
    private String answer;

    /** Topshirilgan vaqt */
    @Column(name = "submitted_at", nullable = false)
    private LocalDateTime submittedAt;
}
