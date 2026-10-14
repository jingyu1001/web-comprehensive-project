# 东软电动汽车充电桩移动应用管理平台实践手册

[TOC]



# 1、项目说明

## 1.1 项目开发流程整体说明：

-   可行性研究

    a.  工作负荷：列出现有系统所承担的工作及工作量

    b.  费用开支：列出由于运行现有系统所引起的费用开支

    c.  技术条件方面的可能性

    d.  可选择的其他系统方案

    e.  投资及效益分析

    f.  法律方面的可行性

    g.  。。。


-   需求分析：

    a.  项目功能，项目模块

    b.  对性能的规定

    c.  数据管理能力要求


-   系统设计：指导开发代码的具体做法，对团队合作、代码测试、后期维护有非常重要的作用。

-   系统实现：编码实现项目功能

-   系统测试：决定项目的健壮性，功能的完善程度

-   系统维护：项目后期完善，二次开发

![img](assets/image.png)

-   迭代开发

    - 根据业务复杂度，项目可以进行多次迭代开发

    -  先启迭代

        i.  重点确认需求部分
        
        ii. 少量代码，以项目框架搭建为主
        
	-   精化迭代
    
        i.  重点是分析与设计部分，修改优化和完善需求部分
        
        ii. 进入代码阶段
        
        iii. 少量测试

    -  构造迭代
    
        i.  重点是编码部分，修改优化和完善需求、设计部分
        
        ii. 测试部分也是重点
        
        iii. 进入部署阶段，本次迭代后期，部署也是重点部分
        
        iv. 根据业务规模和实际情况，可能会进行多次构造迭代

    - 移交迭代
    
        i.  重点是部署部分，少量测试和代码优化

![img](assets/image-1706083578376.png)

## 1.2 项目背景

- 石油资源紧张环境污染加剧 

  1、目前我国石油总消耗量的70%主要用于燃油汽车，随着汽车保有量的不断增长，石油资源日益紧张。

  2、城市空气污染总量的70%是由汽车尾气产生的，而噪声的80%也是源于传统的燃油汽车。

  3、每燃烧一升汽油会产生2.37公斤二氧化碳排放，按照中国销售了1900万辆的燃油乘用车，汽车加起来总排放在10亿吨左右。

- 新能源汽车快速发展

  1、国务院办公厅2020年11月2日发布《新能源汽车产业发展规划（2021-2035）》为各项工作的推进列出了计划和时间表。

  2、为落实《国务院办公厅关于加快新能源汽车推广应用的指导意见》，科学引导电动汽车充电基础设施建设，促进电动汽车产业健康快速发展，国家发改委联合能源局等4部门编制了《电动汽车充电基础设施发展指南（2021-2035年）》

​      

​     东软集团于2015年10月在上海创立东软睿驰汽车技术（上海）有限公司。先已经是国内行业领先的基础软件、SOA中间件、自动驾驶和跨域融合车云一体技术产品与服务供应商。东软睿驰以软件技术为核心，融合大数据、人工智能、基础软件等关键技术，聚焦自动驾驶、基础软件、操作系统等关键领域，为车企面向未来技术创新发展，提供卓越的、可迭代升级的核心技术、软硬一体化产品及软件平台产品，致力于成为车企“软件定义汽车”时代可信赖的合作伙伴。

 

- 公共充电桩市场规模及市场容量分析

​      截止2021年11月，全国充电基础设施累计数量为238.5万台，同比增加55%。同期新能源汽车保有量大致800万辆，车桩比约为3:1，远低于《电动汽车充电基础设施发展指南(2015-2020)》规划的1:1。

​      截至2021年11月，我国新能源汽车销量达到299.0万辆，同比增长均为1.7倍。联盟内成员单位总计上报公共类充电桩109.2万台，其中直流充电桩45.0万台、交流充电桩64.6万台。

![img](./assets/wps1.jpg)

