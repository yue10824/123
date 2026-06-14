package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import com.example.activity.common.CurrentUser;
import com.example.activity.entity.User;
import com.example.activity.repository.UserRepository;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
    private final CurrentUser currentUser;
    private final UserRepository userRepository;

    public UserController(CurrentUser currentUser, UserRepository userRepository) {
        this.currentUser = currentUser;
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public ApiResponse<Map<String, Object>> me(Authentication authentication) {
        return ApiResponse.ok(toPublic(currentUser.get(authentication)));
    }

    @PutMapping("/me")
    public ApiResponse<Map<String, Object>> update(@RequestBody UpdateProfileRequest request, Authentication authentication) {
        User user = currentUser.get(authentication);
        user.setNickname(request.getNickname());
        user.setPhone(request.getPhone());
        user.setBio(request.getBio());
        return ApiResponse.ok(toPublic(userRepository.save(user)));
    }

    private Map<String, Object> toPublic(User user) {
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
    static class UpdateProfileRequest {
        private String nickname;
        private String phone;
        private String bio;
    }
}

