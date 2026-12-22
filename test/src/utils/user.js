import { get, post } from './axios.js'


export const getCaptcha = (data) => get(`/manager/captcha?t=${new Date().getTime()}`, data)


export const managerLogin = (data) => post('/manager/managerLogin', data)

export const managerRegister = (data) => post('/manager/register', data)
