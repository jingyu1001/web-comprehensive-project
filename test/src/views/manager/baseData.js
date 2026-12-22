import * as echarts from 'echarts'

/**
 * 图表样式集中在这里，数据全部由接口传入（/dashboard/performance、/dashboard/usage），
 * 前端不再内置任何模拟数据。
 */

const verticalGradient = (from, to) =>
  new echarts.graphic.LinearGradient(0, 0, 0, 1, [
    { offset: 0, color: from },
    { offset: 1, color: to }
  ])

const axisLineStyle = { lineStyle: { color: '#cdd5e2' } }
const axisLabelStyle = { textStyle: { color: '#666666' } }

/** 销售业绩：按充电站统计订单数、桩数、收入与收入占比 */
export function buildPerformanceOption(data = {}) {
  const stations = data.stations || []
  const orders = data.orders || []
  const piles = data.piles || []
  const revenue = data.revenue || []
  const revenueShare = data.revenueShare || []

  return {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'shadow' }
    },
    grid: {
      left: '1%',
      right: '6%',
      bottom: '4%',
      top: '22%',
      containLabel: true
    },
    legend: {
      data: ['充电订单数', '充电桩数', '充电收入(元)', '收入占比'],
      left: '0%',
      top: '2%',
      textStyle: { color: '#666666' },
      itemWidth: 15,
      itemHeight: 10,
      itemGap: 20
    },
    xAxis: {
      type: 'category',
      data: stations,
      axisLine: axisLineStyle,
      axisLabel: {
        ...axisLabelStyle,
        interval: 0,
        // 站点名普遍是「品牌+（站点名)」，横轴只显示括号里的站点名，避免标签挤压
        formatter: (value) => {
          const text = String(value)
          const matched = text.match(/[（(]([^（）()]*)[）)]\s*$/)
          const short = matched && matched[1] ? matched[1] : text
          return short.length > 10 ? short.slice(0, 10) + '…' : short
        }
      }
    },
    yAxis: [
      {
        type: 'value',
        name: '数量',
        minInterval: 1,
        nameTextStyle: { color: '#666666' },
        axisLine: { show: false },
        splitLine: { show: false },
        axisLabel: axisLabelStyle
      },
      {
        type: 'value',
        name: '收入(元)',
        nameTextStyle: { color: '#666666' },
        position: 'right',
        axisLine: { show: false },
        splitLine: { show: false },
        axisLabel: axisLabelStyle
      },
      {
        type: 'value',
        name: '占比(%)',
        nameTextStyle: { color: '#666666' },
        position: 'right',
        offset: 55,
        axisLine: { show: false },
        splitLine: { show: false },
        axisLabel: { ...axisLabelStyle, formatter: '{value} %' }
      }
    ],
    series: [
      {
        name: '充电订单数',
        type: 'bar',
        barWidth: '12px',
        itemStyle: { color: verticalGradient('#29acff', '#4bdfff'), barBorderRadius: 6 },
        data: orders
      },
      {
        name: '充电桩数',
        type: 'bar',
        barWidth: '12px',
        itemStyle: { color: verticalGradient('#3d93f2', '#5dc1fd'), barBorderRadius: 6 },
        data: piles
      },
      {
        name: '充电收入(元)',
        type: 'line',
        yAxisIndex: 1,
        symbol: 'circle',
        symbolSize: 8,
        itemStyle: { color: '#01c871' },
        lineStyle: { color: '#01c871' },
        data: revenue
      },
      {
        name: '收入占比',
        type: 'line',
        yAxisIndex: 2,
        symbol: 'circle',
        symbolSize: 8,
        itemStyle: {
          color: '#ffa43a',
          borderColor: 'rgba(255, 234, 0, 0.5)',
          borderWidth: 5
        },
        lineStyle: { color: '#ffa43a' },
        data: revenueShare
      }
    ]
  }
}

