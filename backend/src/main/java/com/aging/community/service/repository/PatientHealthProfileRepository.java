package com.aging.community.service.repository;

import com.aging.community.service.entity.PatientHealthProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientHealthProfileRepository extends JpaRepository<PatientHealthProfile, Long> {

    PatientHealthProfile findByPatientId(Long patientId);
}
