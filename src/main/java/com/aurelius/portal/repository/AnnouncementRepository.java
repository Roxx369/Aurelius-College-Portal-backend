package com.aurelius.portal.repository;

import com.aurelius.portal.model.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {

    List<Announcement> findByCategoryOrderByDateDesc(String category);

    List<Announcement> findAllByOrderByIdDesc();
}
