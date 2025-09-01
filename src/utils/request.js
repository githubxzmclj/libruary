import axios from 'axios'

// 创建axios实例
const request = axios.create({
  // 开发环境中，Spring Boot后端运行在8080端口
  // 在生产环境中，这个基础URL会被自动省略，因为前端和后端在同一个服务器上
  baseURL: process.env.NODE_ENV === 'development' ? 'http://localhost:8080' : '',
  timeout: 10000, // 请求超时时间
  headers: {
    'Content-Type': 'application/json;charset=UTF-8'
  }
})

// 请求拦截器
request.interceptors.request.use(
  config => {
    // 在发送请求之前做些什么
    // 例如：添加token到请求头
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = token
    }
    return config
  },
  error => {
    // 对请求错误做些什么
    return Promise.reject(error)
  }
)

// 响应拦截器
request.interceptors.response.use(
  response => {
    // 对响应数据做点什么
    return response
  },
  error => {
    // 对响应错误做点什么
    console.error('请求错误:', error)
    return Promise.reject(error)
  }
)

export default request