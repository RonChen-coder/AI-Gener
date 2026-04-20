package com.example.signin.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.signin.entity.Student;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentRepository extends BaseMapper<Student> {
}
