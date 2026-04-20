package com.example.signin.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.signin.entity.SignRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SignRecordRepository extends BaseMapper<SignRecord> {
}
