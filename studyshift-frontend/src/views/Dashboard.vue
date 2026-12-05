<template>
  <div class="dashboard">

    <div class="welcome">
      <div>
        <h1>Welcome, {{ dashboard?.studentName || 'Student' }}!</h1>
        <p>Balance your education, work and personal responsibilities.</p>
      </div>

      <button class="refresh-btn" @click="loadDashboard">
        Refresh Dashboard
      </button>
    </div>

    <div v-if="loading" class="panel">
      Loading your dashboard...
    </div>

    <div v-else-if="errorMessage" class="error-message">
      {{ errorMessage }}
    </div>

    <div v-else-if="dashboard">

      <!-- Summary Cards -->

      <div class="summary-grid">

        <div class="summary-card blue">
          <span class="card-icon">🎓</span>
          <p>Upcoming Classes</p>
          <h2>{{ dashboard.upcomingClasses }}</h2>
        </div>

        <div class="summary-card green">
          <span class="card-icon">💼</span>
          <p>Upcoming Work Shifts</p>
          <h2>{{ dashboard.upcomingWorkShifts }}</h2>
        </div>

        <div class="summary-card purple">
          <span class="card-icon">📝</span>
          <p>Assignments</p>
          <h2>{{ dashboard.upcomingAssignments }}</h2>
        </div>

        <div class="summary-card orange">
          <span class="card-icon">📚</span>
          <p>Examinations</p>
          <h2>{{ dashboard.upcomingExams }}</h2>
        </div>

      </div>

      <!-- Weekly Workload -->

      <section class="panel">

        <div class="section-heading">
          <h2>Weekly Workload</h2>

          <span
            class="status"
            :class="dashboard.workload.workloadLevel.toLowerCase()"
          >
            {{ dashboard.workload.workloadLevel }}
          </span>
        </div>

        <p class="muted">
          {{ dashboard.workload.startDate }}
          to
          {{ dashboard.workload.endDate }}
        </p>

        <h2 class="score">
          {{ dashboard.workload.workloadScore }} points
        </h2>

        <div class="progress-track">
          <div
            class="progress-fill"
            :class="dashboard.workload.workloadLevel.toLowerCase()"
            :style="{
              width: Math.min(
                dashboard.workload.workloadScore / 30 * 100,
                100
              ) + '%'
            }"
          ></div>
        </div>

        <div class="workload-details">

          <div>
            <strong>{{ dashboard.workload.classHours }}</strong>
            <p>Class hours</p>
          </div>

          <div>
            <strong>{{ dashboard.workload.workHours }}</strong>
            <p>Work hours</p>
          </div>

          <div>
            <strong>{{ dashboard.workload.examHours }}</strong>
            <p>Exam hours</p>
          </div>

        </div>

        <p class="muted">
          {{ dashboard.workload.message }}
        </p>

      </section>

      <!-- Schedule Conflicts -->

      <section class="panel">

        <div class="section-heading">
          <h2>Schedule Conflicts</h2>

          <span
            class="status"
            :class="dashboard.totalConflicts > 0 ? 'high' : 'low'"
          >
            {{ dashboard.totalConflicts }} Conflicts
          </span>
        </div>

        <div
          v-if="dashboard.conflicts.length === 0"
          class="success-message"
        >
          No upcoming schedule conflicts detected.
        </div>

        <div
          v-for="(conflict, index) in dashboard.conflicts"
          :key="index"
          class="conflict-card"
        >

          <strong>⚠ {{ conflict.message }}</strong>

          <p>
            {{ conflict.date }} |
            {{ formatTime(conflict.overlapStart) }} –
            {{ formatTime(conflict.overlapEnd) }}
          </p>

        </div>

      </section>

      <!-- High Priority Tasks -->

      <section class="panel">

        <h2>High-Priority Academic Tasks</h2>

        <p
          v-if="dashboard.highPriorityTasks.length === 0"
          class="muted"
        >
          No upcoming high-priority tasks.
        </p>

        <div
          v-for="task in dashboard.highPriorityTasks"
          :key="task.type + '-' + task.id"
          class="task-row"
          @click="selectedItem = task"
        >

          <div>
            <strong>{{ task.title }}</strong>
            <p>{{ task.type }} | {{ task.date }}</p>
          </div>

          <span class="status high">HIGH</span>

        </div>

      </section>

      <!-- Upcoming Responsibilities -->

      <section class="panel">

        <h2>Upcoming Responsibilities</h2>

        <p
          v-if="dashboard.upcomingSchedule.length === 0"
          class="muted"
        >
          You have no upcoming responsibilities.
        </p>

        <div class="table-wrapper">

          <table v-if="dashboard.upcomingSchedule.length">

            <thead>
              <tr>
                <th>Type</th>
                <th>Responsibility</th>
                <th>Date</th>
                <th>Time</th>
                <th>Priority</th>
                <th>Details</th>
              </tr>
            </thead>

            <tbody>

              <tr
                v-for="item in dashboard.upcomingSchedule"
                :key="item.type + '-' + item.id"
              >

                <td>
                  <span
                    class="type-label"
                    :class="item.type.toLowerCase()"
                  >
                    {{ item.type }}
                  </span>
                </td>

                <td>{{ item.title }}</td>

                <td>{{ item.date }}</td>

                <td>
                  {{ formatTime(item.startTime) }}
                  <span v-if="item.endTime">
                    – {{ formatTime(item.endTime) }}
                  </span>
                </td>

                <td>{{ item.priority || '—' }}</td>

                <td>
                  <button
                    class="details-btn"
                    @click="selectedItem = item"
                  >
                    View
                  </button>
                </td>

              </tr>

            </tbody>

          </table>

        </div>

      </section>

    </div>

    <!-- Responsibility Details -->

    <div
      v-if="selectedItem"
      class="modal-overlay"
      @click.self="selectedItem = null"
    >

      <div class="modal">

        <h2>{{ selectedItem.title }}</h2>

        <p><strong>Type:</strong> {{ selectedItem.type }}</p>

        <p><strong>Date:</strong> {{ selectedItem.date }}</p>

        <p>
          <strong>Start / Deadline:</strong>
          {{ formatTime(selectedItem.startTime) }}
        </p>

        <p>
          <strong>End Time:</strong>
          {{ formatTime(selectedItem.endTime) }}
        </p>

        <p>
          <strong>Priority:</strong>
          {{ selectedItem.priority || 'Not applicable' }}
        </p>

        <p>
          <strong>Description:</strong>
          {{ selectedItem.description || 'No additional details' }}
        </p>

        <button
          class="refresh-btn"
          @click="selectedItem = null"
        >
          Close
        </button>

      </div>

    </div>

  </div>
