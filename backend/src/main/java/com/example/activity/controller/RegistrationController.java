package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import com.example.activity.common.CurrentUser;
import com.example.activity.entity.Activity;
import com.example.activity.entity.Registration;
import com.example.activity.entity.User;
import com.example.activity.repository.ActivityRepository;
import com.example.activity.repository.RegistrationRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping
public class RegistrationController {
    private final ActivityRepository activityRepository;
    private final RegistrationRepository registrationRepository;
    private final CurrentUser currentUser;

    public RegistrationController(ActivityRepository activityRepository, RegistrationRepository registrationRepository,
                                  CurrentUser currentUser) {
        this.activityRepository = activityRepository;
        this.registrationRepository = registrationRepository;
        this.currentUser = currentUser;
    }

    @PostMapping("/activities/{id}/registrations")
    public ApiResponse<Map<String, Object>> register(@PathVariable Long id, Authentication authentication) {
        User user = currentUser.get(authentication);
        Activity activity = findActivity(id);
        if (registrationRepository.existsByUserAndActivity(user, activity)) {
            return ApiResponse.fail("你已经报名过该活动");
        }
        if (registrationRepository.countByActivity(activity) >= activity.getCapacity()) {
            return ApiResponse.fail("活动名额已满");
        }
        Registration registration = new Registration();
        registration.setUser(user);
        registration.setActivity(activity);
        return ApiResponse.ok(toMap(registrationRepository.save(registration)));
    }

    @DeleteMapping("/activities/{id}/registrations")
    public ApiResponse<Void> cancel(@PathVariable Long id, Authentication authentication) {
        User user = currentUser.get(authentication);
        Activity activity = findActivity(id);
        registrationRepository.findByUserAndActivity(user, activity)
                .ifPresent(registrationRepository::delete);
        return ApiResponse.ok(null);
    }

    @GetMapping("/users/me/registrations")
    public ApiResponse<List<Map<String, Object>>> myRegistrations(Authentication authentication) {
        User user = currentUser.get(authentication);
        return ApiResponse.ok(registrationRepository.findByUserOrderByCreatedAtDesc(user)
                .stream().map(this::toMap).collect(Collectors.toList()));
    }

    @GetMapping("/activities/{id}/registrations")
    public ApiResponse<List<Map<String, Object>>> activityRegistrations(@PathVariable Long id) {
        Activity activity = findActivity(id);
        return ApiResponse.ok(registrationRepository.findByActivityOrderByCreatedAtDesc(activity)
                .stream().map(this::toMap).collect(Collectors.toList()));
    }

    private Activity findActivity(Long id) {
        return activityRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("活动不存在"));
    }

    private Map<String, Object> toMap(Registration registration) {
        Activity activity = registration.getActivity();
        User user = registration.getUser();
        return Map.of(
                "id", registration.getId(),
                "status", registration.getStatus(),
                "createdAt", registration.getCreatedAt(),
                "activityId", activity.getId(),
                "activityTitle", activity.getTitle(),
                "username", user.getUsername(),
                "nickname", user.getNickname()
        );
    }
}

