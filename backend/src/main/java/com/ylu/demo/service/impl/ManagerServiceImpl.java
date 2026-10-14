package com.ylu.demo.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ylu.demo.entity.ManagerEntity;
import com.ylu.demo.mapper.ManagerMapper;
import com.ylu.demo.service.ManagerService;

@Service
public class ManagerServiceImpl implements ManagerService {

	@Autowired
	private ManagerMapper managerMapper;

	@Override
	public Map<String, Object> managerLogin(Map<String, Object> map) {
		// 防御性判空：表单缺字段时直接视为验证失败，避免空指针
		if (map == null || map.get("name") == null || map.get("password") == null) {
			return null;
		}

		String name = map.get("name").toString();
		String password = map.get("password").toString();

		// 用 MyBatis-Plus 的 QueryWrapper 按用户名查询 manager 表
		QueryWrapper<ManagerEntity> qw = new QueryWrapper<>();
		qw.eq("name", name);
		List<ManagerEntity> list = managerMapper.selectList(qw);

		for (ManagerEntity manager : list) {
			if (password.equals(manager.getPassword())) {
				Map<String, Object> restMap = new HashMap<>();
				restMap.put("name", manager.getName());
				restMap.put("id", manager.getId());
				return restMap;
			}
		}
		return null;
	}

}
