package com.tp.ecom.UserService.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Entity
@Data
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;
//    private Role role = Role.BUYER;
    private String role = String.valueOf(Role.BUYER);
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private boolean isActive;

}