​    从2019年11月到2020年11月，月均新增公共类充电桩约1.6万台，从2020年12月到2021年11月，月均新增公共类充电桩约3.3万台，增加了一倍，按平均1.5万/台计算，大致新增设备价值约60亿。 按新建同比增长50%估算，2022年新建充电桩设备价值约90亿，可为空间很大。

​       本文档目的是阐述对“东软电动汽车充电桩管理平台”的软件需求，旨在明确东软电动汽车充电站业务的开发范围，以作为后续开发设计阶段的需求指导文档，为系统开发的概要设计和详细设计提供帮助。通过此文档，开发人员可以初步安排项目进度计划。

## 1.3 开发目标

   东软电动汽车充电桩移动应用管理平台NCS（东软充电桩系统Neusoft iCharge System）服务于三个核心平台：

- 电动汽车充电桩使用用户端（移动平台-NCSC）
- 电动汽车充电桩管理端（PC平台-NCSM）
- 设备端（硬件平台-不完成）。

​    本系统是为电动汽车用户提供充电服务，包含登录、注册、查找充电站、充电桩信息、在线充电、订单查询、个人中心等多个功能。操作简便易懂，支持多种充电桩类型，满足用户出行需求。

![1705473922701](assets/1705473922701.png)

## 1.4 需求调研

对业务相关人进行调研，确定用户需求。

### 1.4.1 NCSC电动汽车充电桩使用用户端需求

| **功能**    | **描述**                                                     |
| ----------- | ------------------------------------------------------------ |
| 登 录、注册 | 使用手机号码（身份唯一识别）进行登录和注册：系统判断手机号是否以及注册，如果已经注册，直接登录系统；如果没有注册，创建新用户后登录。 |
| 查找充电站  | 根据当前位置（经纬度）计算附近的充电站距离，将附近的充电站以列表形式显示出来，并且显示距离、充电价格、各个电站中电桩总数和空余数量以供用户选择。 |
| 充电桩信息  | 点击充电站，显示该电站的充电桩详细信息（空闲、使用中，故障等状态），以及充电站充电桩总数和空余数量。 |
| 地图导航    | 在系统app中使用腾讯地图进行电站位置显示及路线导航            |
| 在线充电    | 用户选择对应空余充电桩进行充电，进行定时充电或者手动结束充电。如果有未完成订单，需要先进行未完成订单结算后，再进行在线充电。 |
| 订单查询    | 显示该用户的已完成订单和未完成订单。对未完成订单进行结算。   |
| 个人信息    | 查看个人信息，包括个人头像、个人昵称、个人钱包等信息，并且可以修改个人头像、个人昵称，钱包充值等功能。 |

### 1.4.2 NCSM电动汽车充电桩管理端需求

| **功能**   | **描述**                                                     |
| ---------- | ------------------------------------------------------------ |
| 登录       | 管理员通过“NCSM电动汽车充电桩管理端”程序，输入自己的登录编码、登录密码进行登录。附录：用户属于公司员工，不能自己注册。员工管理由“东软HR系统”统一管理。 |
| 充电站管理 | 管理充电站位置（经纬度），充电站电价，充电站名称，充电站地址名称 |
| 充电桩管理 | 管理充电站中电桩数量，每个电桩编号等信息                     |
| 汇总报表   | 使用图表功能，对数据进行汇总展示                             |
|            |                                                              |

## 1.5 项目技术

### 1.5.1 开发环境

![1705474460353](assets/1705474460353.png)



# 2、需求分析



## 2.1  用例图

根据功能分解，确定项目整体角色和用例如下：

![充电桩管理平台用例图](assets/充电桩管理平台用例图.jpg)

## 2.2 用例分析

### 2.2.1 充电桩管理员用例分析

- 登录页面功能：
  - 管理员输入“登录用户名”、“登录密码”，以及根据验证码图片显示公式计算的结果后，点击“登录”按钮，将登录信息发送服务器端进行登录操作。
  - 点击验证码图片重新生成新的验证码计算公式图片。
