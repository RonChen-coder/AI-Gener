package com.example.signin.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.signin.entity.SignRecord;
import com.example.signin.entity.Student;
import com.example.signin.repository.SignRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SignRecordService extends ServiceImpl<SignRecordRepository, SignRecord> {

    private final StudentService studentService;

    public SignRecordService(StudentService studentService) {
        this.studentService = studentService;
    }

    @Transactional
    public SignRecord signIn(String studentNo) {
        Student student = studentService.getByStudentNo(studentNo);
        if (student == null) {
            throw new RuntimeException("Student not found");
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);

        LambdaQueryWrapper<SignRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignRecord::getStudentId, student.getId())
               .ge(SignRecord::getSignTime, startOfDay)
               .lt(SignRecord::getSignTime, endOfDay);

        if (this.count(wrapper) > 0) {
            throw new RuntimeException("Already signed in today");
        }

        SignRecord record = new SignRecord();
        record.setStudentId(student.getId());
        record.setStudentNo(student.getStudentNo());
        record.setStudentName(student.getName());
        record.setClassName(student.getClassName());
        record.setSignTime(now);
        record.setStatus("SIGNED_IN");
        record.setCreateTime(now);
        record.setUpdateTime(now);
        this.save(record);
        return record;
    }

    public SignRecord updateSignRecord(Long id, String status, String remark, Long operatorId, String operatorName) {
        SignRecord record = this.getById(id);
        if (record == null) {
            throw new RuntimeException("Sign record not found");
        }
        record.setStatus(status);
        record.setRemark(remark);
        record.setOperatorId(operatorId);
        record.setOperatorName(operatorName);
        record.setUpdateTime(LocalDateTime.now());
        this.updateById(record);
        return record;
    }

    public List<SignRecord> getRecordsByDate(LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        LambdaQueryWrapper<SignRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.ge(SignRecord::getSignTime, startOfDay)
              .lt(SignRecord::getSignTime, endOfDay)
              .orderByDesc(SignRecord::getSignTime);
        return this.list(wrapper);
    }

    public List<SignRecord> getRecordsByClass(String className, LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        LambdaQueryWrapper<SignRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignRecord::getClassName, className)
              .ge(SignRecord::getSignTime, startOfDay)
              .lt(SignRecord::getSignTime, endOfDay)
              .orderByDesc(SignRecord::getSignTime);
        return this.list(wrapper);
    }

    public List<SignRecord> getRecordsByStudent(Long studentId) {
        LambdaQueryWrapper<SignRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignRecord::getStudentId, studentId)
              .orderByDesc(SignRecord::getSignTime);
        return this.list(wrapper);
    }

    public List<SignRecord> searchRecords(String keyword) {
        LambdaQueryWrapper<SignRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(SignRecord::getStudentName, keyword)
               .or()
               .like(SignRecord::getStudentNo, keyword)
               .or()
               .like(SignRecord::getClassName, keyword)
               .orderByDesc(SignRecord::getSignTime);
        return this.list(wrapper);
    }
}