</template>

<script>
import api from '../services/api.js'

export default {

  name: 'Dashboard',

  data() {
    return {
      dashboard: null,
      selectedItem: null,
      loading: true,
      errorMessage: ''
    }
  },

  mounted() {
    this.loadDashboard()
  },

  methods: {

    async loadDashboard() {

      this.loading = true
      this.errorMessage = ''

      try {

        const response = await api.get('/dashboard')

        this.dashboard = response.data

      } catch (error) {

        if (error.response?.status === 401) {

          this.$router.push('/login')

        } else {

          this.errorMessage =
            'Unable to load your dashboard. Please try again.'

        }

      } finally {

        this.loading = false

      }
    },

    formatTime(time) {

      if (!time) {
        return '—'
      }

      return time.substring(0, 5)

    }

  }

}
</script>

<style scoped>

.dashboard {
  padding: 30px;
  background: #f1f5f9;
  min-height: 100vh;
  color: #1e293b;
  font-family: Arial, sans-serif;
  box-sizing: border-box;
}

.welcome {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 15px;
  margin-bottom: 28px;
}

.welcome h1 {
  font-size: 28px;
  margin: 0 0 8px;
  color: #1e3a8a;
}

.welcome p {
  color: #64748b;
  margin: 0;
}

.refresh-btn {
  background: #2563eb;
  color: white;
  padding: 11px 18px;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-weight: 600;
}

.summary-grid {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 18px;
  margin-bottom: 24px;
}

