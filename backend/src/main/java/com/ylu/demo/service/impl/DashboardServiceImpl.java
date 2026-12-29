package com.ylu.demo.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.ylu.demo.service.DashboardService;

/**
 * 看板统计实现：全部基于数据库中已有的表做聚合，不返回任何写死的数字。
 */
@Service
public class DashboardServiceImpl implements DashboardService {

	private final JdbcTemplate jdbcTemplate;

	public DashboardServiceImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public List<Map<String, Object>> getSummary() {
		List<Map<String, Object>> result = new ArrayList<>();

		result.add(buildMetric("user", "用户数",
				"SELECT DATE_FORMAT(create_at, '%Y-%m') AS period, COUNT(*) AS value"
						+ " FROM `user` WHERE create_at IS NOT NULL GROUP BY period ORDER BY period DESC LIMIT 1",
				"SELECT COUNT(*) FROM `user`"));

		result.add(buildMetric("revenue", "充电收入",
				"SELECT DATE_FORMAT(start_at, '%Y-%m') AS period, COALESCE(SUM(price), 0) AS value"
						+ " FROM charge_order WHERE start_at IS NOT NULL GROUP BY period ORDER BY period DESC LIMIT 1",
				"SELECT COALESCE(SUM(price), 0) FROM charge_order"));

		result.add(buildMetric("station", "电站数",
				"SELECT DATE_FORMAT(create_at, '%Y-%m') AS period, COUNT(*) AS value"
						+ " FROM station WHERE create_at IS NOT NULL GROUP BY period ORDER BY period DESC LIMIT 1",
				"SELECT COUNT(*) FROM station"));

		result.add(buildMetric("pile", "电桩数",
				"SELECT DATE_FORMAT(create_at, '%Y-%m') AS period, COUNT(*) AS value"
						+ " FROM pile WHERE create_at IS NOT NULL GROUP BY period ORDER BY period DESC LIMIT 1",
				"SELECT COUNT(*) FROM pile"));

		return result;
	}

	@Override
	public Map<String, Object> getPerformance() {
		String sql = """
				SELECT s.name AS name,
				       COALESCE(o.orders, 0) AS orders,
				       COALESCE(p.piles, 0) AS piles,
				       COALESCE(o.revenue, 0) AS revenue
				FROM station s
				LEFT JOIN (SELECT station_id, COUNT(*) AS orders, SUM(price) AS revenue
				           FROM charge_order GROUP BY station_id) o ON o.station_id = s.id
				LEFT JOIN (SELECT station_id, COUNT(*) AS piles
				           FROM pile GROUP BY station_id) p ON p.station_id = s.id
				ORDER BY s.id
				""";

		List<String> stations = new ArrayList<>();
		List<Object> orders = new ArrayList<>();
		List<Object> piles = new ArrayList<>();
		List<Object> revenue = new ArrayList<>();
		BigDecimal totalRevenue = BigDecimal.ZERO;

		for (Map<String, Object> row : jdbcTemplate.queryForList(sql)) {
			stations.add(row.get("name") == null ? "" : row.get("name").toString());
			orders.add(row.get("orders") == null ? 0 : row.get("orders"));
			piles.add(row.get("piles") == null ? 0 : row.get("piles"));

			Object rawRevenue = row.get("revenue");
			BigDecimal stationRevenue = rawRevenue == null ? BigDecimal.ZERO : new BigDecimal(rawRevenue.toString());
			revenue.add(stationRevenue.setScale(2, RoundingMode.HALF_UP));
			totalRevenue = totalRevenue.add(stationRevenue);
		}

		// 收入占比：每个站的收入 / 全部收入 * 100（%）
		List<Object> revenueShare = new ArrayList<>();
		for (Object item : revenue) {
			BigDecimal stationRevenue = (BigDecimal) item;
			if (totalRevenue.signum() == 0) {
				revenueShare.add(BigDecimal.ZERO.setScale(1));
			} else {
				revenueShare.add(stationRevenue.multiply(BigDecimal.valueOf(100))
						.divide(totalRevenue, 1, RoundingMode.HALF_UP));
			}
		}

		Map<String, Object> result = new LinkedHashMap<>();
		result.put("stations", stations);
		result.put("orders", orders);
		result.put("piles", piles);
		result.put("revenue", revenue);
		result.put("revenueShare", revenueShare);
		result.put("totalRevenue", totalRevenue.setScale(2, RoundingMode.HALF_UP));
		return result;
	}

