<template>
  <div class="login-container">
    <el-form
      ref="loginFormRef"
      :model="loginForm"
      :rules="rules"
      label-width="80px"
      label-position="left"
      class="login-form"
    >
      <div class="title-container">
        东软电动汽车充电桩管理平台
      </div>

      <el-form-item label="用户名" prop="name">
        <el-input v-model="loginForm.name" :prefix-icon="User" placeholder="输入登录用户名称" />
      </el-form-item>

      <el-form-item label="密  码" prop="password">
        <el-input v-model="loginForm.password" type="password" show-password :prefix-icon="Lock" placeholder="输入登录密码" />
      </el-form-item>

      <el-form-item label="验证码" prop="code">
        <el-input
          v-model="loginForm.code"
          :prefix-icon="View"
          placeholder="输入验证码"
          style="width: 65%;"
        />
        <el-image
          :src="captchaBase64"
          class="codeImg"
          @click="captcha()"
        />
      </el-form-item>

      <el-form-item label-width="0" class="button-item">
        <el-button type="primary" @click="onSubmit(loginFormRef)">登录</el-button>
        <el-button type="success" @click="goRegister">注册</el-button>
      </el-form-item>

      <div class="tips">
        <span style="margin-right: 20px;">用户名：刘月鸣</span>
        <span style="margin-right: 20px;">密码：135</span>
        <span>学号：202406024135</span>
      </div>
    </el-form>

    <div class="copyright">
      <p>Copyright @2021 - 2024 neutech.com All Rights Reserved. 睿道技术 版权所有</p>
      <p>ICP备案号：辽ICP备20XXXXXXXXXX号-X</p>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { User, Lock, View } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getCaptcha, managerLogin } from '@/utils/user.js'

const router = useRouter()
const loginFormRef = ref(null)

const loginForm = reactive({
  name: '',
  password: '',
  code: ''
})

const captchaBase64 = ref('')
const captcha = () => {
  getCaptcha().then((resp) => {
    captchaBase64.value = resp;
  }).catch(() => {
    ElMessage.error('验证码加载失败，请确认后端已启动（端口 8080）')
  })
}

onMounted(() => {
  captcha()
})

const rules = reactive({
  name: [
    { required: true, message: '用户名不能为空', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '密码不能为空', trigger: 'blur' },
    { min: 3, max: 5, message: '请输入3-5位的密码', trigger: 'blur' }
  ],
  code: [
    { required: true, message: '验证码不能为空', trigger: 'blur' }
  ]
})

const onSubmit = async (formRef) => {
  if (!formRef) {
    return
  }
  await formRef.validate((valid, fields) => {
    if (valid) {
      console.log('表单格式校验通过，正在提交登录请求…')

      managerLogin({ ...loginForm }).then((res) => {
        if (res.restState == 1) {
          console.log('校验成功！', { res: res.msg, name: res.name, id: res.id, restState: res.restState })
          ElMessage({
            message: res.msg,
            type: 'success'
          })

          window.sessionStorage.setItem('userName', res.name || loginForm.name)
          router.push({ name: 'main' })
        } else {
          console.warn('校验失败：' + res.msg, { res: res.msg, restState: res.restState })
          ElMessage({
            message: res.msg,
            type: 'warning'
          })
          
          captcha()
          loginForm.code = ''
        }
      }).catch((err) => {
       
        ElMessage.error('登录请求失败：' + err)
      })
    } else {
      console.log('表单校验失败！', fields)
    }
  })
}

const goRegister = () => {
  router.push('/register')
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  width: 100%;
  background-color: #283443;
}

.login-form {
  position: relative;
  width: 520px;
  padding: 160px 35px 0;
  margin: 0 auto;
}

.title-container {
  font-size: 26px;
  margin: 0px auto 40px auto;
  text-align: center;
  color: #FFFFFF;
  font-weight: 700;
}

.codeImg {
  width: 33%;
  height: 42px;
  vertical-align: middle;
  cursor: pointer;
  margin-left: 6px;
  background-color: #FFFFFF;
  border-radius: 4px;
}

:deep(.button-item .el-form-item__content) {
  justify-content: center;
}

.tips {
  font-size: 14px;
  color: #FFFFFF;
  margin-bottom: 10px;
  text-align: center;
}

.copyright {
  width: 100%;
  position: absolute;
  bottom: 20px;
  left: 0;
  font-size: 12px;
  color: #CCCCCC;
  text-align: center;
}

.el-form-item {
  margin-bottom: 22px;
}
</style>
