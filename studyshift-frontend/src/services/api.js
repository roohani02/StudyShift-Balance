import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  withCredentials: true,
  withXSRFToken: false,
  xsrfCookieName: null,
  headers: {
    'Content-Type': 'application/json'
  }
})

export async function getCsrfToken() {
  const response = await api.get('/auth/csrf')
  return response.data
}

api.interceptors.request.use(async (config) => {

  const method = config.method?.toUpperCase()

  if (['POST', 'PUT', 'PATCH', 'DELETE'].includes(method)) {

    const csrf = await getCsrfToken()

    config.headers.set(csrf.headerName, csrf.token)

  }

  return config
})

export default api