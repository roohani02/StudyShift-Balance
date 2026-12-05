import api from './api.js'

class AcademicTaskService {

  // Retrieve all assignments and examinations
  getAll() {
    return api.get('/academic-tasks')
  }

  // Retrieve a specific academic task
  get(id) {
    return api.get(`/academic-tasks/${id}`)
  }

  // Create a new academic task
  create(data) {
    return api.post('/academic-tasks', data)
  }

  // Update an existing academic task
  update(id, data) {
    return api.put(`/academic-tasks/${id}`, data)
  }

  // Delete an academic task
  delete(id) {
    return api.delete(`/academic-tasks/${id}`)
  }

  // Retrieve tasks by priority
  getByPriority(priority) {
    return api.get(`/academic-tasks/priority/${priority}`)
  }

}

export default new AcademicTaskService()