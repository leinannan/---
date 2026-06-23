package com.aging.community.service.repository;

import com.aging.community.service.entity.DoctorInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorInfoRepository extends JpaRepository<DoctorInfo, Long> {

    DoctorInfo findByUserId(Long userId);
}