	@Override
	public Map<String, Object> getUsage() {
		Integer pileCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pile", Integer.class);

		// 订单按开始时间归属到小时；跨小时的订单只算在开始的那个小时里
		String sql = """
				SELECT HOUR(start_at) AS hour_of_day,
				       COUNT(*) AS orders,
				       COALESCE(SUM(TIMESTAMPDIFF(MINUTE, start_at, stop_at)), 0) AS minutes
				FROM charge_order
				WHERE start_at IS NOT NULL AND stop_at IS NOT NULL
				GROUP BY hour_of_day
				""";

		Map<Integer, Map<String, Object>> byHour = new HashMap<>();
		for (Map<String, Object> row : jdbcTemplate.queryForList(sql)) {
			Object key = row.get("hour_of_day");
			if (key instanceof Number) {
				byHour.put(((Number) key).intValue(), row);
			}
		}

		List<String> hours = new ArrayList<>();
		List<Object> orderCounts = new ArrayList<>();
		List<Object> usedHours = new ArrayList<>();
		List<Object> rates = new ArrayList<>();

		for (int hour = 0; hour < 24; hour++) {
			hours.add(String.format("%02d:00", hour));

			Map<String, Object> row = byHour.get(hour);
			Number orderNumber = row == null ? null : (Number) row.get("orders");
			Number minuteNumber = row == null ? null : (Number) row.get("minutes");
			long orderCount = orderNumber == null ? 0L : orderNumber.longValue();
			long minutes = minuteNumber == null ? 0L : minuteNumber.longValue();

			BigDecimal hoursUsed = BigDecimal.valueOf(minutes).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
			BigDecimal rate = (pileCount == null || pileCount == 0)
					? BigDecimal.ZERO.setScale(2)
					: hoursUsed.multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(pileCount), 2, RoundingMode.HALF_UP);

			orderCounts.add(orderCount);
			usedHours.add(hoursUsed);
			rates.add(rate);
		}

		Map<String, Object> result = new LinkedHashMap<>();
		result.put("hours", hours);
		result.put("orders", orderCounts);
		result.put("usedHours", usedHours);
		result.put("rates", rates);
		result.put("pileCount", pileCount == null ? 0 : pileCount);
		return result;
	}

	@Override
	public Map<String, Object> getDaily() {
		String sql = """
				SELECT DATE(start_at) AS stat_date,
				       COUNT(*) AS orders,
				       COALESCE(SUM(price), 0) AS revenue
				FROM charge_order
				WHERE start_at IS NOT NULL
				GROUP BY DATE(start_at)
				ORDER BY stat_date DESC
				LIMIT 7
				""";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
		List<String> days = new ArrayList<>();
		List<Object> orders = new ArrayList<>();
		List<Object> revenues = new ArrayList<>();

		//查询按日期倒序，返回前端时改成按日期正序
		for (int i = rows.size() - 1; i >= 0; i--) {
			Map<String, Object> row = rows.get(i);
			Object day = row.get("stat_date");
			Object orderCount = row.get("orders");
			Object rawRevenue = row.get("revenue");

			days.add(day == null ? "" : day.toString());
			orders.add(orderCount == null ? 0 : orderCount);
			BigDecimal revenue = rawRevenue == null ? BigDecimal.ZERO : new BigDecimal(rawRevenue.toString());
			revenues.add(revenue.setScale(2, RoundingMode.HALF_UP));
		}

		Map<String, Object> result = new LinkedHashMap<>();
		result.put("days", days);
		result.put("orders", orders);
		result.put("revenue", revenues);
		return result;
	}

	/**
	 * 组装一张统计卡：value 取"最近有数据的那一个月"的值，period 为该月份，total 为累计值。
	 */
	private Map<String, Object> buildMetric(String key, String label, String latestSql, String totalSql) {
		Map<String, Object> item = new LinkedHashMap<>();
		item.put("key", key);
		item.put("label", label);
		item.put("value", 0);
		item.put("period", null);
		item.put("total", 0);
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(latestSql);
			if (!rows.isEmpty()) {
				Map<String, Object> row = rows.get(0);
				Object period = row.get("period");
				Object value = row.get("value");
				item.put("period", period == null ? null : period.toString());
				item.put("value", value == null ? 0 : value);
			}
			Object total = jdbcTemplate.queryForObject(totalSql, Object.class);
			item.put("total", total == null ? 0 : total);
		} catch (Exception e) {
			// 单张卡查询失败不应让整个看板挂掉，返回 0 并在响应里带上原因
			item.put("error", e.getMessage());
		}
		return item;
	}

}
