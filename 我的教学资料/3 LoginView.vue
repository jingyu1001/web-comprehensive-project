<template>
	<div class="login-container">
	  <el-form :model="loginForm"label-width="80px" label-position="left" class="login-form">
		<div class="title-container">
			东软电动汽车充电桩管理平台
		</div>
		<el-form-item label="用户名">
		  <el-input  v-model="loginForm.name" placeholder="输入登录用户名称" />
		</el-form-item>
		<el-form-item label="密 码">
		  <el-input  v-model="loginForm.password" type="password" show-password placeholder="输入登录密码" />
		</el-form-item>
		<el-form-item label="验证码">
		  <el-input v-model="loginForm.code" placeholder="输入验证码"/>
		</el-form-item>		
		<el-form-item>
		  <el-button type="primary" @click="onSubmit">登录</el-button>
		  <!-- <el-button>注册</el-button> -->
		</el-form-item>
		<div class="tips">
				  <span style="margin-right: 20px;">用户名：张三</span>
				  <span>密码：123</span>
		</div>
	  </el-form>
	  <div class="copyright">
		  <p>Copyright @2021 - 2024 neutech.com All Rights Reserved. 睿道技术 版权所有</p>
		  <p>ICP备案号：辽ICP备20XXXXXXXXXXXX号-X</p>
	  </div>
	</div>
</template>

<script setup>
import { reactive } from 'vue'

const loginForm = reactive({
  name: '',
  password: '',
  code: '',
})

</script>

<style scoped>
.login-container{
	height: 100vh;
	width: 100%;
	background-color: #283443;
}
.login-form{
	position: relative;
	width: 520px;
	padding: 160px 35px 0;
	margin: 0 auto;
}
.title-container{
	font-size: 26px;
	margin: 0px auto 40px auto;
	text-align: center;
	color: #FFFFFF;
	font-weight: 700;
}
.tips{
	font-size: 14px;
	color: #FFFFFF;
	margin-bottom: 10px;
	text-align: center;
}
.copyright{
	width: 100%;
	position: absolute;
	font-size: 12px;
	color: #CCCCCC;
	text-align: center;
}
</style>