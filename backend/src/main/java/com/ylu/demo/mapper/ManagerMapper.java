package com.ylu.demo.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ylu.demo.entity.ManagerEntity;

/**
 * manager 表 Mapper：继承 MyBatis-Plus 的 BaseMapper，直接获得单表增删改查能力
 */
@Mapper
public interface ManagerMapper extends BaseMapper<ManagerEntity> {

}
