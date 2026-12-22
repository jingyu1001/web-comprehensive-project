<template>
  <el-container class="layout-container">
    <el-header height="50px">
      <div class="left-icon">
        <img src="../assets/logo.png" class="title-logo" alt="logo" />
        <span class="title-text">东软电动汽车充电桩管理平台</span>
        <el-icon v-show="!isCollapse" class="hamburger" :size="20" @click="menuWidthChange">
          <Fold />
        </el-icon>
        <el-icon v-show="isCollapse" class="hamburger" :size="20" @click="menuWidthChange">
          <Expand />
        </el-icon>
      </div>

      <div class="right-menu">
        <el-dropdown class="right-menu-item">
          <span class="el-dropdown-link">{{ loginName }}</span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item divided @click="logout">退出</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </el-header>

    <el-container class="body-container">
      <el-aside :width="menuWidth" class="layout-aside">
        <el-menu
          active-text-color="#ffd04b"
          background-color="#545c64"
          text-color="#fff"
          class="layout-menu"
          :collapse="isCollapse"
          :collapse-transition="false"
          :default-active="onRouters"
          :default-openeds="['1', '2']"
          @select="menuSelect"
        >
          <el-menu-item index="/main">
            <el-icon><HomeFilled /></el-icon>
            <span>首页</span>
          </el-menu-item>

          <el-sub-menu index="1">
            <template #title>
              <el-icon><Location /></el-icon>
              <span>充电站管理</span>
            </template>
            <el-menu-item index="/stationIndex">充电站查询</el-menu-item>
            <el-menu-item index="/stationAdd">增加充电站</el-menu-item>
          </el-sub-menu>

          <el-sub-menu index="2">
            <template #title>
              <el-icon><Document /></el-icon>
              <span>充电桩管理</span>
            </template>
            <el-menu-item :index="stationPile">充电桩查询</el-menu-item>
            <el-menu-item :index="PileAdd">增加充电桩</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-aside>

      <el-main class="layout-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Document, Expand, Fold, HomeFilled, Location } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()

const loginName = ref('')
const isCollapse = ref(false)
const menuWidth = ref('200px')

const stationPile=computed(()=>{
  if(!route.params.id)return "/pileIndex/1";
  return "/pileIndex/"+route.params.id;
})

const PileAdd=computed(()=>{
  if(!route.params.id)return "/pileAdd/1";
  return "/pileAdd/"+route.params.id;
})

onMounted(() => {
  const userName = window.sessionStorage.getItem('userName')
  if (userName) {
    loginName.value = userName
  } else {
    router.replace('/')
  }
})

const logout = () => {
  window.sessionStorage.removeItem('userName')
  router.replace('/')
}

const menuSelect = (index) => {
  router.push(index)
}

const menuWidthChange = () => {
  isCollapse.value = !isCollapse.value
  menuWidth.value = isCollapse.value ? '64px' : '200px'
}

const onRouters = computed(() => route.path || '/main')
</script>

<style scoped>
.layout-container {
  height: 100vh;
}

.body-container {
  height: calc(100vh - 50px);
}

.el-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  background-color: #304156;
  color: #bfcbd9;
}

.left-icon {
  display: flex;
  align-items: center;
  min-width: 0;
  line-height: 46px;
}

.title-logo {
  width: 20px;
  height: 20px;
  vertical-align: middle;
}

.title-text {
  margin-left: 10px;
  color: #ffffff;
  font-size: 15px;
  white-space: nowrap;
}

.hamburger {
  display: inline-block;
  margin-left: 30px;
  vertical-align: middle;
  cursor: pointer;
}

.right-menu {
  height: 100%;
  line-height: 50px;
  margin-right: 10px;
}

.right-menu-item {
  display: inline-block;
  vertical-align: middle;
}

.el-dropdown-link {
  display: flex;
  align-items: center;
  color: #bfcbd9;
  cursor: pointer;
}

.layout-aside {
  overflow-x: hidden;
  background-color: #889aaa;
  transition: width 0.28s;
}

.layout-menu {
  height: 100%;
  border-right: none;
}

.layout-main {
  padding: 0;
  background-color: #ffffff;
}
</style>
