import api from './api.js'

class ScheduleService {

  // Retrieve all academic and work responsibilities
  getAll() {
    return api.get('/schedule')
  }

}

export default new ScheduleService()