package com.tp.ecom.UserService.dto.request;

import com.tp.ecom.UserService.entity.Role;
import lombok.Data;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Data
public class RegistrationRequestDto {
    private String fullName;
    private String email;
    private String password;
        private String phoneNumber;
}
