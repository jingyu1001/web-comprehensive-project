package com.ylu.demo.service;

import java.util.List;
import java.util.Map;

/**
 * 管理端首页看板的统计服务。
 *
 * <p>所有数字都来自数据库聚合查询，前端不再写死任何模拟数据。</p>
 */
public interface DashboardService {

	/**
	 * 顶部四张统计卡：用户数、充电收入、电站数、电桩数。
	 *
	 * @return 每项包含 key / label / value（最近有数据月份的值）/ period（该月份）/ total（累计值）
	 */
	List<Map<String, Object>> getSummary();

	/**
	 * 销售业绩：按充电站维度统计订单数、充电桩数、充电收入及其收入占比。
	 */
	Map<String, Object> getPerformance();

	/**
	 * 电桩利用率：按一天 24 小时统计充电时长与利用率。
	 */
	Map<String, Object> getUsage();

	/**
	 * 每日趋势：最近有订单的 7 个日期，统计订单数与充电收入。
	 */
	Map<String, Object> getDaily();

}
