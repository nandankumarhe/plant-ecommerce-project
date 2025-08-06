package com.tp.ecom.UserService.services.service;

import com.tp.ecom.UserService.dto.request.LoginRequestDto;
import com.tp.ecom.UserService.dto.request.RegistrationRequestDto;
import com.tp.ecom.UserService.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto registerUser(RegistrationRequestDto requestDto);

    String loginUser(LoginRequestDto requestDto);

    String forgotPassword(LoginRequestDto requestDto);

    List<UserResponseDto> getAllusers();

}
