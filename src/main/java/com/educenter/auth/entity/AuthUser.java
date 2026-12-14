package com.educenter.auth.entity;

import com.educenter.user.entity.Role;
import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.web.bind.annotation.RestController;

@Getter
@Entity
public class AuthUser {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id;
    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;



}
