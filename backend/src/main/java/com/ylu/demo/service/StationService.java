package com.ylu.demo.service;

import java.util.List;

import com.ylu.demo.common.RestBean;
import com.ylu.demo.entity.StationEntity;

public interface StationService {

	List<StationEntity> list();

	RestBean getStationPageList(Integer pageNumber, Integer pageSize, String searchDate);

	int addStationone(StationEntity stationEntity);

	int delStationone(Integer id);

	StationEntity getStationone(Integer id);

	int updateStationone(StationEntity stationEntity);
}
