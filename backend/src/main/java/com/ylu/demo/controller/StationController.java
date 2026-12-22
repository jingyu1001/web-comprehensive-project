package com.ylu.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ylu.demo.common.RestBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ylu.demo.entity.StationEntity;
import com.ylu.demo.service.StationService;

@RestController
@CrossOrigin
@RequestMapping("/station")
public class StationController {

	@Autowired
	private StationService stationService;

	@RequestMapping("/list")
	public List<StationEntity> list() {
		return stationService.list();
	}
	//管理端：分页查询电站信息
	@RequestMapping("/getStationPageList")
	public RestBean getStationPageList(Integer pageNumber, Integer pageSize, String searchDate) {
		RestBean rest = stationService.getStationPageList(pageNumber, pageSize, searchDate);
		return rest;
	}
	//管理端：根据id查询电站信息
	@RequestMapping("/getStationone")
	public StationEntity getStationone(Integer id) {
		StationEntity rest = stationService.getStationone(id);
		return rest;
	}
	//管理端：增加一条充电站信息
	@RequestMapping("/addStationone")
	public Map<String,Object>addStationone(@RequestBody StationEntity stationEntity){
		int num=stationService.addStationone(stationEntity);
		Map<String,Object>rest=new HashMap<>();
		if(num==1){
			rest.put("msg","成功增加一条充电站信息!");
		}else{
			rest.put("msg","增加充电站信息失败！");
		}
		return rest;
	}
	//管理端：删除一条充电站信息
	@RequestMapping("/delStationone")
	public Map<String,Object>delStationone(Integer id){
		int num=stationService.delStationone(id);
		Map<String,Object>rest=new HashMap<>();
		if(num==1){
			rest.put("msg","成功删除一条充电站信息!");
		}else{
			rest.put("msg","删除充电站信息失败！");
		}
		return rest;
	}
	//管理端：删除多条充电站信息
	@RequestMapping("/delStationMany")
	public Map<String,Object>delStationMany(@RequestBody Integer[] ids){
		int num=0;
		for(Integer id:ids)num+=stationService.delStationone(id);

		Map<String,Object>rest=new HashMap<>();
		if(num==ids.length){
			rest.put("msg","成功删除"+num+"条充电站信息!");
		}else{
			rest.put("msg","删除充电站信息失败！仅删除了"+num+"条信息");
		}
		return rest;
	}
	//管理端：根据id修改一条充电站信息
	@RequestMapping("/updateStationone")
	public Map<String,Object> updateStationone(@RequestBody StationEntity stationEntity){
		int num=stationService.updateStationone(stationEntity);
		Map<String,Object>rest=new HashMap<>();
		if(num==1){
			rest.put("msg","成功修改一条充电站信息!");
		}else{
			rest.put("msg","修改充电站信息失败！");
		}
		return rest;
	}
}
