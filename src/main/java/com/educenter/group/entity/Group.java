package com.educenter.group.entity;

import com.educenter.course.entity.Course;
import com.educenter.group.enums.GroupStatus;
import com.educenter.lesson.entity.Lesson;
import com.educenter.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/** Guruh jadvali. */
@Entity
@Table(name = "groups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Guruh o'qiydigan kurs */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    /** Guruh o'qituvchisi */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private User teacher;

    /** Guruh nomi */
    @Column(nullable = false, length = 100)
    private String name;

    /** Har bir moduldagi darslar soni (standart 12, markazga qarab 8/12/20) */
    @Column(name = "lessons_per_module", nullable = false)
    @Builder.Default
    private int lessonsPerModule = 12;

    /** Joriy modul raqami */
    @Column(name = "current_module", nullable = false)
    @Builder.Default
    private int currentModule = 1;

    /** Guruh holati */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private GroupStatus status;

    /** Guruhdagi darslar */
    @OneToMany(mappedBy = "group", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Lesson> lessons = new ArrayList<>();

}
