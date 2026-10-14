package com.ylu.demo.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wf.captcha.ArithmeticCaptcha;
import com.wf.captcha.base.Captcha;

@RestController
@CrossOrigin
@RequestMapping("/user")
public class UserController {

    // 【新增】临时存储验证码答案，key=UUID，value=答案
    private static Map<String, String> captchaStore = new ConcurrentHashMap<>();

    @RequestMapping("/captcha")
    public Map<String, String> captcha() {
        Captcha captcha = new ArithmeticCaptcha(120, 36);
        String uuid = UUID.randomUUID().toString();
        // 把答案存起来
        captchaStore.put(uuid, captcha.text());

        Map<String, String> result = new HashMap<>();
        result.put("uuid", uuid);
        result.put("image", captcha.toBase64());
        return result;
    }

    // 【新增】登录校验
    @RequestMapping("/login")
    public Map<String, Object> login(
            @RequestParam String uuid,
            @RequestParam String code) {

        Map<String, Object> result = new HashMap<>();
        String expected = captchaStore.get(uuid);
        captchaStore.remove(uuid); // 用完即删，防止重复使用

        if (expected != null && expected.equalsIgnoreCase(code)) {
            result.put("success", true);
            result.put("message", "登录成功");
        } else {
            result.put("success", false);
            result.put("message", "验证码错误，请重试");
        }
        return result;
    }
}