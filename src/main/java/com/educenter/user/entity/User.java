package com.educenter.user.entity;

import com.educenter.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@Entity
@Table(name = "users") // "user" PostgreSQL'da band so'z
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    /** Ism va familiya. */
    @Column(nullable = false, length = 100)
    private String fullName;

    /** Tizimga kirish logini, takrorlanmaydi. */
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    /** BCrypt bilan shifrlangan parol. */
    @Column(nullable = false)
    private String password;

    /** Telefon raqami. */
    @Column(length = 20)
    private String phone;

    /** Foydalanuvchi roli. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    /** O'quvchining ota-onasi; boshqa rollarda null. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private User parent;

    /** Akkaunt faolmi. */
    @Column(nullable = false)
    private boolean active = true;
}




