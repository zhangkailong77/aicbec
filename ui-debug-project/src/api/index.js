import axios from './axios.js'

// 导出 axios 实例
export { default as axios } from './axios.js'

// 导出常用的 HTTP 方法
export const api = {
  // GET 请求
  get: (url, params, config = {}) => {
    return axios.get(url, { params, ...config })
  },
  
  // POST 请求
  post: (url, data, config = {}) => {
    return axios.post(url, data, config)
  },
  
  // PUT 请求
  put: (url, data, config = {}) => {
    return axios.put(url, data, config)
  },
  
  // DELETE 请求
  delete: (url, config = {}) => {
    return axios.delete(url, config)
  },
  
  // PATCH 请求
  patch: (url, data, config = {}) => {
    return axios.patch(url, data, config)
  },
}

// 导出默认的 api 对象
export default api 