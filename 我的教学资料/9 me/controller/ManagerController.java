package com.ylu.me.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wf.captcha.ArithmeticCaptcha;
import com.wf.captcha.base.Captcha;
import com.ylu.me.service.ManagerService;

import jakarta.servlet.http.HttpServletRequest;
@RestController
@CrossOrigin
@RequestMapping("/manager")
public class ManagerController {
	@Autowired
	private ManagerService managerService;
	private static Map<String,String> codeMap = new HashMap<>();
	//管理端：登录验证  
	@RequestMapping("/managerLogin")
	public Map<String,Object> managerLogin(@RequestBody Map<String,Object> map,HttpServletRequest request){
//		System.out.println(map.get("name"));
		Map<String,Object> restMap = managerService.managerLogin(map);
//		String codeText = codeMap.get(request.getRemoteAddr());
//		if(codeText!=null && codeText.equals(map.get("code"))) {
			if(restMap == null) {
				restMap = new HashMap<>();
				restMap.put("restState", 0);
				restMap.put("msg", "用户名或密码错误");
			}else {
				restMap.put("restState", 1);
				restMap.put("msg", "登录成功");
			}
//		}else {
//			restMap = new HashMap<>();
//			restMap.put("restState", 0);
//			restMap.put("msg", "验证码错误");
//		}
		
		return restMap;
	}
	//管理端：图片验证码
	@RequestMapping("/captcha")
	public String captcha(HttpServletRequest request) {
		Captcha captcha = new ArithmeticCaptcha(120,36);
		codeMap.put(request.getRemoteAddr(), captcha.text());
		
		//验证码生成图片字符串
		String s = captcha.toBase64();
		return s;
	}
}
