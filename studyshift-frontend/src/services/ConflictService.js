import api from './api.js'

class ConflictService {

  getAll() {
    return api.get('/conflicts')
  }

}

export default new ConflictService()