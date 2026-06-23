package com.aging.community.service.repository;

import com.aging.community.service.entity.Activity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    Page<Activity> findByStatus(String status, Pageable pageable);

    Page<Activity> findByType(String type, Pageable pageable);

    Page<Activity> findByTypeAndStatus(String type, String status, Pageable pageable);

    Page<Activity> findByTitleContaining(String title, Pageable pageable);

    Page<Activity> findByTitleContainingAndStatus(String title, String status, Pageable pageable);

    Page<Activity> findByTitleContainingAndType(String title, String type, Pageable pageable);

    Page<Activity> findByTitleContainingAndTypeAndStatus(String title, String type, String status, Pageable pageable);
}
