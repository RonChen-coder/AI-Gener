package com.example.signin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sign_record")
public class SignRecord {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long studentId;

    private String studentNo;

    private String studentName;

    private String className;

    private LocalDateTime signTime;

    private String status;

    private Long operatorId;

    private String operatorName;

    private String remark;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
