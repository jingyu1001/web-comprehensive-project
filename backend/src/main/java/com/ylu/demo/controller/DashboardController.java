package com.ylu.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ylu.demo.service.DashboardService;

/**
 * 管理端首页看板数据接口，前端登录后直接调用这三个接口渲染卡片和图表。
 */
@RestController
@CrossOrigin
@RequestMapping("/dashboard")
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	/** 顶部统计卡 */
	@GetMapping("/summary")
	public List<Map<String, Object>> summary() {
		return dashboardService.getSummary();
	}

	/** 销售业绩（按充电站） */
	@GetMapping("/performance")
	public Map<String, Object> performance() {
		return dashboardService.getPerformance();
	}

	/** 电桩利用率（按小时） */
	@GetMapping("/usage")
	public Map<String, Object> usage() {
		return dashboardService.getUsage();
	}

	/** 每日订单与收入趋势（最近有订单的 7 天） */
	@GetMapping("/daily")
	public Map<String, Object> daily() {
		return dashboardService.getDaily();
	}

}
