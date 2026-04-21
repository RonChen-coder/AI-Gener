package com.example.signin.controller;

import com.example.signin.entity.SignRecord;
import com.example.signin.service.SignRecordService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/sign-records")
public class SignRecordController {

    private final SignRecordService signRecordService;

    public SignRecordController(SignRecordService signRecordService) {
        this.signRecordService = signRecordService;
    }

    @PostMapping("/sign-in")
    public ResponseEntity<?> signIn(@Valid @RequestBody Map<String, String> data) {
        try {
            String studentNo = data.get("studentNo");
            SignRecord record = signRecordService.signIn(studentNo);
            return ResponseEntity.ok(record);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRecord(
            @PathVariable Long id,
            @Valid @RequestBody Map<String, String> data,
            HttpServletRequest request) {
        try {
            String status = data.get("status");
            String remark = data.get("remark");
            // Extract operator info from JWT token, not from request body
            Long operatorId = (Long) request.getAttribute("userId");
            String operatorName = (String) request.getAttribute("username");
            if (operatorId == null) {
                return ResponseEntity.status(401).body(Map.of("message", "Unauthorized"));
            }
            SignRecord record = signRecordService.updateSignRecord(id, status, remark, operatorId, operatorName);
            return ResponseEntity.ok(record);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<SignRecord>> getRecordsByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(signRecordService.getRecordsByDate(date));
    }

    @GetMapping("/class/{className}")
    public ResponseEntity<List<SignRecord>> getRecordsByClass(
            @PathVariable String className,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(signRecordService.getRecordsByClass(className, date));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<SignRecord>> getRecordsByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(signRecordService.getRecordsByStudent(studentId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<SignRecord>> searchRecords(@RequestParam String keyword) {
        return ResponseEntity.ok(signRecordService.searchRecords(keyword));
    }

    @GetMapping
    public ResponseEntity<List<SignRecord>> getAllRecords() {
        return ResponseEntity.ok(signRecordService.list());
    }
}
