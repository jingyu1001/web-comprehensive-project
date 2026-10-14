import { get, post } from './axios.js'

// 路径中的 user 已按讲义统一改为 manager
export const getCaptcha = (data) => get(`/manager/captcha?t=${new Date().getTime()}`, data)

// 【新增】登录验证：交由 ManagerController 处理
export const managerLogin = (data) => post('/manager/managerLogin', data)
