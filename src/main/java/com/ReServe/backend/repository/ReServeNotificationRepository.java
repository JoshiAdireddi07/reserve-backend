package com.ReServe.backend.repository;

import com.ReServe.backend.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReServeNotificationRepository extends JpaRepository<Notification, Long> {
}
