import { get } from './axios'

export const getYearlyStats = () => get('/chart/yearly')
export const getHourlyUsage = () => get('/chart/hourly')
