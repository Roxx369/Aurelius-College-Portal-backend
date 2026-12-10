package com.aurelius.portal.repository;

import com.aurelius.portal.model.ScheduleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<ScheduleItem, Long> {

    List<ScheduleItem> findByDay(String day);

    List<ScheduleItem> findByDayAndCodeIn(String day, List<String> courseCodes);
}
