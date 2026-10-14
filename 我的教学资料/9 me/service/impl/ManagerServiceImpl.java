package com.ylu.me.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ylu.me.entity.ManagerEntity;
import com.ylu.me.mapper.ManagerMapper;
import com.ylu.me.service.ManagerService;
@Service
public class ManagerServiceImpl implements ManagerService {
	@Autowired
	private ManagerMapper managerMapper;
	@Override
	public Map<String, Object> managerLogin(Map<String, Object> map) {
		Map<String, Object> restMap = new HashMap<>();
		String name = map.get("name").toString();
		QueryWrapper<ManagerEntity> qw = new QueryWrapper<>();
		qw.eq("name",name);
		List<ManagerEntity> list = managerMapper.selectList(qw);
		for(ManagerEntity manager : list) {
			if(map.get("password").toString().equals(manager.getPassword())) {
				restMap.put("name", manager.getName());
//				map.put("password", manager.getPassword());
				restMap.put("id", manager.getId());
				return restMap;
			}
		}
		return null;
	}

}
