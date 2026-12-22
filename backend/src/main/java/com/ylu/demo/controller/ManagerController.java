package com.ylu.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wf.captcha.ArithmeticCaptcha;
import com.wf.captcha.base.Captcha;
import com.ylu.demo.entity.ManagerEntity;
import com.ylu.demo.mapper.ManagerMapper;
import com.ylu.demo.service.ManagerService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin
@RequestMapping("/manager")
public class ManagerController {

	@Autowired
	private ManagerService managerService;

	@Autowired
	private ManagerMapper managerMapper;

	private static Map<String, String> codeMap = new ConcurrentHashMap<>();

	@RequestMapping("/managerLogin")
	public Map<String, Object> managerLogin(@RequestBody Map<String, Object> map, HttpServletRequest request) {

		String expected = codeMap.get(request.getRemoteAddr());
		Object inputCode = map.get("code");
		boolean captchaOk = expected != null && inputCode != null
				&& expected.equalsIgnoreCase(inputCode.toString().trim());

		codeMap.remove(request.getRemoteAddr());

		if (!captchaOk) {
			Map<String, Object> fail = new HashMap<>();
			fail.put("restState", 0);
			fail.put("msg", "验证码错误");
			fail.put("captchaError", true);   
			return fail;
		}

		Map<String, Object> restMap = managerService.managerLogin(map);
		if (restMap == null) {
			restMap = new HashMap<>();
			restMap.put("restState", 0);
			restMap.put("msg", "用户名或密码错误");
		} else {
			restMap.put("restState", 1);
			restMap.put("msg", "登录成功");
		}
		return restMap;
	}

	@RequestMapping("/captcha")
	public String captcha(HttpServletRequest request) {
		Captcha captcha = new ArithmeticCaptcha(120, 36);
		codeMap.put(request.getRemoteAddr(), captcha.text());

		return captcha.toBase64();
	}

	@RequestMapping("/list")
	public List<ManagerEntity> list() {
		List<ManagerEntity> list = managerMapper.selectList(new QueryWrapper<ManagerEntity>());

		for (ManagerEntity manager : list) {
			System.out.println("[id=" + manager.getId() + ", name=" + manager.getName()
					+ ", password=" + manager.getPassword() + "]");
		}

		return list;
	}

	@RequestMapping("/register")
	public Map<String, Object> register(@RequestBody Map<String, Object> map) {
		return managerService.managerRegister(map);
	}

}
