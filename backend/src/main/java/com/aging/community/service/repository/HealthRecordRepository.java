package com.aging.community.service.repository;

import com.aging.community.service.entity.HealthRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HealthRecordRepository extends JpaRepository<HealthRecord, Long> {

    HealthRecord findByAppointmentId(Long appointmentId);

    List<HealthRecord> findByPatientIdOrderByCreateTimeDesc(Long patientId);
}
