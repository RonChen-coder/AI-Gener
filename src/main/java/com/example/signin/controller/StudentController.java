package com.example.signin.controller;

import com.example.signin.entity.Student;
import com.example.signin.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * 添加学生
     * @param student 学生信息（需通过@Valid验证）
     * @return 返回添加成功的学生信息
     */
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        return ResponseEntity.ok(studentService.addStudent(student));
    }

    /**
     * 更新学生信息
     * @param id 学生ID（路径参数）
     * @param student 更新后的学生信息（需通过@Valid验证）
     * @return 返回更新后的学生信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @Valid @RequestBody Student student) {
        student.setId(id);
        return ResponseEntity.ok(studentService.updateStudent(student));
    }

    /**
     * 删除学生
     * @param id 学生ID（路径参数）
     * @return 返回空响应，表示删除成功
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    /**
     * 根据ID获取学生信息
     * @param id 学生ID（路径参数）
     * @return 返回学生信息，若不存在则返回404
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student student = studentService.getById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    /**
     * 搜索学生（根据姓名或学号关键字模糊查询）
     * @param keyword 搜索关键字（请求参数）
     * @return 返回匹配的学生列表
     */
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(@RequestParam String keyword) {
        return ResponseEntity.ok(studentService.searchStudents(keyword));
    }

    /**
     * 根据班级名称获取学生列表
     * @param className 班级名称（路径参数）
     * @return 返回该班级的所有学生列表
     */
    @GetMapping("/class/{className}")
    public ResponseEntity<List<Student>> getByClass(@PathVariable String className) {
        return ResponseEntity.ok(studentService.getByClassName(className));
    }

    /**
     * 获取所有学生列表
     * @return 返回所有学生的列表
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.list());
    }
}
