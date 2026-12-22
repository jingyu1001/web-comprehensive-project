import axios from 'axios'

// 后端地址统一走配置，默认 http://localhost:8080，可用 .env 里的 VUE_APP_BASE_URL 覆盖
axios.defaults.baseURL = process.env.VUE_APP_BASE_URL || 'http://localhost:8080'

export function get(url, params) {
  return new Promise((resolve, reject) => {
    axios.get(url, { params: params }).then((res) => {
      resolve(res.data);
    }).catch((err) => {

      reject(err.data ?? err.response?.data ?? err.message ?? err)
    })
  })
}


export function post(url, data) {
  return new Promise((resolve, reject) => {
    axios.post(url, data).then((res) => {
      resolve(res.data);
    }).catch((err) => {
      reject(err.data ?? err.response?.data ?? err.message ?? err)
    })
  })
}
