import {get} from './axios.js'

export const getCaptcha =(data)=>get('/user/captcha?t=new Date().getTime().toString()',data)
