package com.bohdan.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 35)
    private String firstName;

    @Column(name = "second_name", nullable = false, length = 35)
    private String secondName;

    @Column(name = "is_student")
    private boolean isStudent = false;

    @Column(name = "password")
    private String password;

    @Column(name = "email", unique = true)
    private String email;

}