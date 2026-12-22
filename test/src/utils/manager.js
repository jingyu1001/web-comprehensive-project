import { get,post } from './axios.js'

//获得充电站分页信息
export const getStationPageList = (pageNumber, pageSize, searchDate) =>
  get('/station/getStationPageList', { pageNumber, pageSize, searchDate })
//根据Id查询电站信息
export const getStationone = (id) =>
  get('/station/getStationone', { id})
//追加一条充电站信息
export const addStationone = (date) =>
  post('/station/addStationone', date)
//删除一条充电站信息
export const delStationone = (id) =>
  get('/station/delStationone', {id})
//追加多条充电站信息
export const delStationMany = (ids) =>
  post('/station/delStationMany', ids)
//修改一条充电站信息
export const updateStationone = (data) =>
  post('/station/updateStationone', data)
//根据stationId查询充电站下的充电桩数据
export const getpileList=(stationId)=>get('/pile/queryPileByStationId',{stationId})
//根据stationId增加一个充电桩
export const addPileOne=(stationId,code)=>get('/pile/addPileOne',{stationId,code})
//删除一个充电桩
export const delPileOne=(id)=>get('/pile/delPileOne',{id})
//批量删除充电桩
export const delPileMany=(ids)=>post('/pile/delPileMany',ids)
//根据id查询一个充电桩
export const getPileOne=(id)=>get('/pile/getPileOne',{id})
//修改一个充电桩
export const updatePileOne=(data)=>post('/pile/updatePileOne',data)
