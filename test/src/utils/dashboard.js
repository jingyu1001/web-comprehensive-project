import { get } from './axios.js'

/** 看板顶部统计卡：用户数 / 充电收入 / 电站数 / 电桩数 */
export const getDashboardSummary = () => get('/dashboard/summary')

/** 销售业绩：按充电站统计 */
export const getDashboardPerformance = () => get('/dashboard/performance')

/** 电桩利用率：按小时统计 */
export const getDashboardUsage = () => get('/dashboard/usage')

/** 每日订单与收入趋势：最近有订单的 7 天 */
export const getDashboardDaily = () => get('/dashboard/daily')
