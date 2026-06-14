package com.example.activity.repository;

import com.example.activity.entity.Activity;
import com.example.activity.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByActivityOrderByCreatedAtDesc(Activity activity);
}

