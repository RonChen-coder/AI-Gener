package com.example.signin.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.signin.entity.Teacher;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TeacherRepository extends BaseMapper<Teacher> {
}
