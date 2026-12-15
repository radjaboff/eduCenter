package com.educenter.lesson.entity;

import com.educenter.group.entity.Group;
import com.educenter.lesson.enums.LessonStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/** Dars jadvali. */
@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Dars qaysi guruhniki */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    /** Dars sanasi */
    @Column(name = "lesson_date", nullable = false)
    private LocalDate lessonDate;

    /** Dars mavzusi (ixtiyoriy) */
    @Column(length = 255)
    private String topic;

    /** Modul raqami (1-modul, 2-modul...) */
    @Column(name = "module_number", nullable = false)
    @Builder.Default
    private int moduleNumber = 1;

    /** Dars holati (rejalashtirilgan, yakunlangan, bekor qilingan) */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LessonStatus status;
}
