import axios from 'axios'
axios.defaults.baseURL="http://localhost:8080"

export function get(url,params){
	return new Promise((resolve,reject)=>{
		axios.get(url,{params:params}).then((res)=>{
			resolve(res.data);
		})
		.catch((err)=>{
			reject(err.data);
		})
	})
}