- 管理充电站、充电桩页面功能
  - 初始化：页面初始化时，从服务器端拉取所有充电站信息。
  - 对充电站操作：包含增加新充电站，删除充电站，根据充电站名进行模糊查询，修改充电站信息，分页显示充电站信息。
  - 对充电桩操作：包含增加新充电桩，删除充电桩，修改充电桩信息

### 2.2.2 充电桩使用用户用例分析

- 显示充电站功能：
  - 根据当前位置和充电站的经纬度信息，显示附近的充电站。
  - 充电站信息显示充电价格、充电站中电桩数量和空闲数量、电站距离等信息。
  - 点击充电站，显示该电站中充电桩详细信息。
  - 点击空闲状态的充电桩，去进行充电操作。
  - 点击充电站距离，使用腾讯地图进行导航。
- 用户信息维护功能：
  - 用户输入手机号进行登录。如果手机号存在验证通过后登录，如果手机号不存在自动创建新用户后登录。
  - 登录成功后显示用户信息，包括用户头像、用户昵称、用户钱包余额等信息。
  - 可以修改用户头像、用户昵称、用户钱包余额进行充值等操作。
- 电动汽车充电功能：
  - 用户点击空闲充电桩开始进行充电，选择充电时长和支付方式。
  - 点击确定充电开始进行充电操作，转到充电订单界面，如果有未完成订单，需要先结算后才能进行充电操作。
  - “充电中”状态的订单，会根据时间自动进行计费操作，当用户点击结束充电按钮后，显示充电费用后，从用户钱包余额中进行扣除操作。



# 3、系统设计

## 3.1 原型设计

### 3.1.1 原型设计

本部分使用原型工具墨刀进行页面绘制，配合文档说明，确认每个界面功能。

### 3.1.2 用户端原型设计

![查找充电站](assets/查找充电站.png)

![充电订单](assets/充电订单.png)

![导航](assets/导航.png)

![登录](assets/登录.png)

![我的信息](assets/我的信息.png)



### 3.1.3 管理端原型设计

![登录界面](assets/登录界面.png)

![主界面](assets/主界面.png)

![1705476095845](assets/1705476095845.png)



## 3.2 表设计

### 3.2.1 实体设计：ER图

根据界面功能，确认实体（ER图）

![ER图](assets/ER图.png)

### 3.2.2 表设计

根据ER图和界面原型，确认表字段和关联情况



### 3.2.3 表设计文档

#### 数据表整体设计

