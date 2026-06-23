package com.aging.community.service.repository;

import com.aging.community.service.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctorIdOrderByAppointmentDateDesc(Long doctorId);

    List<Appointment> findByDoctorIdAndStatusOrderByAppointmentDateDesc(Long doctorId, String status);

    List<Appointment> findByPatientIdOrderByAppointmentDateDesc(Long patientId);

    List<Appointment> findByPatientIdAndDoctorIdAndAppointmentDateAndTimeSlotAndStatusNot(Long patientId, Long doctorId, LocalDate appointmentDate, String timeSlot, String status);

    List<Appointment> findAllByOrderByAppointmentDateDesc();

    List<Appointment> findByStatusOrderByAppointmentDateDesc(String status);

    @Query("SELECT a FROM Appointment a WHERE "
            + "(:patientName IS NULL OR a.patient.realName LIKE CONCAT('%', :patientName, '%')) AND "
            + "(:doctorName IS NULL OR a.doctor.realName LIKE CONCAT('%', :doctorName, '%')) "
            + "ORDER BY a.appointmentDate DESC")
    List<Appointment> searchByNames(@Param("patientName") String patientName, @Param("doctorName") String doctorName);

    @Query("SELECT FUNCTION('DATE', a.appointmentDate) as date, COUNT(a) as cnt FROM Appointment a WHERE a.appointmentDate >= :startDate GROUP BY FUNCTION('DATE', a.appointmentDate) ORDER BY date")
    List<Object[]> countByDateGrouped(@Param("startDate") LocalDate startDate);
}