/** 电桩利用率：按小时统计订单数与利用率 */
export function buildUsageOption(data = {}) {
  return {
    tooltip: { trigger: 'axis' },
    grid: {
      left: '2%',
      right: '5%',
      top: '16%',
      bottom: '8%',
      containLabel: true
    },
    legend: {
      data: ['充电订单数', '电桩利用率'],
      top: 0,
      left: '2%',
      textStyle: { color: '#666666' }
    },
    xAxis: [
      {
        type: 'category',
        data: data.hours || [],
        axisLine: { lineStyle: { color: '#ddd' } },
        axisTick: { show: false },
        axisLabel: { interval: 0, textStyle: { color: '#333' }, margin: 15 }
      }
    ],
    yAxis: [
      {
        type: 'value',
        name: '订单数',
        nameTextStyle: { color: '#333' },
        axisTick: { show: false },
        axisLine: { show: false },
        axisLabel: { textStyle: { color: '#333' } },
        splitLine: { lineStyle: { color: '#dadada' } }
      },
      {
        type: 'value',
        name: '利用率(%)',
        nameTextStyle: { color: '#333' },
        position: 'right',
        axisTick: { show: false },
        axisLine: { show: false },
        axisLabel: { textStyle: { color: '#333' }, formatter: '{value} %' },
        splitLine: { show: false }
      }
    ],
    series: [
      {
        name: '充电订单数',
        type: 'bar',
        barWidth: '10px',
        itemStyle: { color: verticalGradient('#29acff', '#4bdfff'), barBorderRadius: 4 },
        data: data.orders || []
      },
      {
        name: '电桩利用率',
        type: 'line',
        yAxisIndex: 1,
        smooth: true,
        symbol: 'circle',
        symbolSize: 6,
        lineStyle: { color: '#3CC69B' },
        itemStyle: { color: '#90e4ca', borderColor: '#3CC69B' },
        areaStyle: {
          color: verticalGradient('#49d2a7e3', '#ddece8ed')
        },
        data: data.rates || []
      }
    ]
  }
}

/** 作业：测试折线图 —— 充电站1 / 充电站2 两条折线 + 本人 effectScatter 散点 */
export const MY_NAME = '刘月鸣'

export function buildTestLineOption(myName = MY_NAME) {
  const mine = `这是我：${myName}`
  return {
    color: ['#5470c6', '#b5d63e', '#34495e'],
    tooltip: { trigger: 'axis' },
    legend: {
      data: ['充电站1', '充电站2', mine],
      top: 0,
      left: '1%',
      textStyle: { color: '#666666' }
    },
    grid: {
      left: '3%',
      right: '5%',
      top: '16%',
      bottom: '8%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
      axisLine: { lineStyle: { color: '#dddddd' } },
      axisTick: { show: false },
      axisLabel: { color: '#666666' }
    },
    yAxis: {
      type: 'value',
      min: 0,
      max: 400,
      interval: 100,
      axisLine: { show: false },
      axisTick: { show: false },
      axisLabel: { color: '#666666' },
      splitLine: { lineStyle: { color: '#eeeeee' } }
    },
    series: [
      {
        name: '充电站1',
        type: 'line',
        symbol: 'circle',
        symbolSize: 6,
        lineStyle: { color: '#5470c6', width: 2 },
        itemStyle: { color: '#5470c6' },
        data: [150, 224, 224, 224, 137, 150, 250]
      },
      {
        name: '充电站2',
        type: 'line',
        symbol: 'circle',
        symbolSize: 6,
        lineStyle: { color: '#b5d63e', width: 2 },
        itemStyle: { color: '#b5d63e' },
        data: [240, 240, 324, 120, 100, 137, 354]
      },
      {
        name: mine,
        type: 'effectScatter',
        symbolSize: 12,
        rippleEffect: { brushType: 'stroke', scale: 3.2 },
        itemStyle: { color: '#34495e' },
        z: 10,
        data: [300, 200, 354, 150, 150, 160, 150]
      }
    ]
  }
}

/** 作业：测试饼图 —— 5 块环形饼图，中心显示本人名字 */
export function buildTestPieOption(myName = MY_NAME) {
  const mine = `这是我：${myName}`
  return {
    color: ['#5470c6', '#b5d63e', '#34495e', '#ff9f43', '#33cde5'],
    tooltip: { trigger: 'item' },
    legend: {
      data: ['充电站1', '充电站2', '充电站3', '充电站4', mine],
      top: 0,
      left: 'center',
      textStyle: { color: '#666666' }
    },
    title: {
      text: mine,
      left: 'center',
      top: 'center',
      textStyle: { color: '#1f2d3d', fontSize: 26, fontWeight: 'bold' }
    },
    series: [
      {
        name: '充电站收入',
        type: 'pie',
        radius: ['43%', '70%'],
        center: ['50%', '56%'],
        avoidLabelOverlap: false,
        label: { show: false },
        labelLine: { show: false },
        data: [
          { value: 400, name: '充电站1' },
          { value: 320, name: '充电站2' },
          { value: 330, name: '充电站3' },
          { value: 250, name: '充电站4' },
          { value: 300, name: mine }
        ]
      }
    ]
  }
}
