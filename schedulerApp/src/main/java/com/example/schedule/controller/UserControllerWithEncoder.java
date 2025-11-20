package com.example.schedule.controller;

import com.example.schedule.dto.SignupRequestDto;
import com.example.schedule.dto.UserResponseDto;
import com.example.schedule.dto.LoginRequestDto;
import com.example.schedule.service.UserServiceWithEncoder;
import com.example.schedule.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@RestController
@RequestMapping("/api/users")
public class UserControllerWithEncoder {

    private final UserServiceWithEncoder userService;
    private final PasswordEncoder passwordEncoder;

    public UserControllerWithEncoder(UserServiceWithEncoder userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto> signup(@Validated @RequestBody SignupRequestDto dto) {
        return ResponseEntity.ok(userService.signup(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Validated @RequestBody LoginRequestDto dto, HttpServletRequest request) {
        User user = userService.findByEmail(dto.getEmail());
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        HttpSession session = request.getSession(true);
        session.setAttribute("userId", user.getId());
        return ResponseEntity.ok("로그인 성공");
    }
}
