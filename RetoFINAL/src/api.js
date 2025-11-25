import axios from 'axios'
import { getToken, logout } from './utils/auth'

const baseURL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080'
const instance = axios.create({ baseURL, timeout: 10000 })

instance.interceptors.request.use(config=>{
  const token = getToken()
  if(token) config.headers.Authorization = `Bearer ${token}`
  return config
})

instance.interceptors.response.use(
  r=>r,
  e=>{
    if(e.response && e.response.status === 401){
      logout()
      window.location.href = '/login'
    }
    return Promise.reject(e)
  }
)

export default instance
