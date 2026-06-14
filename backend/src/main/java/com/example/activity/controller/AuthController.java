package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import com.example.activity.config.JwtUtil;
import com.example.activity.entity.User;
import com.example.activity.repository.UserRepository;
import lombok.Data;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ApiResponse<Map<String, Object>> register(@RequestBody RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            return ApiResponse.fail("用户名已存在");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            return ApiResponse.fail("邮箱已存在");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setNickname(request.getNickname() == null ? request.getUsername() : request.getNickname());
        userRepository.save(user);
        return ApiResponse.ok(authPayload(user));
    }

    @PostMapping("/login")
    public ApiResponse<Map<String, Object>> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        return ApiResponse.ok(authPayload(user));
    }

    private Map<String, Object> authPayload(User user) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("token", jwtUtil.generate(user.getUsername()));
        payload.put("user", publicUser(user));
        return payload;
    }

    private Map<String, Object> publicUser(User user) {
        Map<String, Object> data = new HashMap<>();
        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("email", user.getEmail());
        data.put("nickname", user.getNickname());
        data.put("phone", user.getPhone());
        data.put("bio", user.getBio());
        data.put("role", user.getRole());
        return data;
    }

    @Data
    static class RegisterRequest {
        private String username;
        private String password;
        private String email;
        private String nickname;
    }

    @Data
    static class LoginRequest {
        private String username;
        private String password;
    }
}

