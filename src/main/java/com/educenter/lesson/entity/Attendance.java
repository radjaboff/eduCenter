package com.educenter.lesson.entity;

import com.educenter.group.entity.Group;
import com.educenter.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

/** Davomat jadvali. */
@Entity
@Table(name = "attendances")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Attendance {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User student;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    @Enumerated(EnumType.STRING)
    private AttendanceStatus status;





}
