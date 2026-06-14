package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import com.example.activity.common.CurrentUser;
import com.example.activity.entity.Activity;
import com.example.activity.entity.Favorite;
import com.example.activity.entity.User;
import com.example.activity.repository.ActivityRepository;
import com.example.activity.repository.FavoriteRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping
public class FavoriteController {
    private final ActivityRepository activityRepository;
    private final FavoriteRepository favoriteRepository;
    private final CurrentUser currentUser;

    public FavoriteController(ActivityRepository activityRepository, FavoriteRepository favoriteRepository,
                              CurrentUser currentUser) {
        this.activityRepository = activityRepository;
        this.favoriteRepository = favoriteRepository;
        this.currentUser = currentUser;
    }

    @PostMapping("/activities/{id}/favorites")
    public ApiResponse<Void> favorite(@PathVariable Long id, Authentication authentication) {
        User user = currentUser.get(authentication);
        Activity activity = findActivity(id);
        if (!favoriteRepository.existsByUserAndActivity(user, activity)) {
            Favorite favorite = new Favorite();
            favorite.setUser(user);
            favorite.setActivity(activity);
            favoriteRepository.save(favorite);
        }
        return ApiResponse.ok(null);
    }

    @DeleteMapping("/activities/{id}/favorites")
    public ApiResponse<Void> cancel(@PathVariable Long id, Authentication authentication) {
        User user = currentUser.get(authentication);
        Activity activity = findActivity(id);
        favoriteRepository.findByUserAndActivity(user, activity).ifPresent(favoriteRepository::delete);
        return ApiResponse.ok(null);
    }

    @GetMapping("/users/me/favorites")
    public ApiResponse<List<Map<String, Object>>> myFavorites(Authentication authentication) {
        User user = currentUser.get(authentication);
        return ApiResponse.ok(favoriteRepository.findByUserOrderByCreatedAtDesc(user)
                .stream().map(this::toMap).collect(Collectors.toList()));
    }

    private Activity findActivity(Long id) {
        return activityRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("活动不存在"));
    }

    private Map<String, Object> toMap(Favorite favorite) {
        Activity activity = favorite.getActivity();
        return Map.of(
                "id", favorite.getId(),
                "createdAt", favorite.getCreatedAt(),
                "activityId", activity.getId(),
                "activityTitle", activity.getTitle(),
                "category", activity.getCategory(),
                "location", activity.getLocation()
        );
    }
}

