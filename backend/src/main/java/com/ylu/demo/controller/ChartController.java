package com.ylu.demo.controller;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/chart")
public class ChartController {
	@GetMapping("/yearly")
	public Map<String, Object> getYearlyStats() {
		Map<String, Object> result = new HashMap<>();
		result.put("stationCounts", List.of(50, 55, 80, 88, 300, 400, 400, 400));
		result.put("pileCounts", List.of(220, 260, 300, 330, 1100, 1200, 1200, 1200));  
	    List<Integer> incomes = List.of(400, 600, 700, 700, 1500, 1400, 1400, 1600);
	    List<Integer> growthRates = new ArrayList<>();
	    
	    //计算同比增长率：(今年-去年)/去年*100
	    for(int i=0; i<incomes.size(); i++) {
	        if(i==0){
	            growthRates.add(0);
	        }else{
	            double rate=((double)(incomes.get(i)-incomes.get(i-1))/incomes.get(i-1))*100;
	            growthRates.add((int)Math.round(rate));
	        }
	    }
	    result.put("incomes", incomes);
	    result.put("growthRates", growthRates);
	    return result;
	}
	
	@GetMapping("/hourly")
	public Map<String, Object> getHourlyUsage() {
	    Map<String, Object> result = new HashMap<>();
	    result.put("usageRates", List.of(33, 40, 8, 32, 35, 84, 60, 33, 30, 43, 32, 35, 37));
	    return result;
	}
}