.summary-card {
  padding: 22px;
  background: white;
  border-radius: 14px;
  border-left: 5px solid;
  box-shadow: 0 3px 12px rgba(0, 0, 0, 0.05);
}

.summary-card p {
  font-size: 14px;
  color: #64748b;
  margin: 12px 0;
}

.summary-card h2 {
  font-size: 32px;
  margin: 0;
}

.card-icon {
  font-size: 28px;
}

.blue {
  border-color: #2563eb;
}

.green {
  border-color: #16a34a;
}

.purple {
  border-color: #9333ea;
}

.orange {
  border-color: #d97706;
}

.panel {
  background: white;
  padding: 24px;
  margin-bottom: 24px;
  border-radius: 14px;
  box-shadow: 0 3px 12px rgba(0, 0, 0, 0.05);
}

.panel h2 {
  font-size: 19px;
  color: #1e293b;
  margin-top: 0;
}

.section-heading {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
}

.status {
  display: inline-block;
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: bold;
}

.low {
  background: #dcfce7;
  color: #15803d;
}

.moderate {
  background: #fef3c7;
  color: #b45309;
}

.high {
  background: #fee2e2;
  color: #b91c1c;
}

.muted {
  color: #64748b;
  font-size: 14px;
}

.score {
  font-size: 26px !important;
  margin: 20px 0 15px;
}

.progress-track {
  background: #e2e8f0;
  border-radius: 10px;
  height: 12px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  transition: width 0.3s;
}

.progress-fill.low {
  background: #16a34a;
}

.progress-fill.moderate {
  background: #eab308;
}

.progress-fill.high {
  background: #dc2626;
}

.workload-details {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 15px;
  margin-top: 22px;
}

.workload-details div {
  padding: 15px;
  background: #f8fafc;
  border-radius: 10px;
  text-align: center;
}

.workload-details strong {
  font-size: 22px;
}

.workload-details p {
  font-size: 13px;
  color: #64748b;
}

.conflict-card {
  padding: 15px;
  background: #fef2f2;
  border-left: 4px solid #dc2626;
  border-radius: 8px;
  color: #b91c1c;
  margin-top: 12px;
}

.conflict-card p {
  font-size: 13px;
  margin-bottom: 0;
}

.success-message {
  padding: 15px;
  background: #dcfce7;
  color: #15803d;
  border-radius: 8px;
}

.task-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #e2e8f0;
  padding: 15px 0;
  cursor: pointer;
}

.task-row p {
  font-size: 13px;
  color: #64748b;
  margin-bottom: 0;
}

.table-wrapper {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  font-size: 14px;
  text-align: left;
}

th {
  background: #f1f5f9;
  color: #475569;
  padding: 14px;
}

td {
  padding: 14px;
  border-bottom: 1px solid #e2e8f0;
}

.type-label {
  display: inline-block;
  padding: 6px 9px;
  border-radius: 6px;
  font-size: 11px;
  font-weight: bold;
}

.type-label.class {
  background: #dbeafe;
  color: #1d4ed8;
}

.type-label.work {
  background: #dcfce7;
  color: #15803d;
}

.type-label.assignment {
  background: #f3e8ff;
  color: #7e22ce;
}

.type-label.exam {
  background: #ffedd5;
  color: #c2410c;
}

.details-btn {
  border: none;
  background: #dbeafe;
  color: #1d4ed8;
  padding: 7px 12px;
  border-radius: 6px;
  cursor: pointer;
}

.error-message {
  background: #fee2e2;
  color: #b91c1c;
  padding: 18px;
  border-radius: 8px;
}

.modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(15, 23, 42, 0.55);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  z-index: 1000;
}

.modal {
  background: white;
  padding: 30px;
  border-radius: 15px;
  max-width: 480px;
  width: 100%;
}

.modal p {
  line-height: 1.6;
}

@media (max-width: 1000px) {
  .summary-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 600px) {
  .dashboard {
    padding: 15px;
  }

  .summary-grid {
    grid-template-columns: 1fr;
  }

  .workload-details {
    grid-template-columns: 1fr;
  }
}

</style>