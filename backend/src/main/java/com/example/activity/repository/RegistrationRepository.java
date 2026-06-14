package com.example.activity.repository;

import com.example.activity.entity.Activity;
import com.example.activity.entity.Registration;
import com.example.activity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    boolean existsByUserAndActivity(User user, Activity activity);
    long countByActivity(Activity activity);
    Optional<Registration> findByUserAndActivity(User user, Activity activity);
    List<Registration> findByUserOrderByCreatedAtDesc(User user);
    List<Registration> findByActivityOrderByCreatedAtDesc(Activity activity);
}

