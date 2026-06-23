package com.aging.community.service.controller;

import com.aging.community.service.dto.AppointmentRequest;
import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.Appointment;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.AppointmentRepository;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 预约挂号管理控制器
 * 负责处理预约挂号的创建、查询、确认、完成、取消等操作
 */
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * 用户创建预约
     * @param request 预约请求，包含患者ID、医生ID、预约日期、时段和就诊原因
     * @return 创建的预约记录
     */
    @PostMapping
    public Result<Appointment> create(@RequestBody AppointmentRequest request) {
        if (request.getPatientId() == null || request.getDoctorId() == null) {
            return Result.error("缺少必要参数");
        }
        if (request.getAppointmentDate() == null) {
            return Result.error("请选择预约日期");
        }
        if (request.getTimeSlot() == null || request.getTimeSlot().isEmpty()) {
            return Result.error("请选择就诊时段");
        }

        User patient = userRepository.findById(request.getPatientId()).orElse(null);
        if (patient == null) {
            return Result.error("用户不存在");
        }
        User doctor = userRepository.findById(request.getDoctorId()).orElse(null);
        if (doctor == null) {
            return Result.error("医生不存在");
        }

        List<Appointment> existing = appointmentRepository.findByPatientIdAndDoctorIdAndAppointmentDateAndTimeSlotAndStatusNot(
                request.getPatientId(), request.getDoctorId(), request.getAppointmentDate(), request.getTimeSlot(), "cancelled");
        if (!existing.isEmpty()) {
            return Result.error("您已预约该医生 " + request.getAppointmentDate() + " " + request.getTimeSlot() + " 时段，请勿重复预约");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setTimeSlot(request.getTimeSlot());
        appointment.setReason(request.getReason());
        appointment.setStatus("pending");

        Appointment saved = appointmentRepository.save(appointment);
        saved.getPatient().setPassword(null);
        saved.getDoctor().setPassword(null);
        return Result.success(saved);
    }

    /**
     * 获取医生的预约列表
     * @param doctorId 医生ID
     * @param status 预约状态筛选（可选）
     * @return 该医生的预约列表
     */
    @GetMapping("/doctor/{doctorId}")
    public Result<List<Appointment>> listByDoctor(
            @PathVariable Long doctorId,
            @RequestParam(required = false) String status) {
        List<Appointment> list;
        if (status != null && !status.isEmpty()) {
            list = appointmentRepository.findByDoctorIdAndStatusOrderByAppointmentDateDesc(doctorId, status);
        } else {
            list = appointmentRepository.findByDoctorIdOrderByAppointmentDateDesc(doctorId);
        }
        for (Appointment apt : list) {
            if (apt.getPatient() != null) {
                apt.getPatient().setPassword(null);
            }
            if (apt.getDoctor() != null) {
                apt.getDoctor().setPassword(null);
            }
        }
        return Result.success(list);
    }

    /**
     * 获取患者的预约列表
     * @param patientId 患者ID
     * @return 该患者的预约列表
     */
    @GetMapping("/patient/{patientId}")
    public Result<List<Appointment>> listByPatient(@PathVariable Long patientId) {
        List<Appointment> list = appointmentRepository.findByPatientIdOrderByAppointmentDateDesc(patientId);
        for (Appointment apt : list) {
            if (apt.getPatient() != null) {
                apt.getPatient().setPassword(null);
            }
            if (apt.getDoctor() != null) {
                apt.getDoctor().setPassword(null);
            }
        }
        return Result.success(list);
    }

    /**
     * 确认预约
     * @param id 预约ID
     * @return 确认后的预约记录
     */
    @PutMapping("/{id}/confirm")
    public Result<Appointment> confirm(@PathVariable Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElse(null);
        if (appointment == null) {
            return Result.error("预约不存在");
        }
        if (!"pending".equals(appointment.getStatus())) {
            return Result.error("只能确认待确认的预约");
        }
        appointment.setStatus("confirmed");
        Appointment saved = appointmentRepository.save(appointment);
        saved.getPatient().setPassword(null);
        saved.getDoctor().setPassword(null);
        return Result.success(saved);
    }

    /**
     * 完成预约
     * @param id 预约ID
     * @return 完成后的预约记录
     */
    @PutMapping("/{id}/complete")
    public Result<Appointment> complete(@PathVariable Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElse(null);
        if (appointment == null) {
            return Result.error("预约不存在");
        }
        if (!"confirmed".equals(appointment.getStatus())) {
            return Result.error("只能完成已确认的预约");
        }
        appointment.setStatus("completed");
        Appointment saved = appointmentRepository.save(appointment);
        saved.getPatient().setPassword(null);
        saved.getDoctor().setPassword(null);
        return Result.success(saved);
    }

    /**
     * 管理员查询所有预约
     * @param patientName 患者姓名模糊查询（可选）
     * @param doctorName 医生姓名模糊查询（可选）
     * @return 预约列表
     */
    @GetMapping("/all")
    public Result<List<Appointment>> listAll(
            @RequestParam(required = false) String patientName,
            @RequestParam(required = false) String doctorName) {
        List<Appointment> list = appointmentRepository.searchByNames(
                (patientName != null && !patientName.isEmpty()) ? patientName : null,
                (doctorName != null && !doctorName.isEmpty()) ? doctorName : null);
        for (Appointment apt : list) {
            if (apt.getPatient() != null) {
                apt.getPatient().setPassword(null);
            }
            if (apt.getDoctor() != null) {
                apt.getDoctor().setPassword(null);
            }
        }
        return Result.success(list);
    }

    /**
     * 管理员删除预约
     * @param id 预约ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElse(null);
        if (appointment == null) {
            return Result.error("预约不存在");
        }
        appointmentRepository.deleteById(id);
        return Result.success(null);
    }

    /**
     * 取消预约
     * @param id 预约ID
     * @return 取消后的预约记录
     */
    @PutMapping("/{id}/cancel")
    public Result<Appointment> cancel(@PathVariable Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElse(null);
        if (appointment == null) {
            return Result.error("预约不存在");
        }
        String status = appointment.getStatus();
        if (!"pending".equals(status) && !"confirmed".equals(status)) {
            return Result.error("只能取消待确认或已确认的预约");
        }
        appointment.setStatus("cancelled");
        Appointment saved = appointmentRepository.save(appointment);
        saved.getPatient().setPassword(null);
        saved.getDoctor().setPassword(null);
        return Result.success(saved);
    }
}
