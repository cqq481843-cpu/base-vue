import axios, { AxiosInstance, AxiosRequestConfig, AxiosError } from 'axios'
import { ElMessage } from 'element-plus'
import { tokenStorage } from './storage'
import router from '@/router'
import type { ApiResponse } from '@/types'

const baseURL = import.meta.env.VITE_API_BASE_URL || '/api'

const instance: AxiosInstance = axios.create({
  baseURL,
  timeout: 15000,
  headers: {
    'Content-Type': 'application/json;charset=UTF-8',
  },
})

instance.interceptors.request.use(
  (config) => {
    const token = tokenStorage.getToken()
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    return config
  },
  (error: AxiosError) => {
    return Promise.reject(error)
  }
)

instance.interceptors.response.use(
  (response) => {
    const res = response.data as ApiResponse

    if (res.code !== 200) {
      ElMessage.error(res.msg || '请求失败')
      return Promise.reject(new Error(res.msg || '请求失败'))
    }

    return res
  },
  (error: AxiosError<ApiResponse>) => {
    const res = error.response?.data

    if (error.response?.status === 401) {
      tokenStorage.removeToken()
      router.push('/login')
      ElMessage.warning('登录已过期，请重新登录')
      return Promise.reject(error)
    }

    if (error.response?.status === 403) {
      ElMessage.error('无权限访问')
      return Promise.reject(error)
    }

    if (error.response?.status === 500) {
      ElMessage.error('服务器错误')
      return Promise.reject(error)
    }

    if (error.code === 'ECONNABORTED') {
      ElMessage.error('请求超时')
      return Promise.reject(error)
    }

    if (!error.response) {
      ElMessage.error('网络连接失败，请检查网络')
      return Promise.reject(error)
    }

    ElMessage.error(res?.msg || '请求失败')
    return Promise.reject(error)
  }
)

export default instance

export function request<T = any>(config: AxiosRequestConfig): Promise<T> {
  return instance.request(config).then((res) => res.data)
}
