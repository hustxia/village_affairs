import axios from 'axios'
import { ElMessage } from 'element-plus'

const service = axios.create({
  baseURL: import.meta.env.VITE_APP_BASE_API,
  timeout: 15000
})

// 演示会话自愈：token 失效/被互踢时自动重新签发，避免页面空数据
let reSigning = null
function reSignSession() {
  if (reSigning) return reSigning
  reSigning = (async () => {
    const base = import.meta.env.VITE_APP_BASE_API || ''
    const res = await fetch(base + '/auth/demo-login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: '{}'
    })
    const json = await res.json()
    if (json.code === 200 && json.data && json.data.token) {
      localStorage.setItem('token', json.data.token)
      localStorage.setItem('username', json.data.username || 'admin')
      localStorage.setItem('perms', JSON.stringify(json.data.perms || ['*:*:*']))
      return json.data.token
    }
    throw new Error('re-sign failed')
  })().finally(() => { reSigning = null })
  return reSigning
}

service.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  error => Promise.reject(error)
)

service.interceptors.response.use(
  response => {
    if (response.config.responseType === 'blob') {
      return response
    }
    const res = response.data
    if (res.code !== 0 && res.code !== 200) {
      ElMessage({ message: res.msg || '请求失败', type: 'error', duration: 5000 })
      return Promise.reject(new Error(res.msg || '请求失败'))
    }
    return res
  },
  async error => {
    const resp = error.response
    if (resp && resp.status === 401) {
      const cfg = error.config
      // 4011=被互踢 / 401=token 失效：自动重签一次并重放原请求，最多一次防死循环
      if (cfg && !cfg.__reSigned) {
        try {
          await reSignSession()
          cfg.__reSigned = true
          cfg.headers['Authorization'] = 'Bearer ' + localStorage.getItem('token')
          return service(cfg)
        } catch (e) {
          localStorage.removeItem('token')
          return Promise.reject(e)
        }
      }
      localStorage.removeItem('token')
      return Promise.reject(new Error('会话已失效，请刷新页面'))
    }
    ElMessage({ message: (resp && resp.data && resp.data.msg) || error.message, type: 'error', duration: 5000 })
    return Promise.reject(error)
  }
)

// MyBatis-Plus Page {records,total} -> {list,total}
export function toPageData(res) {
  const page = res.data || {}
  return {
    code: res.code,
    msg: res.msg,
    data: { list: page.records || [], total: page.total || 0 }
  }
}

export default service
