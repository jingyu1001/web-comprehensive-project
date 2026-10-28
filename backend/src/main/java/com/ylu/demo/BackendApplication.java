package com.ylu.demo;

import java.util.List;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

import com.ylu.demo.entity.ManagerEntity;
import com.ylu.demo.mapper.ManagerMapper;

@SpringBootApplication
@MapperScan("com.ylu.demo.mapper")
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}


	@Bean
	@ConditionalOnProperty(name = "app.print-managers-on-startup", havingValue = "true", matchIfMissing = true)
	public CommandLineRunner printManagersOnStartup(ManagerMapper managerMapper) {
		return args -> {
			try {
				List<ManagerEntity> list = managerMapper.selectList(null);
				for (ManagerEntity manager : list) {
					System.out.println("[id=" + manager.getId() + ", name=" + manager.getName()
							+ ", password=" + manager.getPassword() + "]");
				}
			} catch (Exception e) {
				System.out.println("启动时查询 manager 表失败：" + e.getMessage());
			}
		};
	}

}
