package com.ylu.demo.service;

import java.util.List;
import java.util.Map;

import com.ylu.demo.entity.PileEntity;

public interface PileService {

	List<PileEntity> queryPileByStationId(Integer stationId);

	Map<String, Object> addPileOne(String stationId, String code);

	int delPileOne(Long id);

	PileEntity getPileOne(Long id);

	Map<String, Object> updatePileOne(PileEntity pileEntity);
}
