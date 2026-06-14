package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import com.example.activity.common.CurrentUser;
import com.example.activity.entity.Activity;
import com.example.activity.entity.User;
import com.example.activity.repository.ActivityRepository;
import com.example.activity.repository.FavoriteRepository;
import com.example.activity.repository.RegistrationRepository;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/activities")
public class ActivityController {
    private final ActivityRepository activityRepository;
    private final RegistrationRepository registrationRepository;
    private final FavoriteRepository favoriteRepository;
    private final CurrentUser currentUser;

    public ActivityController(ActivityRepository activityRepository, RegistrationRepository registrationRepository,
                              FavoriteRepository favoriteRepository, CurrentUser currentUser) {
        this.activityRepository = activityRepository;
        this.registrationRepository = registrationRepository;
        this.favoriteRepository = favoriteRepository;
        this.currentUser = currentUser;
    }

    @GetMapping
    public ApiResponse<List<Map<String, Object>>> list(@RequestParam(required = false) String keyword) {
        List<Activity> activities = keyword == null || keyword.isBlank()
                ? activityRepository.findAll()
                : activityRepository.findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword);
        return ApiResponse.ok(activities.stream().map(this::toMap).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ApiResponse<Map<String, Object>> detail(@PathVariable Long id) {
        return ApiResponse.ok(toMap(findActivity(id)));
    }

    @PostMapping
    public ApiResponse<Map<String, Object>> create(@RequestBody ActivityRequest request, Authentication authentication) {
        User user = currentUser.get(authentication);
        Activity activity = new Activity();
        copy(activity, request);
        activity.setPublisher(user);
        return ApiResponse.ok(toMap(activityRepository.save(activity)));
    }

    @PutMapping("/{id}")
    public ApiResponse<Map<String, Object>> update(@PathVariable Long id, @RequestBody ActivityRequest request,
                                                   Authentication authentication) {
        Activity activity = findActivity(id);
        User user = currentUser.get(authentication);
        if (!activity.getPublisher().getId().equals(user.getId())) {
            return ApiResponse.fail("只能编辑自己发布的活动");
        }
        copy(activity, request);
        activity.setUpdatedAt(LocalDateTime.now());
        return ApiResponse.ok(toMap(activityRepository.save(activity)));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id, Authentication authentication) {
        Activity activity = findActivity(id);
        User user = currentUser.get(authentication);
        if (!activity.getPublisher().getId().equals(user.getId())) {
            return ApiResponse.fail("只能删除自己发布的活动");
        }
        activityRepository.delete(activity);
        return ApiResponse.ok(null);
    }

    private void copy(Activity activity, ActivityRequest request) {
        activity.setTitle(request.getTitle());
        activity.setCategory(request.getCategory());
        activity.setLocation(request.getLocation());
        activity.setStartTime(request.getStartTime());
        activity.setEndTime(request.getEndTime());
        activity.setCapacity(request.getCapacity());
        activity.setDescription(request.getDescription());
    }

    private Activity findActivity(Long id) {
        return activityRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("活动不存在"));
    }

    private Map<String, Object> toMap(Activity activity) {
        long registrations = registrationRepository.countByActivity(activity);
        long favorites = favoriteRepository.countByActivity(activity);
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("id", activity.getId());
        data.put("title", activity.getTitle());
        data.put("category", activity.getCategory());
        data.put("location", activity.getLocation());
        data.put("startTime", activity.getStartTime());
        data.put("endTime", activity.getEndTime());
        data.put("capacity", activity.getCapacity());
        data.put("description", activity.getDescription());
        data.put("publisher", activity.getPublisher().getNickname());
        data.put("status", activity.getStatus());
        data.put("registrationCount", registrations);
        data.put("favoriteCount", favorites);
        data.put("createdAt", activity.getCreatedAt());
        return data;
    }

    @Data
    static class ActivityRequest {
        private String title;
        private String category;
        private String location;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private Integer capacity;
        private String description;
    }
}
