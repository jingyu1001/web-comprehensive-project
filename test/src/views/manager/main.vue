<template>
  <div class="manager-main" v-loading="loading" element-loading-text="看板数据加载中…">
    <!-- 上半部分：数据汇总 -->
    <div v-if="cards.length" class="achievement-box">
      <el-card v-for="item in cards" :key="item.key" class="box-card" shadow="never">
        <template #header>
          <div class="card-header">
            <span>{{ item.label }}</span>
            <el-tag v-if="item.period" :type="Number(item.value) > 0 ? 'success' : ''">{{ item.period }}</el-tag>
          </div>
        </template>
        <div class="card-body">
          <div class="one">
            <div>
              <count-to
                :start-val="0"
                :end-val="Number(item.value) || 0"
                :decimals="decimalsOf(item.value)"
                :duration="2000"
                class="selfStyleNo"
              ></count-to>
            </div>
            <img :src="iconOf(item.key)" alt="" width="50" height="50" />
          </div>
          <div class="two">
            <span>总{{ item.label }}</span>
            <div class="total">
              <count-to
                :start-val="0"
                :end-val="Number(item.total) || 0"
                :decimals="decimalsOf(item.total)"
                :duration="3000"
                class="selfStyleNo"
              />
            </div>
          </div>
        </div>
      </el-card>
    </div>
    <el-empty v-else-if="!loading" description="暂无统计数据" />

    <!-- 下半部分：数据图表 -->
    <div class="box-card" shadow="never">
      <el-card>
        <el-tabs v-model="activeName" class="demo-tabs" style="margin-top: -10px" @tab-change="handleTabChange">
          <el-tab-pane name="first">
            <template #label>
              <span class="custom-tabs-label">
                <span style="font-size: 16px">销售业绩</span>
              </span>
            </template>
            <div id="development-map2" class="development"></div>
          </el-tab-pane>
          <el-tab-pane name="second">
            <template #label>
              <span class="custom-tabs-label">
                <span style="font-size: 16px">电桩利用率</span>
              </span>
            </template>
            <div id="development-map" class="development"></div>
          </el-tab-pane>
          <el-tab-pane name="third">
            <template #label>
              <span class="custom-tabs-label">
                <span style="font-size: 16px">测试折线图</span>
              </span>
            </template>
            <div id="development-map3" class="development"></div>
          </el-tab-pane>
          <el-tab-pane name="fourth">
            <template #label>
              <span class="custom-tabs-label">
                <span style="font-size: 16px">测试饼图</span>
              </span>
            </template>
            <div id="development-map4" class="development"></div>
          </el-tab-pane>
        </el-tabs>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { nextTick, onBeforeUnmount, onMounted, ref } from 'vue'
import { CountTo } from 'vue3-count-to'
import * as echarts from 'echarts'
import { ElMessage } from 'element-plus'

import actived from './images/actived.png'
import ok from './images/ok.png'
import overUser from './images/overUser.png'
import upload from './images/upload.png'
import {
  buildPerformanceOption,
  buildUsageOption,
  buildDailyTrendOption,
  buildStationRevenuePieOption
} from './baseData'
import {
  getDashboardSummary,
  getDashboardPerformance,
  getDashboardUsage,
  getDashboardDaily
} from '@/utils/dashboard'

// 只是图标与后端返回的 key 的对应关系，不是业务数据
const CARD_ICONS = {
  user: actived,
  revenue: ok,
  station: overUser,
  pile: upload
}

const loading = ref(true)
const cards = ref([])
const activeName = ref('first')

let chart1 = null // 电桩利用率
let chart2 = null // 销售业绩
let chart3 = null // 每日订单与收入趋势
let chart4 = null // 各站收入占比

const iconOf = (key) => CARD_ICONS[key] || actived
const decimalsOf = (value) => (Number.isInteger(Number(value)) ? 0 : 2)

const handleResize = () => {
  setTimeout(() => {
    chart1 && chart1.resize()
    chart2 && chart2.resize()
    chart3 && chart3.resize()
    chart4 && chart4.resize()
  }, 200)
}

// 隐藏 tab 里的图表初始化时尺寸为 0，切换后需要重新计算
const handleTabChange = () => {
  nextTick(() => {
    setTimeout(() => {
      chart1 && chart1.resize()
      chart2 && chart2.resize()
      chart3 && chart3.resize()
      chart4 && chart4.resize()
    }, 100)
  })
}

const initCharts = (performance, usage, daily) => {
  chart1 = echarts.init(document.getElementById('development-map'))
  chart2 = echarts.init(document.getElementById('development-map2'))
  chart3 = echarts.init(document.getElementById('development-map3'))
  chart4 = echarts.init(document.getElementById('development-map4'))
  chart1.setOption(buildUsageOption(usage || {}))
  chart2.setOption(buildPerformanceOption(performance || {}))
  chart3.setOption(buildDailyTrendOption(daily || {}))
  chart4.setOption(buildStationRevenuePieOption(performance || {}))
  window.addEventListener('resize', handleResize)
}

const loadDashboard = async () => {
  loading.value = true
  try {
    const [summary, performance, usage, daily] = await Promise.all([
      getDashboardSummary(),
      getDashboardPerformance(),
      getDashboardUsage(),
      getDashboardDaily()
    ])
    cards.value = Array.isArray(summary) ? summary : []
    await nextTick()
    initCharts(performance || {}, usage || {}, daily || {})
  } catch (e) {
    ElMessage.error('看板数据加载失败：' + e)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadDashboard()
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', handleResize)
  chart1 && chart1.dispose()
  chart2 && chart2.dispose()
  chart3 && chart3.dispose()
  chart4 && chart4.dispose()
  chart1 = null
  chart2 = null
  chart3 = null
  chart4 = null
})
</script>

<style scoped>
.manager-main {
  min-height: 480px;
}

.achievement-box {
  display: flex;
  padding: 0px 0px 15px 5px;
}

.card-header {
  display: flex;
  height: 0px;
  font-size: 13px;
  justify-content: space-between;
  align-items: center;
}

.card-header a {
  color: #d93026;
}

.box-card {
  width: 100%;
  margin-right: 5px;
  padding: 0 5px;
}

.one {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 0px;
}

.one div {
  flex-grow: 1;
  font-size: 23px;
}

.one span {
  color: #000000d9;
  font-size: 16px;
  font-variant: tabular-nums;
  line-height: 1.5715;
}

.selfStyleNo {
  font-size: 23px;
}

.two {
  display: flex;
  justify-content: space-between;
  margin-top: 20px;
}

.two span {
  font-size: 14px;
  flex-grow: 1;
}

.development {
  width: 100%;
  height: 390px;
}
</style>
