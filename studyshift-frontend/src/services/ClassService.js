import api from './api.js'

class ClassService {

  // Retrieve all classes
  getAll() {
    return api.get('/classes')
  }

  // Retrieve a particular class
  get(id) {
    return api.get(`/classes/${id}`)
  }

  // Add a new class
  create(data) {
    return api.post('/classes', data)
  }

  // Update an existing class
  update(id, data) {
    return api.put(`/classes/${id}`, data)
  }

  // Delete a class
  delete(id) {
    return api.delete(`/classes/${id}`)
  }
}

export default new ClassService()