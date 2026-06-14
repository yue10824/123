package com.example.activity.repository;

import com.example.activity.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
    List<Activity> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(String title, String category);
}

