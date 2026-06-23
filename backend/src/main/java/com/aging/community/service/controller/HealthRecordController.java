package com.aging.community.service.controller;

import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.Appointment;
import com.aging.community.service.entity.HealthRecord;
import com.aging.community.service.entity.PatientHealthProfile;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.AppointmentRepository;
import com.aging.community.service.repository.HealthRecordRepository;
import com.aging.community.service.repository.PatientHealthProfileRepository;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 健康档案管理控制器
 * 负责处理健康记录和患者健康档案的增删改查请求
 */
@RestController
@RequestMapping("/api/health-records")
public class HealthRecordController {

    @Autowired
    private PatientHealthProfileRepository profileRepository;

    @Autowired
    private HealthRecordRepository healthRecordRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    /**
     * 获取所有健康记录列表
     * @return 健康记录列表（含患者和医生姓名）
     */
    @GetMapping
    public Result<List<Map<String, Object>>> listAllRecords() {
        List<HealthRecord> records = healthRecordRepository.findAll();
        List<Map<String, Object>> list = new ArrayList<>();
        for (HealthRecord r : records) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", r.getId());
            item.put("patientId", r.getPatient() != null ? r.getPatient().getId() : null);
            item.put("patientName", r.getPatient() != null ? r.getPatient().getRealName() : null);
            item.put("doctorName", r.getDoctor() != null ? r.getDoctor().getRealName() : null);
            item.put("bloodPressure", r.getBloodPressure());
            item.put("bloodSugar", r.getBloodSugar());
            item.put("diagnosis", r.getDiagnosis());
            item.put("medication", r.getMedication());
            item.put("medicalAdvice", r.getMedicalAdvice());
            item.put("createTime", r.getCreateTime());
            list.add(item);
        }
        return Result.success(list);
    }

    /**
     * 获取所有患者列表
     * @return 患者列表（密码已清空）
     */
    @GetMapping("/patients")
    public Result<List<User>> listPatients() {
        List<User> patients = userRepository.findByRole("用户");
        patients.forEach(u -> u.setPassword(null));
        return Result.success(patients);
    }

    /**
     * 获取患者健康档案
     * @param patientId 患者ID
     * @return 患者健康档案
     */
    @GetMapping("/profile/{patientId}")
    public Result<PatientHealthProfile> getProfile(@PathVariable Long patientId) {
        PatientHealthProfile profile = profileRepository.findByPatientId(patientId);
        if (profile != null) {
            profile.setPatient(null);
        }
        return Result.success(profile);
    }

    /**
     * 保存患者健康档案
     * @param patientId 患者ID
     * @param profile 健康档案信息
     * @return 保存后的健康档案
     */
    @PutMapping("/profile/{patientId}")
    public Result<PatientHealthProfile> saveProfile(@PathVariable Long patientId, @RequestBody PatientHealthProfile profile) {
        User patient = userRepository.findById(patientId).orElse(null);
        if (patient == null) {
            return Result.error("患者不存在");
        }
        PatientHealthProfile existing = profileRepository.findByPatientId(patientId);
        if (existing == null) {
            profile.setId(null);
            profile.setPatient(patient);
            PatientHealthProfile saved = profileRepository.save(profile);
            saved.setPatient(null);
            return Result.success(saved);
        }
        existing.setPastHistory(profile.getPastHistory());
        existing.setAllergyHistory(profile.getAllergyHistory());
        existing.setFamilyHistory(profile.getFamilyHistory());
        existing.setBloodType(profile.getBloodType());
        PatientHealthProfile saved = profileRepository.save(existing);
        saved.setPatient(null);
        return Result.success(saved);
    }

    /**
     * 根据预约获取健康记录
     * @param appointmentId 预约ID
     * @return 健康记录（关联信息已清空）
     */
    @GetMapping("/appointment/{appointmentId}")
    public Result<HealthRecord> getByAppointment(@PathVariable Long appointmentId) {
        HealthRecord record = healthRecordRepository.findByAppointmentId(appointmentId);
        if (record != null) {
            record.setPatient(null);
            record.setDoctor(null);
            record.setAppointment(null);
        }
        return Result.success(record);
    }

    /**
     * 创建健康记录
     * @param body 健康记录数据，包含patientId、doctorId、appointmentId及各项检查数据
     * @return 创建的健康记录
     */
    @PostMapping
    @SuppressWarnings("unchecked")
    public Result<HealthRecord> createRecord(@RequestBody Map<String, Object> body) {
        Long patientId = body.get("patientId") != null ? Long.valueOf(body.get("patientId").toString()) : null;
        Long doctorId = body.get("doctorId") != null ? Long.valueOf(body.get("doctorId").toString()) : null;
        Long appointmentId = body.get("appointmentId") != null ? Long.valueOf(body.get("appointmentId").toString()) : null;

        User patient = userRepository.findById(patientId).orElse(null);
        User doctor = userRepository.findById(doctorId).orElse(null);
        Appointment appointment = appointmentRepository.findById(appointmentId).orElse(null);

        if (patient == null || doctor == null || appointment == null) {
            return Result.error("参数错误");
        }

        HealthRecord record = new HealthRecord();
        record.setPatient(patient);
        record.setDoctor(doctor);
        record.setAppointment(appointment);
        record.setBloodPressure(body.get("bloodPressure") != null ? body.get("bloodPressure").toString() : null);
        record.setBloodSugar(body.get("bloodSugar") != null ? body.get("bloodSugar").toString() : null);
        record.setDiagnosis(body.get("diagnosis") != null ? body.get("diagnosis").toString() : null);
        record.setMedication(body.get("medication") != null ? body.get("medication").toString() : null);
        record.setMedicalAdvice(body.get("medicalAdvice") != null ? body.get("medicalAdvice").toString() : null);
        HealthRecord saved = healthRecordRepository.save(record);
        saved.setPatient(null);
        saved.setDoctor(null);
        saved.setAppointment(null);
        return Result.success(saved);
    }

    /**
     * 更新健康记录
     * @param id 健康记录ID
     * @param record 更新的健康记录数据
     * @return 更新后的健康记录
     */
    @PutMapping("/{id}")
    public Result<HealthRecord> updateRecord(@PathVariable Long id, @RequestBody HealthRecord record) {
        HealthRecord existing = healthRecordRepository.findById(id).orElse(null);
        if (existing == null) {
            return Result.error("记录不存在");
        }
        existing.setBloodPressure(record.getBloodPressure());
        existing.setBloodSugar(record.getBloodSugar());
        existing.setDiagnosis(record.getDiagnosis());
        existing.setMedication(record.getMedication());
        existing.setMedicalAdvice(record.getMedicalAdvice());
        HealthRecord saved = healthRecordRepository.save(existing);
        saved.setPatient(null);
        saved.setDoctor(null);
        saved.setAppointment(null);
        return Result.success(saved);
    }

    /**
     * 获取所有健康档案列表
     * @return 健康档案列表（含患者姓名和电话）
     */
    @GetMapping("/profiles")
    public Result<List<Map<String, Object>>> listAllProfiles() {
        List<PatientHealthProfile> profiles = profileRepository.findAll();
        List<Map<String, Object>> list = new ArrayList<>();
        for (PatientHealthProfile p : profiles) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", p.getId());
            User patient = p.getPatient();
            item.put("patientId", patient != null ? patient.getId() : null);
            item.put("patientName", patient != null ? patient.getRealName() : null);
            item.put("phone", patient != null ? patient.getPhone() : null);
            item.put("pastHistory", p.getPastHistory());
            item.put("allergyHistory", p.getAllergyHistory());
            item.put("familyHistory", p.getFamilyHistory());
            item.put("bloodType", p.getBloodType());
            list.add(item);
        }
        return Result.success(list);
    }

    /**
     * 删除健康档案
     * @param id 健康档案ID
     * @return 操作结果
     */
    @DeleteMapping("/profiles/{id}")
    public Result<Void> deleteProfile(@PathVariable Long id) {
        profileRepository.deleteById(id);
        return Result.success(null);
    }

    /**
     * 删除健康记录
     * @param id 健康记录ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteRecord(@PathVariable Long id) {
        healthRecordRepository.deleteById(id);
        return Result.success(null);
    }

    /**
     * 获取患者的健康记录列表
     * @param patientId 患者ID
     * @return 健康记录列表（含医生姓名）
     */
    @GetMapping("/patient/{patientId}")
    public Result<List<Map<String, Object>>> getByPatient(@PathVariable Long patientId) {
        List<HealthRecord> records = healthRecordRepository.findByPatientIdOrderByCreateTimeDesc(patientId);
        List<Map<String, Object>> list = new ArrayList<>();
        for (HealthRecord r : records) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", r.getId());
            item.put("doctorName", r.getDoctor() != null ? r.getDoctor().getRealName() : null);
            item.put("bloodPressure", r.getBloodPressure());
            item.put("bloodSugar", r.getBloodSugar());
            item.put("diagnosis", r.getDiagnosis());
            item.put("medication", r.getMedication());
            item.put("medicalAdvice", r.getMedicalAdvice());
            item.put("createTime", r.getCreateTime());
            list.add(item);
        }
        return Result.success(list);
    }
}
