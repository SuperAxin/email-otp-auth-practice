import axios from 'axios'

const apiClient = axios.create({
  baseURL: 'http://localhost:8080',
  headers: {
    'Content-Type': 'application/json'
  }
})

apiClient.interceptors.request.use(config => {

  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }

  return config
})

export async function get<T>(url: string): Promise<T> {
  const rsp = await apiClient.get<T>(url)
  
  return rsp.data
}

export async function post<T>(url: string, data?: Object): Promise<T> {
  const rsp = await apiClient.post<T>(url, data)
  
  return rsp.data
}