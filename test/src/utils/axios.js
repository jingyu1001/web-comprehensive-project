import axios from 'axios'

axios.defaults.baseURL = "http://localhost:8088"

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
