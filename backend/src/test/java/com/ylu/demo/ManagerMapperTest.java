package com.ylu.demo;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ylu.demo.entity.ManagerEntity;
import com.ylu.demo.mapper.ManagerMapper;

/**
 * 数据库连接测试：查询 manager 表全部数据并打印
 * 在 STS 中右键本类 -> Run As -> JUnit Test
 */
@SpringBootTest
public class ManagerMapperTest {

	@Autowired
	private ManagerMapper managerMapper;

	@Test
	public void list() {
		List<ManagerEntity> list = managerMapper.selectList(null);
		for (ManagerEntity s : list) {
			System.out.println(s);
		}
	}

}
