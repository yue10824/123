package com.example.activity.controller;

import com.example.activity.common.ApiResponse;
import com.example.activity.common.CurrentUser;
import com.example.activity.entity.Activity;
import com.example.activity.entity.Comment;
import com.example.activity.entity.User;
import com.example.activity.repository.ActivityRepository;
import com.example.activity.repository.CommentRepository;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping
public class CommentController {
    private final ActivityRepository activityRepository;
    private final CommentRepository commentRepository;
    private final CurrentUser currentUser;

    public CommentController(ActivityRepository activityRepository, CommentRepository commentRepository,
                             CurrentUser currentUser) {
        this.activityRepository = activityRepository;
        this.commentRepository = commentRepository;
        this.currentUser = currentUser;
    }

    @GetMapping("/comments/activity/{activityId}")
    public ApiResponse<List<Map<String, Object>>> list(@PathVariable Long activityId) {
        Activity activity = findActivity(activityId);
        return ApiResponse.ok(commentRepository.findByActivityOrderByCreatedAtDesc(activity)
                .stream().map(this::toMap).collect(Collectors.toList()));
    }

    @PostMapping("/activities/{activityId}/comments")
    public ApiResponse<Map<String, Object>> create(@PathVariable Long activityId, @RequestBody CommentRequest request,
                                                   Authentication authentication) {
        User user = currentUser.get(authentication);
        Activity activity = findActivity(activityId);
        Comment comment = new Comment();
        comment.setUser(user);
        comment.setActivity(activity);
        comment.setContent(request.getContent());
        return ApiResponse.ok(toMap(commentRepository.save(comment)));
    }

    private Activity findActivity(Long id) {
        return activityRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("活动不存在"));
    }

    private Map<String, Object> toMap(Comment comment) {
        return Map.of(
                "id", comment.getId(),
                "content", comment.getContent(),
                "createdAt", comment.getCreatedAt(),
                "username", comment.getUser().getUsername(),
                "nickname", comment.getUser().getNickname()
        );
    }

    @Data
    static class CommentRequest {
        private String content;
    }
}

