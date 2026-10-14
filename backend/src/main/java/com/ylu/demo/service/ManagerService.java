package com.ylu.demo.service;

import java.util.Map;

/**
 * 管理端业务接口
 */
public interface ManagerService {

	/**
	 * 管理端登录验证：按用户名查询 manager 表，再比对密码
	 *
	 * @param map 前端提交的表单，包含 name、password
	 * @return 验证通过返回管理员信息（name、id）；用户名或密码不匹配返回 null
	 */
	Map<String, Object> managerLogin(Map<String, Object> map);

}
