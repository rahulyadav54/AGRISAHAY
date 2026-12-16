package com.agrisahay.repository;

import com.agrisahay.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findTop15ByUserIdOrderByCreatedAtDesc(Long userId);
}
