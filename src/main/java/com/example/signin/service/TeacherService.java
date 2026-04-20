package com.example.signin.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.signin.entity.Teacher;
import com.example.signin.repository.TeacherRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class TeacherService extends ServiceImpl<TeacherRepository, Teacher> {

    private final PasswordEncoder passwordEncoder;

    public TeacherService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public Teacher addTeacher(Teacher teacher) {
        teacher.setCreateTime(LocalDateTime.now());
        teacher.setUpdateTime(LocalDateTime.now());
        teacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
        this.save(teacher);
        return teacher;
    }

    public Teacher updateTeacher(Teacher teacher) {
        teacher.setUpdateTime(LocalDateTime.now());
        this.updateById(teacher);
        return teacher;
    }

    public Teacher login(String username, String password) {
        LambdaQueryWrapper<Teacher> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Teacher::getUsername, username);
        Teacher teacher = this.getOne(wrapper);

        if (teacher != null && passwordEncoder.matches(password, teacher.getPassword())) {
            return teacher;
        }
        return null;
    }

    public Teacher getByUsername(String username) {
        LambdaQueryWrapper<Teacher> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Teacher::getUsername, username);
        return this.getOne(wrapper);
    }
}
