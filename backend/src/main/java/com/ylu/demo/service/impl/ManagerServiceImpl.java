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
			// 登录查询数据库后，在控制台输出查到的记录，格式如：
			// [id=2, name=刘月鸣, password=135]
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

}
