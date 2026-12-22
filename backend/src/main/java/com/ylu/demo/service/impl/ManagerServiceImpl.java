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
		if (map == null || map.get("name") == null || map.get("password") == null) {
			return null;
		}

		String name = map.get("name").toString();
		String password = map.get("password").toString();

		QueryWrapper<ManagerEntity> qw = new QueryWrapper<>();
		qw.eq("name", name);
		List<ManagerEntity> list = managerMapper.selectList(qw);

		for (ManagerEntity manager : list) {
			System.out.println("[id=" + manager.getId() + ", name=" + manager.getName()
					+ ", password=" + manager.getPassword() + "]");

			if (password.equals(manager.getPassword())) {
				Map<String, Object> restMap = new HashMap<>();
				restMap.put("name", manager.getName());
				restMap.put("id", manager.getId());
				return restMap;
			}
		}
		return null;
	}

	@Override
	public Map<String, Object> managerRegister(Map<String, Object> map) {
		Map<String, Object> result = new HashMap<>();
		if (map == null || map.get("name") == null || map.get("password") == null
				|| map.get("name").toString().trim().isEmpty()
				|| map.get("password").toString().trim().isEmpty()) {
			result.put("restState", 0);
			result.put("msg", "用户名和密码不能为空");
			return result;
		}

		String name = map.get("name").toString().trim();
		String password = map.get("password").toString().trim();

		// 按用户名唯一查询：已存在则不允许重复注册
		QueryWrapper<ManagerEntity> qw = new QueryWrapper<>();
		qw.eq("name", name);
		Long count = managerMapper.selectCount(qw);
		if (count != null && count > 0) {
			result.put("restState", 0);
			result.put("msg", "用户名已存在，请更换用户名");
			return result;
		}

		ManagerEntity manager = new ManagerEntity();
		manager.setName(name);
		manager.setPassword(password);
		managerMapper.insert(manager);

		System.out.println("[注册成功] [id=" + manager.getId() + ", name=" + manager.getName()
				+ ", password=" + manager.getPassword() + "]");

		result.put("restState", 1);
		result.put("msg", "注册成功，请登录");
		result.put("name", manager.getName());
		result.put("id", manager.getId());
		return result;
	}

}
