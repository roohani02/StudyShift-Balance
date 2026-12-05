import api from './api.js'

class WorkShiftService {

  // Retrieve all work shifts
  getAll() {
    return api.get('/work-shifts')
  }

  // Retrieve a specific work shift
  get(id) {
    return api.get(`/work-shifts/${id}`)
  }

  // Create a new work shift
  create(data) {
    return api.post('/work-shifts', data)
  }

  // Update an existing work shift
  update(id, data) {
    return api.put(`/work-shifts/${id}`, data)
  }

  // Delete a work shift
  delete(id) {
    return api.delete(`/work-shifts/${id}`)
  }
}

export default new WorkShiftService()