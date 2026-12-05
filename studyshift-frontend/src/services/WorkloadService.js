import api from './api.js'

class WorkloadService {

  // Calculate workload for a selected date range
  calculate(startDate, endDate) {

    return api.get('/workload', {
      params: {
        startDate: startDate,
        endDate: endDate
      }
    })

  }

}

export default new WorkloadService()