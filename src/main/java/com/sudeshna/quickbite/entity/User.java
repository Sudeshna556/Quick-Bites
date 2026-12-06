package com.sudeshna.quickbite.entity;

import com.sudeshna.quickbite.enums.UserRoles;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // each email should be unique
    @Column(unique = true,nullable = false)
    private String email;

    @Column(nullable = false) //stores the HASH, never plain text
    private String password;

    @Enumerated(EnumType.STRING)
    private UserRoles role;


}
