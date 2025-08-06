package com.tp.ecom.UserService.services.serviceImpl;

import com.tp.ecom.UserService.dto.request.LoginRequestDto;
import com.tp.ecom.UserService.dto.request.RegistrationRequestDto;
import com.tp.ecom.UserService.dto.response.UserResponseDto;
import com.tp.ecom.UserService.entity.User;
import com.tp.ecom.UserService.repository.UserRepository;
import com.tp.ecom.UserService.services.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Autowired
    private final UserRepository userRepository;

    @Override
    public UserResponseDto registerUser(RegistrationRequestDto requestDto) {

        String user1 = requestDto.getEmail();
        User user = new User();
        BeanUtils.copyProperties(requestDto, user);
        user.setFullName(requestDto.getFullName());
        user.setPassword(requestDto.getPassword());
        user.setActive(true);
//        user.setRole(String.valueOf(Role.BUYER));
        user.setCreatedAt(Timestamp.from(Instant.now()));

        userRepository.save(user);

        UserResponseDto userResponseDto = new UserResponseDto();
        BeanUtils.copyProperties(user, userResponseDto);

        return userResponseDto;
    }

    @Override
    public String loginUser(LoginRequestDto requestDto) {
        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email."));
        return "User Logged In";
    }

    @Override
    public String forgotPassword(LoginRequestDto requestDto) {
        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid Email"));

        user.setPassword(requestDto.getPassword());
        userRepository.save(user);
        return "Again don't forget the password! ";
    }

    @Override
    public List<UserResponseDto> getAllusers() {

        List<User> all = userRepository.findAll();

        return all.stream()
                .map(user -> {
                            UserResponseDto dto = new UserResponseDto();
                            BeanUtils.copyProperties(user, dto);
                            return dto;
                        })
                .toList();
    }


}
