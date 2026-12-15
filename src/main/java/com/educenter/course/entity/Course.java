package com.educenter.course.entity;

import com.educenter.common.entity.BaseEntity;
import com.educenter.group.entity.Group;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Kurs jadvali. */
@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course extends BaseEntity {

    public static Course builder;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Kurs nomi */
    @Column(nullable = false, length = 150)
    private String name;


    /** Kurs narxi (pul uchun BigDecimal) */
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal price;

    /** Davomiyligi (oyda) */
    @Column(name = "duration_months", nullable = false)
    private int durationMonths;

    /** Kursga tegishli guruhlar */
    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Group> groups = new ArrayList<>();

}
