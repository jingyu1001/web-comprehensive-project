package com.ylu.demo.controller;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ylu.demo.entity.PileEntity;
import com.ylu.demo.service.PileService;

@RestController
@CrossOrigin
@RequestMapping("/pile")
public class PileController {

	@Autowired
	private PileService pileService;

	//管理端：根据充电站id查询该站下的充电桩
	@RequestMapping("/queryPileByStationId")
	public List<PileEntity> queryPileByStationId(Integer stationId) {
		return pileService.queryPileByStationId(stationId);
	}

	@RequestMapping("/addPileOne")
	public Map<String,Object> addPileOne(String stationId, String code) {
		return pileService.addPileOne(stationId,code);
	}

	//管理端：根据id删除一个充电桩
	@RequestMapping("/delPileOne")
	public Map<String,Object> delPileOne(Long id) {
		int num=pileService.delPileOne(id);
		Map<String,Object>rest=new HashMap<>();
		if(num==1){
			rest.put("msg","成功删除一个充电桩!");
		}else{
			rest.put("msg","删除充电桩失败！");
		}
		return rest;
	}

	//管理端：根据id批量删除充电桩
	@RequestMapping("/delPileMany")
	public Map<String,Object> delPileMany(@RequestBody Long[] ids) {
		Map<String,Object>rest=new HashMap<>();
		if(ids==null || ids.length==0){
			rest.put("msg","请先选择要删除的充电桩");
			return rest;
		}
		int num=0;
		for(Long id:ids)num+=pileService.delPileOne(id);
		if(num==ids.length){
			rest.put("msg","成功删除"+num+"个充电桩!");
		}else{
			rest.put("msg","删除充电桩失败！仅删除了"+num+"个");
		}
		return rest;
	}

	//管理端：根据id查询一个充电桩
	@RequestMapping("/getPileOne")
	public PileEntity getPileOne(Long id) {
		return pileService.getPileOne(id);
	}

	//管理端：修改一个充电桩
	@RequestMapping("/updatePileOne")
	public Map<String,Object> updatePileOne(@RequestBody PileEntity pileEntity) {
		return pileService.updatePileOne(pileEntity);
	}
}
