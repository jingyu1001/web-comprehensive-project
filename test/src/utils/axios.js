import axios from 'axios'

axios.defaults.baseURL = "http://localhost:8088"

export function get(url, params) {
  return new Promise((resolve, reject) => {
    axios.get(url, { params: params }).then((res) => {
      resolve(res.data);
    }).catch((err) => {
      // err.data 在网络错误时是 undefined，会导致错误原因丢失；
      // 这里回退到 err.response?.data / err.message，保证失败可诊断
      reject(err.data ?? err.response?.data ?? err.message ?? err)
    })
  })
}

// 【新增】post 方法
export function post(url, data) {
  return new Promise((resolve, reject) => {
    axios.post(url, data).then((res) => {
      resolve(res.data);
    }).catch((err) => {
      reject(err.data ?? err.response?.data ?? err.message ?? err)
    })
  })
}
