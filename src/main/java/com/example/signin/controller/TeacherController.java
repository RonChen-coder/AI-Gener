package com.example.signin.controller;

import com.example.signin.dto.LoginRequest;
import com.example.signin.dto.LoginResponse;
import com.example.signin.dto.TeacherDTO;
import com.example.signin.entity.Teacher;
import com.example.signin.service.JwtService;
import com.example.signin.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;
    private final JwtService jwtService;

    public TeacherController(TeacherService teacherService, JwtService jwtService) {
        this.teacherService = teacherService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        Teacher teacher = teacherService.login(loginRequest.getUsername(), loginRequest.getPassword());
        if (teacher == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Invalid username or password");
            return ResponseEntity.badRequest().body(error);
        }

        String token = jwtService.generateToken(teacher.getUsername(), teacher.getId(), "TEACHER");
        LoginResponse response = new LoginResponse(token, teacher.getUsername(), teacher.getName(), teacher.getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<TeacherDTO> addTeacher(@Valid @RequestBody Teacher teacher) {
        Teacher saved = teacherService.addTeacher(teacher);
        return ResponseEntity.ok(toDTO(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherDTO> updateTeacher(@PathVariable Long id, @Valid @RequestBody Teacher teacher) {
        teacher.setId(id);
        Teacher updated = teacherService.updateTeacher(teacher);
        return ResponseEntity.ok(toDTO(updated));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherDTO> getTeacher(@PathVariable Long id) {
        Teacher teacher = teacherService.getById(id);
        if (teacher == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toDTO(teacher));
    }

    @GetMapping
    public ResponseEntity<List<TeacherDTO>> getAllTeachers() {
        List<TeacherDTO> teachers = teacherService.list().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(teachers);
    }

    private TeacherDTO toDTO(Teacher teacher) {
        return new TeacherDTO(teacher.getId(), teacher.getUsername(), teacher.getName(), teacher.getPhone());
    }
}
