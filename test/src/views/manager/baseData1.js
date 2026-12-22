import * as echarts from "echarts";

export const getOption1 = (serverData) => {
  //从后端提取数据
  const { stationCounts = [], pileCounts = [], incomes = [], growthRates = [] } = serverData || {};
  
  return {
    tooltip: { trigger: "item", axisPointer: { type: "shadow" } },
    grid: { left: "1%", right: "18%", bottom: "4%", top: "20%", containLabel: true },
    legend: {
      data: ["充电站数", "充电桩数", "充电收入(万)", "收入增长"],
      left: "0%", top: "2%",
      textStyle: { color: "#666666" },
      itemWidth: 15, itemHeight: 10, itemGap: 25,
    },
    xAxis: {
      type: "category",
      data: [ "2018", "2019", "2020", "2021", "2022","2023","2024", "2025" ],
      axisLine: { lineStyle: { color: "#cdd5e2" } },
      axisLabel: { textStyle: { color: "#666666" } },
    },
    yAxis: [
      {
        type: "value",
        axisLine: { show: false, lineStyle: { color: "#cdd5e2" } },
        splitLine: { show: false },
        axisLabel: { textStyle: { color: "#666666" } },
      },
      {
        type: "value", name: "百分比", nameTextStyle: { color: "#666666" },
        position: "right",
        axisLine: { lineStyle: { color: "#cdd5e2" } },
        splitLine: { show: false },
        axisLabel: { show: true, formatter: "{value} %", textStyle: { color: "#666666" } },
      },
    ],
    series: [
      {
        name: "充电站数", type: "bar", barWidth: "12px",
        itemStyle: {
          normal: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: "#29acff" },
              { offset: 1, color: "#4bdfff" }
            ]),
            barBorderRadius: 6,
          },
        },
        data: stationCounts,  //充电站数量
      },
      {
        name: "充电桩数", type: "bar", barWidth: "12px",
        itemStyle: {
          normal: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: "#3d93f2" },
              { offset: 1, color: "#5dc1fd" }
            ]),
            barBorderRadius: 6,
          },
        },
        data: pileCounts,  //充电桩数量
      },
      {
        name: "充电收入(万)", type: "bar", barWidth: "12px",
        itemStyle: {
          normal: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: "#01c871" },
              { offset: 1, color: "#55f49c" }
            ]),
            barBorderRadius: 6,
          },
        },
        data: incomes,  //充电收入
      },
      {
        name: "收入增长", type: "line", yAxisIndex: 1, smooth: false,
        symbol: "circle", symbolSize: 8,
        itemStyle: { normal: { color: "#ffa43a", borderColor: "rgba(255, 234, 0, 0.5)", borderWidth: 5 } },
        lineStyle: { color: "#ffa43a" },
        data: growthRates,  //收入增长
      },
    ],
  };
};

//旧的option2
export const getOption2 = (serverData) => {
  const { usageRates = [] } = serverData || {};
  
  return {
    tooltip: { trigger: "axis" },
    grid: { left: "2%", right: "15%", top: "10%", bottom: "10%" },
    xAxis: [{
      type: "category",
      data: [
        "00:00",
        "02:00",
        "04:00",
        "06:00",
        "08:00",
        "10:00",
        "12:00",
        "14:00",
        "16:00",
        "18:00",
        "20:00",
        "22:00",
        "24:00",
      ],
      axisLine: { lineStyle: { color: "#ddd" } },
      axisTick: { show: false },
      axisLabel: { interval: 0, textStyle: { color: "#333" }, margin: 15 },
    }],
    yAxis: [{
      type: "value",
      axisTick: { show: false },
      axisLine: { show: false },
      axisLabel: { textStyle: { color: "#333" } },
      splitLine: { lineStyle: { color: "#dadada" } },
    }],
    series: [{
      name: "使用率统计", type: "line",
      data: usageRates,  //使用率
      symbolSize: 6, symbol: "circle",
      lineStyle: { color: "#3CC69B" },
      itemStyle: { normal: { color: "#90e4ca", borderColor: "#3CC69B" } },
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: "#49d2a7e3" },
          { offset: 0.6, color: "#9be8d0ed" },
          { offset: 1, color: "#ddece8ed" }
        ]),
      },
    }],
  };
};