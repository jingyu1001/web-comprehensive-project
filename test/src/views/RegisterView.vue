<template>
  <div class="login-container">
    <el-form
      ref="registerFormRef"
      :model="registerForm"
      :rules="rules"
      label-width="100px"
      label-position="left"
      class="login-form"
    >
      <div class="title-container">
        东软电动汽车充电桩管理平台
      </div>

      <el-form-item label="用户名" prop="name">
        <el-input v-model="registerForm.name" :prefix-icon="User" placeholder="输入注册用户名" />
      </el-form-item>

      <el-form-item label="密  码" prop="password">
        <el-input v-model="registerForm.password" type="password" show-password :prefix-icon="Lock" placeholder="输入注册密码" />
      </el-form-item>

      <el-form-item label="确认密码" prop="confirmPassword">
        <el-input v-model="registerForm.confirmPassword" type="password" show-password :prefix-icon="Lock" placeholder="再次输入密码" />
      </el-form-item>

      <el-form-item label-width="0" class="button-item">
        <el-button type="primary" @click="onRegister(registerFormRef)">注册</el-button>
        <el-button @click="goLogin">返回登录</el-button>
      </el-form-item>

      <div class="tips">
        <span>已有账号？点击「返回登录」去登录</span>
      </div>
    </el-form>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { User, Lock } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { managerRegister } from '@/utils/user.js'

const router = useRouter()
const registerFormRef = ref(null)

const registerForm = reactive({
  name: '',
  password: '',
  confirmPassword: ''
})

const rules = reactive({
  name: [
    { required: true, message: '用户名不能为空', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '密码不能为空', trigger: 'blur' },
    { min: 3, max: 5, message: '请输入3-5位的密码', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '确认密码不能为空', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== registerForm.password) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
})

const onRegister = async (formRef) => {
  if (!formRef) {
    return
  }
  await formRef.validate((valid) => {
    if (!valid) {
      return
    }
    managerRegister({ name: registerForm.name.trim(), password: registerForm.password.trim() }).then((res) => {
      if (res.restState == 1) {
        ElMessage({ message: res.msg || '注册成功，请登录', type: 'success' })
        router.push('/')
      } else {
        ElMessage({ message: res.msg || '注册失败', type: 'warning' })
      }
    }).catch((err) => {
      ElMessage.error('注册请求失败：' + err)
    })
  })
}

const goLogin = () => {
  router.push('/')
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
  padding: 140px 35px 0;
  margin: 0 auto;
}

.title-container {
  font-size: 26px;
  margin: 0px auto 40px auto;
  text-align: center;
  color: #FFFFFF;
  font-weight: 700;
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
</style>
