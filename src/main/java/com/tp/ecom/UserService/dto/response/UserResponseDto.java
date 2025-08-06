package com.tp.ecom.UserService.dto.response;

import com.tp.ecom.UserService.entity.Role;
import lombok.Data;

import java.sql.Timestamp;
import java.util.UUID;

@Data
public class UserResponseDto {
    private String fullName;
    private String email;
    private final String password = "*********";
    private String phoneNumber;
    private Role role = Role.BUYER;
}