| 表名                             | 中文名称      | 说明                                 |
| -------------------------------- | ------------- | ------------------------------------ |
| [station](#station!A1)           | 充电站        | 保存充电站信息                       |
| [pile](#pile!A1)                 | 充电桩        | 保存每个电站中的充电桩信息           |
| [charge_order](#charge_order!A1) | 充电订单      | 保存用户在充电站中使用电桩的消费信息 |
| [user](#user!A1)                 | 用户(用户端） | 保存使用充电站的用户信息             |
| [user_wallet](#user_wallet!A1)   | 用户钱包      | 保存充电站使用用户充值信息           |
| [manager](#manager!A1)           | 用户(管理端） | 保存平台管理人员登录信息             |

---------- -------------------- ------------------------ -------------------------------------------------------------

#### 数据表详细设计

![1705828368696](iCharge.assets/1705828368696.png)

![1705828398229](iCharge.assets/1705828398229.png)

![1705828405685](iCharge.assets/1705828405685.png)

![1705828414594](iCharge.assets/1705828414594.png)

![1705828422121](iCharge.assets/1705828422121.png)

![1705828430039](iCharge.assets/1705828430039.png)

------------ --------------- -------------- ---------- ------------ -----------------

## 3.3 项目UML图

### 3.3.1 用例图

![充电桩管理平台用例图](assets/充电桩管理平台用例图-1705480902768.jpg)

### 3.3.2 类图

![充电桩管理平台类图](assets/充电桩管理平台类图.png)

### 3.3.3 时序图

![充电站页面加载](assets/充电站页面加载.png)

## 3.4 服务器端接口设计

在SpringBoot3的后端工程中使用SpringDoc进行后端接口设计

### 3.4.1 引入依赖

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.1.0</version>
</dependency>
```

### 3.4.2 配置文档信息
创建一个OpenAPI 的bean，配置文档名称等信息
```java
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
@Configuration
public class SpringDocConfig{
    @Bean
    public OpenAPI springShopOpenAPI() {
        return new OpenAPI()
        .info(new Info().title("东软电动汽车充电桩移动应用管理平台API")
              .description("本系统是为电动汽车用户提供充电服务，包含根据经纬度查看附近的充电站、充电桩信息、在线充电、订单查询、个人中心等多个功能。操作简便易懂，支持多种充电桩类型，满足用户出行需求。")
              .version("v0.0.1")
              .license(new License().name("neuedu")))
        .externalDocs(new ExternalDocumentation()
                      .description("东软电动汽车充电桩移动应用管理平台Documentation")
                      .url("https://www.neuedu.com"));
    }
}
```
效果

![1706173587902](assets/1706173587902.png)

### 3.4.3 使用注解
SpringDoc提供了很多注解，在SpringBoot工程中可以实现类和方法的信息说明，由于swagger对SpringBoot3支持不是很友好，因此本项目使用SpringDoc完成，下图为区别：

![1706173885385](assets/1706173885385.png)

实现后端服务说明如下：

![1706173338553](assets/1706173338553.png)

![1706173354538](assets/1706173354538.png)

![1706173370130](assets/1706173370130.png)

![1706173383300](assets/1706173383300.png)

![1706173394277](assets/1706173394277.png)

# 4、系统实现

## 4.1 服务器端项目

### 4.1.1.服务器端项目搭建

#### 4.1.1.1.开发工具检查

1.  开发工具：SpringToolSuite4+（STS）

2.  检查开发工具的jdk配置：jdk17

3.  检查maven构建工具的配置：maven3+

4.  检查开发工具的文件编码配置：utf-8

#### 4.1.1.2.搭建SpringBoot工程

1.  工程类型：

创建SpringBoot工程

![1705481305644](assets/1705481305644.png)



2.  pom.xml文件

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>
	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>3.2.0</version>
		<relativePath/> <!-- lookup parent from repository -->
	</parent>
	<groupId>com.neu</groupId>
	<artifactId>neu-icharge-springboot</artifactId>
	<version>0.0.1-SNAPSHOT</version>
	<name>neu-icharge-springboot</name>
	<description>Demo project for Spring Boot</description>
	<properties>
		<java.version>17</java.version>
	</properties>
	<dependencies>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-web</artifactId>
		</dependency>
		<!-- 
		<dependency>
			<groupId>com.baomidou</groupId>
			<artifactId>mybatis-plus-boot-starter</artifactId>
			<version>3.5.1</version>
		</dependency>
		-->
		<dependency>
			<groupId>com.baomidou</groupId>
			<artifactId>mybatis-plus-boot-starter</artifactId>
			<version>3.5.4.1</version>
			<exclusions>
				<exclusion>
					<groupId>org.mybatis</groupId>
					<artifactId>mybatis-spring</artifactId>
				</exclusion>
			</exclusions>
		</dependency>
		<dependency>
			<groupId>org.mybatis</groupId>
			<artifactId>mybatis-spring</artifactId>
			<version>3.0.3</version>
		</dependency>
		<!-- 验证码 -->
		<dependency>
			<groupId>com.pig4cloud.plugin</groupId>
			<artifactId>easy-captcha</artifactId>
			<version>2.0.0</version>
		</dependency>

		<dependency>
			<groupId>com.mysql</groupId>
			<artifactId>mysql-connector-j</artifactId>
			<scope>runtime</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-test</artifactId>
			<scope>test</scope>
		</dependency>
		
	</dependencies>

	<build>
		<plugins>
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
			</plugin>
		</plugins>
	</build>

</project>

```
3. application.yml
```yaml
server:
  port: 8088

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/neuicharge?charcterEncoding=utf-8&serverTimezone=Asia/Shanghai
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root
    password: 123456
```
4. 工程目录结构

![1705481432809](assets/1705481432809.png)




### 4.1.2.服务器端代码

#### 1、MyBatisPlus分页代码
```java
package com.neu.icharge.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;

//配置分页
@Configuration
public class MyBatisPlusConfig {
	@Bean
	public MybatisPlusInterceptor mybatisPlusInterceptor() {
		MybatisPlusInterceptor inter = new MybatisPlusInterceptor();
		inter.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
		return inter;
	}
}
```
#### 2、返回数据类
```java
package com.neu.icharge.common;

import java.util.List;
import java.util.Objects;

//管理端：分页返回数据类型
public class RestBean {
	private List<?> data;//保存返回页数据
	private Long total;//返回查询总记录数
	private String msg;//返回消息
	public RestBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestBean(List<?> data, Long total, String msg) {
		super();
		this.data = data;
		this.total = total;
		this.msg = msg;
	}
	public List<?> getData() {
		return data;
	}
	public void setData(List<?> data) {
		this.data = data;
	}
	public Long getTotal() {
		return total;
	}
	public void setTotal(Long total) {
		this.total = total;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	@Override
	public int hashCode() {
		return Objects.hash(data, msg, total);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RestBean other = (RestBean) obj;
		return Objects.equals(data, other.data) && Objects.equals(msg, other.msg) && Objects.equals(total, other.total);
	}
	@Override
	public String toString() {
		return "RestBean [data=" + data + ", total=" + total + ", msg=" + msg + "]";
	}
	
}

```

。。。详细参考项目源代码。


## 4.2.前端项目

### 4.2.1.前端Vue项目搭建

#### 4.2.1.1.开发工具检查

1.  检查HBuilderX是否安装成功。

2.  检查npm安装环境： 命令行下输入：npm -v

3.  检查VueCli安装环境：命令行下输入：vue -V
    （注意：本工程使用VueCli3版本）

附录：

1.  安装npm：直接安装node.js （输入 "npm -v" 测试是否安装成功； 输入
    node –v 查看node版本）

2.  全局安装vuecli：npm install -g  vue/cli

3.  查看当前安装的vue-cli版本：vue --version 或 vue –V

4.  卸载旧版本的vue-cli：npm uninstall vue-cli -g

5.  查看远程仓库中的版本号：npm view @vue/cli versions --json

#### 4.2.1.2.搭建VueCli工程

1.  命令行下进入工作空间目录中，输入： vue create neu-icharge-vue-manager（工程名必须小写）

2.  选择预设模板：这里选择“Manually select features”（手动选择特征）

3.  模块选取：Babel、Router

4.  选择是否使用history 形式的路由：选择：N

5.  将依赖文件放在package.json中：选择：“in package.json”

6.  是否将当前选择保存以备下次使用：选择：N

7.  进入创建好的工程目录：cd hisclient

8.  启动工程：npm run serve

9.  在浏览器中测试：<http://localhost:8080>

#### 4.2.1.3.添加其它依赖及配置文件

1.  添加element与axios依赖：
```
npm install element-plus --save

npm install axios --save

npm install vue3-count-to --save

npm install echarts --save
```
#### 4.2.1.4.main.js文件
```javascript
import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'

const app = createApp(App)

app.use(ElementPlus, {
  locale: zhCn,
})
app.use(router)
app.mount('#app')

```
#### 4.2.1.5.index.vue文件

注意：在layout/index.vue文件中，完成项目主界面。
```html
<template>
	<div >
	  <el-container>
	    <el-header>
			<div class="left-icon">
				<img src="../assets/logo.png" class="title-logo"/>
				<span>
					东软电动汽车充电桩管理平台
				</span>
				<el-icon v-show="!isCollapse"  class="hamburger" @click="menuWidthChange()"><Fold/></el-icon>
				<el-icon v-show="isCollapse"  class="hamburger" @click="menuWidthChange()"><Expand/></el-icon>
			</div>
			<div class="right-menu">
				<el-dropdown class="right-menu-item">
					<span class="el-dropdown-link">
						张三
					</span>
					<template #dropdown>
						<el-dropdown-menu>
							<el-dropdown-item divided @click="logout()">退出</el-dropdown-item>
						</el-dropdown-menu>
					</template>
				</el-dropdown>
			</div>
		</el-header>
	    <el-container>		
	      <el-aside width="menuWidth">			  
			    <el-menu  active-text-color="#ffd04b"  background-color="#545c64"
			          class="el-menu-vertical-demo"  text-color="#fff" :collapse="isCollapse"
			          @select="menuSelect"  :default-active="onRouters" >
					<el-menu-item index="/main">
						<el-icon><HomeFilled /></el-icon>
					  <!-- <el-icon><icon-menu /></el-icon> -->
					  <span>首页</span>
					</el-menu-item>					
					<el-sub-menu index="1">
						<template #title>
						  <el-icon><location /></el-icon>
						  <span>充电站管理</span>
						</template>			            
						<el-menu-item index="/stationIndex">充电站查询</el-menu-item>
						<el-menu-item index="/stationAdd">增加充电站</el-menu-item>			           
					</el-sub-menu>
			        <el-sub-menu index="2">
			        	<template #title>
			        	  <el-icon><document /></el-icon>
			        	  <span>充电桩管理</span>
			        	</template>			            
			        	<el-menu-item :index="stationPile">充电桩查询</el-menu-item>
			        	<el-menu-item :index="pileAdd">增加充电桩</el-menu-item>			           
			        </el-sub-menu>
			    </el-menu>
		  </el-aside>		 
	      <el-main>
			  <router-view></router-view>
		  </el-main>
	    </el-container>
	  </el-container>
	</div>
</template>

<script setup>
import { reactive,ref,onMounted,computed } from 'vue'
import { Fold,Document,  Menu as IconMenu,  Location,  Setting, HomeFilled, Expand} from "@element-plus/icons-vue"
import { useRouter,useRoute } from 'vue-router'
const router = useRouter();
const route = useRoute();
const loginName = ref('');
const isCollapse = ref(false);
const menuWidth = ref('200px');
const stationPile = computed(()=>{
	///pileIndex/1
	if(!route.params.stationId){
		return "/pileIndex/1"
	}
	return "/pileIndex/"+route.params.stationId
})
const pileAdd = computed(()=>{
	///pileIndex/1
	if(!route.params.stationId){
		return "/pileAdd/1"
	}
	return "/pileAdd/"+route.params.stationId
})
const onRouters = computed(()=>{
	let r = router.currentRoute.value.path;
	if(r){
		return r;
	}else{
		r = "/main";
		return r;
	}
})

onMounted(()=>{
	let un = window.sessionStorage.getItem("userName");
	if(un){
		loginName.value = un;
	}else{
		router.push("/");
	}
})
const logout = () =>{
	window.sessionStorage.removeItem("userName");
	router.push("/");
}
const menuSelect = (index)=>{
	router.push(index);
}
const menuWidthChange = ()=>{
	isCollapse.value = !isCollapse.value;
	if(isCollapse.value){
		menuWidth.value = '60px';
	}else{
		menuWidth.value = '200px';
	}
}
</script>

<style scoped>
.el-header{
	background-color: #304156;
	color: #BFCBD9;
	height: 50px;
}
.left-icon{
	float: left;
	line-height: 46px;
}
.title-logo{
	width: 20px;
	height: 20px;
	vertical-align: middle;
}
.hamburger{
	display: inline-block;
	vertical-align: middle;
	margin-left: 50px;
}
.right-menu{
	float: right;
	height: 100%;
	line-height: 50px;
	margin-right: 10px;
}
.right-menu-item{
	display: inline-block;
	vertical-align: middle;
}
.el-dropdown-link{
	cursor: pointer;
	color: #BFCBD9;
	display: flex;
	align-items: center;
}
.el-aside{
	background-color: #889AAA;
	height: 100vh;
}
</style>
```
#### 4.2.1.6.路由index.js文件
```javascript
import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'login',
    component: () => import('../views/LoginView.vue')
  },
  {
    path: '/home',
    name: 'home',
    component: () => import('../layout/index.vue'),
	children:[
		{
		  path: '/main',
		  name: 'main',
		  component: () => import('../views/manager/main.vue')
		},
		{
		  path: '/stationIndex',
		  name: 'stationIndex',
		  component: () => import('../views/station/index.vue')
		},
		{
		  path: '/stationAdd',
		  name: 'stationAdd',
		  component: () => import('../views/station/add.vue')
		},
		{
		  path: '/stationUpdate/:id',
		  name: 'stationUpdate',
		  component: () => import('../views/station/update.vue')
		},
		{
		  path: '/pileIndex/:stationId',
		  name: 'pileIndex',
		  component: () => import('../views/pile/index.vue')
		},
		{
		  path: '/pileAdd/:stationId',
		  name: 'pileAdd',
		  component: () => import('../views/pile/add.vue')
		},
	]
  },
]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router

```

。。。详细参考项目源代码。

### 4.2.2 前端移动项目搭建

#### 4.2.2.1 开发工具检查

1. 检查HBuilderX是否安装成功。

2. 检查npm安装环境： 命令行下输入：npm -v

3. 查看当前安装的vue-cli：vue --version 或 vue –V

#### 4.2.2.2 搭建uniapp工程

1. 命令行下进入工作空间目录中，输入： vue create -p dcloudio/uni-preset-vue  neu-icharge-uniapp-customer（工程名必须小写）

2. 选择默认模板

![1706081875431](assets/1706081875431.png)

3. 进入创建好的工程目录：cd neu-icharge-uniapp-customer 

4. 启动工程：npm run serve 

5. 在浏览器中测试：[http://localhost:5](http://localhost:8080)173

#### 4.2.2.3 添加其他依赖及配置文件

在HBuilderX工具中导入工程后，添加需要的依赖

![1706081972130](assets/1706081972130.png)

![1706081994878](assets/1706081994878.png)

#### 4.2.2.4 路由pages.json文件
```json
{
	"pages": [ //pages数组中第一项表示应用启动页，参考：https://uniapp.dcloud.io/collocation/pages
		{
			"path": "pages/index/index",
			"style": {
				"navigationBarTitleText": "电站"
			}
		}
        ,{
            "path" : "pages/my/my",
            "style" :                                                                                    
            {
                "navigationBarTitleText": "",
                "enablePullDownRefresh": false
            }
            
        },
        {
        	"path" : "pages/charge/charge",
        	"style" : 
        	{
        		"navigationBarTitleText" : "",
				"enablePullDownRefresh" : false
        	}
        },
        {
        	"path" : "pages/chargeOrder/chargeOrder",
        	"style" : 
        	{
        		"navigationBarTitleText" : "充电订单",
        		"enablePullDownRefresh" : false
        	}
        }
    ],
	"globalStyle": {
		"navigationBarTextStyle": "black",
		"navigationBarTitleText": "uni-app",
		"navigationBarBackgroundColor": "#6794F6",
		"backgroundColor": "#6794F6"
	},
	"tabBar": {
		"selectedColor": "#0AA671",
		"list": [
			{
				"pagePath": "pages/index/index",
				"text": "充电",
				"iconPath": "static/tab_icons/home.png",
				"selectedIconPath": "static/tab_icons/home-active.png"				
			},
			{
				"pagePath": "pages/my/my",
				"text": "我的",
				"iconPath": "static/tab_icons/my.png",
				"selectedIconPath": "static/tab_icons/my-active.png"
			}
		]
	}
}
```

。。。详细参考项目源代码。
