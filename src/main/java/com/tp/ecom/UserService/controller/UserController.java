package com.tp.ecom.UserService.controller;

import com.tp.ecom.UserService.dto.request.LoginRequestDto;
import com.tp.ecom.UserService.dto.request.RegistrationRequestDto;
import com.tp.ecom.UserService.dto.response.GlobalResponseDto;
import com.tp.ecom.UserService.dto.response.UserResponseDto;
import com.tp.ecom.UserService.services.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<GlobalResponseDto> register(@RequestBody RegistrationRequestDto requestDto) {
        return ResponseEntity.ok(new GlobalResponseDto("Registration successfull!!", false, userService.registerUser(requestDto)));
    }

    @PostMapping("/login")
    public ResponseEntity<GlobalResponseDto> login(@RequestBody LoginRequestDto requestDto) {
        return ResponseEntity.ok(new GlobalResponseDto("Login Successfull", false, userService.loginUser(requestDto)));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<GlobalResponseDto> forgotPassword(@RequestBody LoginRequestDto requestDto) {
        return ResponseEntity.ok(new GlobalResponseDto("Password Changed Successfully", false, userService.forgotPassword(requestDto)));
    }

    @GetMapping("/get-all-users")
    public ResponseEntity<GlobalResponseDto> getAllUsers(){
        List<UserResponseDto> allusers = userService.getAllusers();
        GlobalResponseDto usersFetched = new GlobalResponseDto("All users Fetched", false, allusers);
        return ResponseEntity.ok(usersFetched);
    }

}
