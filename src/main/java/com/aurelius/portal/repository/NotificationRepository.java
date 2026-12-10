package com.aurelius.portal.repository;

import com.aurelius.portal.model.NotificationItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<NotificationItem, Long> {

    List<NotificationItem> findAllByOrderByIdDesc();

    long countByUnreadTrue();

    @Modifying
    @Query("UPDATE NotificationItem n SET n.unread = false")
    void markAllAsRead();
}
