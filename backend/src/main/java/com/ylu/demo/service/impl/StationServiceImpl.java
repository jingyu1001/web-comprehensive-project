package com.ylu.demo.service.impl;

import java.util.List;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ylu.demo.common.RestBean;
import com.ylu.demo.entity.StationEntity;
import com.ylu.demo.mapper.StationMapper;
import com.ylu.demo.service.StationService;

@Service
public class StationServiceImpl implements StationService {

	@Autowired
	private StationMapper stationMapper;

	@Override
	public List<StationEntity> list() {
		return stationMapper.selectList(null);
	}

	@Override
	public RestBean getStationPageList(Integer pageNumber, Integer pageSize, String searchDate) {
		RestBean rest = new RestBean();

		if (pageNumber == null || pageNumber < 1) {
			pageNumber = 1;
		}
		if (pageSize == null || pageSize < 1) {
			pageSize = 10;
		}

		IPage<StationEntity> page = new Page<>(pageNumber, pageSize);
		QueryWrapper<StationEntity> qw = new QueryWrapper<>();
		if (searchDate != null && !searchDate.trim().isEmpty()) {
			qw.like("name", searchDate.trim());
		}
		qw.orderByAsc("id");

		IPage<StationEntity> restPage = stationMapper.selectPage(page, qw);
		rest.setData(restPage.getRecords());
		rest.setTotal(restPage.getTotal());
		return rest;
	}

	@Override
	public int addStationone(StationEntity stationEntity) {
		LocalDateTime now = LocalDateTime.now();
		stationEntity.setCreateAt(now);
		stationEntity.setUpdateAt(now);
		return stationMapper.insert(stationEntity);
	}

	@Override
	public int delStationone(Integer id) {
		return stationMapper.deleteById(id);
	}

	@Override
	public StationEntity getStationone(Integer id) {
		return stationMapper.selectById(id);
	}

	@Override
	public int updateStationone(StationEntity stationEntity) {
		if (stationEntity == null || stationEntity.getId() == null) {
			return 0;
		}
		stationEntity.setUpdateAt(LocalDateTime.now());
		return stationMapper.updateById(stationEntity);
	}

}
