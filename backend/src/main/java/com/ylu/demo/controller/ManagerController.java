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

/**
 * 管理端：登录验证与图片验证码
 * 注意：登录与验证码功能统一由本控制器处理，访问路径为 /manager/managerLogin 与 /manager/captcha
 */
@RestController
@CrossOrigin
@RequestMapping("/manager")
public class ManagerController {

	@Autowired
	private ManagerService managerService;

	@Autowired
	private ManagerMapper managerMapper;

	// 临时存储验证码答案，key=客户端IP，value=验证码答案
	private static Map<String, String> codeMap = new ConcurrentHashMap<>();

	// 管理端：登录验证
	@RequestMapping("/managerLogin")
	public Map<String, Object> managerLogin(@RequestBody Map<String, Object> map, HttpServletRequest request) {
		// 先校验验证码：与 captcha() 用同一个 key（客户端IP）取出答案比对
		String expected = codeMap.get(request.getRemoteAddr());
		Object inputCode = map.get("code");
		boolean captchaOk = expected != null && inputCode != null
				&& expected.equalsIgnoreCase(inputCode.toString().trim());
		// 无论本次校验是否通过，都立即作废该验证码：
		// 防止同一个验证码被反复用于暴力猜测密码（一次性使用）
		codeMap.remove(request.getRemoteAddr());

		if (!captchaOk) {
			Map<String, Object> fail = new HashMap<>();
			fail.put("restState", 0);
			fail.put("msg", "验证码错误");
			fail.put("captchaError", true);   // 前端据此刷新验证码
			return fail;
		}

		Map<String, Object> restMap = managerService.managerLogin(map);
		if (restMap == null) {
			restMap = new HashMap<>();
			restMap.put("restState", 0);
			restMap.put("msg", "用户名或密码错误");
		} else {
			restMap.put("restState", 1);
			restMap.put("msg", "登录成功!返回后端信息：202406024135");
		}
		return restMap;
	}

	// 管理端：图片验证码
	@RequestMapping("/captcha")
	public String captcha(HttpServletRequest request) {
		Captcha captcha = new ArithmeticCaptcha(120, 36);
		codeMap.put(request.getRemoteAddr(), captcha.text());

		// 验证码生成图片字符串
		return captcha.toBase64();
	}

	// 临时自测接口：查询 manager 表全部数据，用于确认数据库连接是否正常
	// 验证完成后可删除本方法
	@RequestMapping("/list")
	public List<ManagerEntity> list() {
		return managerMapper.selectList(new QueryWrapper<ManagerEntity>());
	}

}
