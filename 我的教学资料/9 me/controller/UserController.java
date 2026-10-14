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
@RestController
@CrossOrigin
@RequestMapping("/user")
public class UserController {
	@RequestMapping("/captcha")
	public String captcha() {
		Captcha captcha =new ArithmeticCaptcha(120,36);
		String s=captcha.toBase64();
		return s;
	}
//	@Autowired
//	private UserService userService;
//
//	@RequestMapping("/login")
//	public Map<String,Object> login(String mobilePhone) {
//		return userService.login(mobilePhone);
//	}
//	
}
