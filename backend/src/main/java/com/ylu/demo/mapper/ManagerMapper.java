package com.ylu.demo.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ylu.demo.entity.ManagerEntity;

@Mapper
public interface ManagerMapper extends BaseMapper<ManagerEntity> {

}
