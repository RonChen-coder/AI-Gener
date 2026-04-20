package com.example.signin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("student")
public class Student {
    @TableId(type = IdType.AUTO)
    private Long id;

    @NotBlank(message = "Student number is required")
    private String studentNo;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Class name is required")
    private String className;

    private String phone;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
