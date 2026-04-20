package com.example.signin.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.signin.entity.Student;
import com.example.signin.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentService extends ServiceImpl<StudentRepository, Student> {

    public Student addStudent(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        this.save(student);
        return student;
    }

    public Student updateStudent(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        this.updateById(student);
        return student;
    }

    public void deleteStudent(Long id) {
        this.removeById(id);
    }

    public Student getByStudentNo(String studentNo) {
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getStudentNo, studentNo);
        return this.getOne(wrapper);
    }

    public List<Student> getByClassName(String className) {
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getClassName, className);
        return this.list(wrapper);
    }

    public List<Student> searchStudents(String keyword) {
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Student::getName, keyword)
               .or()
               .like(Student::getStudentNo, keyword)
               .or()
               .like(Student::getClassName, keyword);
        return this.list(wrapper);
    }
}
