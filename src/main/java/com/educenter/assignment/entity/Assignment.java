package com.educenter.assignment.entity;

import com.educenter.group.entity.Group;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/** Vazifa jadvali. */
@Entity
@Table(name = "assignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Vazifa qaysi guruhga berilgan */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    /** Vazifa sarlavhasi */
    @Column(nullable = false, length = 150)
    private String title;

    /** Vazifa tavsifi */
    @Column(length = 1000)
    private String description;

    /** Topshirish muddati */
    @Column(nullable = false)
    private LocalDate deadline;

    /** Maksimal ball (standart 100) */
    @Column(name = "max_score", nullable = false)
    @Builder.Default
    private int maxScore = 100;
}
