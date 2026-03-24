package com.ppe._2.Repository;

import com.ppe._2.Models.Notification;
import com.ppe._2.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    //List<Notification> findByUserAndLuFalse(User user);
    //List<Notification> findByDestinataireIdOrderByDateCreationDesc(Long userId);
}
