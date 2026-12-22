package com.ylu.demo.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ylu.demo.entity.PileEntity;
import com.ylu.demo.mapper.PileMapper;
import com.ylu.demo.service.PileService;

@Service
public class PileServiceImpl implements PileService {

	@Autowired
	private PileMapper pileMapper;

	@Override
	public List<PileEntity> queryPileByStationId(Integer stationId) {
		if (stationId == null) {
			return new ArrayList<>();
		}
		QueryWrapper<PileEntity> qw = new QueryWrapper<>();
		qw.eq("station_id", stationId);
		qw.orderByAsc("id");
		return pileMapper.selectList(qw);
	}

	@Override
	public Map<String, Object> addPileOne(String stationId, String code) {
		Map<String,Object>rest=new HashMap<String ,Object>();
		if (stationId == null || stationId.trim().isEmpty() || code == null || code.trim().isEmpty()) {
			rest.put("msg","参数不完整，增加电桩失败");
			return rest;
		}
		long stationIdValue;
		try {
			stationIdValue = Long.parseLong(stationId.trim());
		} catch (NumberFormatException e) {
			rest.put("msg","充电站编号不合法，增加电桩失败");
			return rest;
		}
		PileEntity pile = new PileEntity();
		pile.setCode(code.trim());
		pile.setStationId(stationIdValue);
		pile.setState(0);
		LocalDateTime now=LocalDateTime.now();
		pile.setCreateAt(now);
		pile.setUpdateAt(now);
		int num=pileMapper.insert(pile);
		if(num==1){
			rest.put("msg","成功增加一个电桩");
		}else{
			rest.put("msg","增加电桩失败");
		}
		return rest;
	}

	@Override
	public int delPileOne(Long id) {
		if (id == null) {
			return 0;
		}
		return pileMapper.deleteById(id);
	}

	@Override
	public PileEntity getPileOne(Long id) {
		if (id == null) {
			return null;
		}
		return pileMapper.selectById(id);
	}

	@Override
	public Map<String, Object> updatePileOne(PileEntity pileEntity) {
		Map<String,Object>rest=new HashMap<String,Object>();
		if (pileEntity == null || pileEntity.getId() == null) {
			rest.put("msg","参数不完整，修改充电桩失败");
			return rest;
		}
		PileEntity old = pileMapper.selectById(pileEntity.getId());
		if (old == null) {
			rest.put("msg","充电桩不存在，修改失败");
			return rest;
		}
		String code = pileEntity.getCode() == null ? "" : pileEntity.getCode().trim();
		if (code.isEmpty()) {
			rest.put("msg","充电桩编号不能为空，修改失败");
			return rest;
		}
		Integer state = pileEntity.getState() == null ? old.getState() : pileEntity.getState();
		if (state != 0 && state != 1 && state != 2) {
			rest.put("msg","充电桩状态不合法，修改失败");
			return rest;
		}
		QueryWrapper<PileEntity> qw = new QueryWrapper<>();
		qw.eq("station_id", old.getStationId());
		qw.eq("code", code);
		qw.ne("id", pileEntity.getId());
		Long exists = pileMapper.selectCount(qw);
		if (exists != null && exists > 0) {
			rest.put("msg","该充电站下已存在编号为 " + code + " 的充电桩，修改失败");
			return rest;
		}
		PileEntity update = new PileEntity();
		update.setId(pileEntity.getId());
		update.setCode(code);
		update.setState(state);
		update.setUpdateAt(LocalDateTime.now());
		int num = pileMapper.updateById(update);
		if (num == 1) {
			rest.put("msg","成功修改一个充电桩!");
		} else {
			rest.put("msg","修改充电桩失败！");
		}
		return rest;
	}

}
