package com.example.activity.repository;

import com.example.activity.entity.Activity;
import com.example.activity.entity.Favorite;
import com.example.activity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    boolean existsByUserAndActivity(User user, Activity activity);
    Optional<Favorite> findByUserAndActivity(User user, Activity activity);
    List<Favorite> findByUserOrderByCreatedAtDesc(User user);
    long countByActivity(Activity activity);
}

