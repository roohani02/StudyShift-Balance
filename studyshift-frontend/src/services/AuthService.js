import api from './api.js'

class AuthService {

  // Register a new student
  register(data) {
    return api.post('/auth/register', data)
  }

  // Login an existing student
  login(data) {
    return api.post('/auth/login', data)
  }

  // Retrieve the authenticated student
  getCurrentUser() {
    return api.get('/auth/me')
  }

  // Logout the student
  logout() {
    return api.post('/auth/logout')
  }
}

export default new AuthService()