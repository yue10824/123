package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import com.example.activity.entity.Activity;
import com.example.activity.repository.ActivityRepository;
import com.example.activity.repository.FavoriteRepository;
import com.example.activity.repository.RegistrationRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/stats")
public class StatsController {
    private final ActivityRepository activityRepository;
    private final RegistrationRepository registrationRepository;
    private final FavoriteRepository favoriteRepository;

    public StatsController(ActivityRepository activityRepository, RegistrationRepository registrationRepository,
                           FavoriteRepository favoriteRepository) {
        this.activityRepository = activityRepository;
        this.registrationRepository = registrationRepository;
        this.favoriteRepository = favoriteRepository;
    }

    @GetMapping("/overview")
    public ApiResponse<Map<String, Object>> overview() {
        List<Activity> activities = activityRepository.findAll();
        Map<String, Long> categoryCounts = activities.stream()
                .collect(Collectors.groupingBy(Activity::getCategory, LinkedHashMap::new, Collectors.counting()));
        List<Map<String, Object>> popular = activities.stream()
                .sorted(Comparator.comparingLong((Activity a) -> registrationRepository.countByActivity(a)).reversed())
                .limit(5)
                .map(a -> {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("title", a.getTitle());
                    item.put("registrations", registrationRepository.countByActivity(a));
                    item.put("favorites", favoriteRepository.countByActivity(a));
                    return item;
                })
                .collect(Collectors.toList());
        long registrations = activities.stream().mapToLong(registrationRepository::countByActivity).sum();
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("activityCount", activities.size());
        data.put("registrationCount", registrations);
        data.put("categoryCounts", categoryCounts);
        data.put("popularActivities", popular);
        return ApiResponse.ok(data);
    }
}
