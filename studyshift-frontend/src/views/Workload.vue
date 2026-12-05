<template>
  <div class="page">

    <div class="page-heading">
      <h1>📊 Workload Analysis</h1>
      <p>
        Understand and balance your academic and work commitments.
      </p>
    </div>

    <!-- Date Range Selection -->

    <section class="panel">

      <h2>Select Date Range</h2>

      <form @submit.prevent="calculateWorkload">

        <div class="form-grid">

          <div class="form-group">

            <label>Start Date</label>

            <input
              v-model="startDate"
              type="date"
              required
            />

          </div>

          <div class="form-group">

            <label>End Date</label>

            <input
              v-model="endDate"
              type="date"
              required
            />

          </div>

        </div>

        <div class="quick-buttons">

          <button
            type="button"
            @click="selectWeek(0)"
            :disabled="loading"
          >
            This Week
          </button>

          <button
            type="button"
            @click="selectWeek(1)"
            :disabled="loading"
          >
            Next Week
          </button>

          <button
            type="button"
            @click="selectMonth"
            :disabled="loading"
          >
            This Month
          </button>

        </div>

        <div
          v-if="errorMessage"
          class="error-message"
        >
          {{ errorMessage }}
        </div>

        <button
          type="submit"
          class="primary-btn"
          :disabled="loading"
        >
          {{
            loading
              ? 'Calculating...'
              : 'Calculate Workload'
          }}
        </button>

      </form>

    </section>

    <div v-if="loading" class="panel">
      Calculating your workload...
    </div>

    <div v-else-if="workload">

      <!-- Workload Assessment -->

      <section class="panel">

        <div class="section-heading">

          <h2>Workload Assessment</h2>

          <span
            class="status"
            :class="workload.workloadLevel.toLowerCase()"
          >
            {{ workload.workloadLevel }}
          </span>

        </div>

        <p class="muted">

          {{ workload.startDate }}
          to
          {{ workload.endDate }}

          ({{ numberOfDays }} days)

        </p>

        <h2 class="score">

          {{ formatNumber(workload.workloadScore) }} points

        </h2>

        <div class="progress-track">

          <div
            class="progress-fill"
            :class="workload.workloadLevel.toLowerCase()"
            :style="{ width: workloadPercentage + '%' }"
          ></div>

        </div>

        <div class="scale">

          <span>0</span>

          <span>
            {{ formatNumber(moderateThreshold) }}
          </span>

          <span>
            {{ formatNumber(highThreshold) }}+
          </span>

        </div>

        <div
          class="assessment-message"
          :class="workload.workloadLevel.toLowerCase()"
        >

          {{ workload.message }}

        </div>

      </section>

      <!-- Responsibility Summary -->

      <div class="summary-grid">

        <div class="summary-card blue">

          <span class="card-icon">🎓</span>

          <p>Classes</p>

          <h2>{{ workload.totalClasses }}</h2>

        </div>

        <div class="summary-card green">

          <span class="card-icon">💼</span>

          <p>Work Shifts</p>

          <h2>{{ workload.totalWorkShifts }}</h2>

        </div>

        <div class="summary-card purple">

          <span class="card-icon">📝</span>

          <p>Assignments</p>

          <h2>{{ workload.totalAssignments }}</h2>

        </div>

        <div class="summary-card orange">

          <span class="card-icon">📚</span>

          <p>Examinations</p>

          <h2>{{ workload.totalExams }}</h2>

        </div>

      </div>

      <!-- Time Distribution -->

      <section class="panel">

        <h2>Time Distribution</h2>

        <div
          v-for="item in timeDistribution"
          :key="item.label"
          class="distribution-item"
        >

          <div class="distribution-heading">

            <span>{{ item.label }}</span>

            <strong>
              {{ formatNumber(item.hours) }} hours
            </strong>

          </div>

          <div class="distribution-track">

            <div
              class="distribution-fill"
              :style="{
                width: getPercentage(item.hours) + '%',
                backgroundColor: item.color
              }"
            ></div>

          </div>

        </div>

        <div class="total-row">

          <strong>Total Scheduled Hours</strong>

          <strong>
            {{ formatNumber(totalHours) }} hours
          </strong>

        </div>

        <div class="total-row">

          <strong>Total Responsibilities</strong>

          <strong>
            {{ workload.totalCommitments }}
          </strong>

        </div>

      </section>

      <!-- Workload Recommendations -->

      <section class="panel">

        <h2>Workload Recommendations</h2>

        <div
          class="recommendation"
          :class="workload.workloadLevel.toLowerCase()"
        >

          <h3>{{ recommendation.title }}</h3>

          <ul>

            <li
              v-for="(tip, index) in recommendation.tips"
              :key="index"
            >
              {{ tip }}
            </li>

          </ul>

        </div>

      </section>

    </div>

    <!-- Calculation Explanation -->

    <section class="panel">

      <h2>How Workload Is Calculated</h2>

      <p class="muted">

        StudyShift Balance estimates workload using
        scheduled hours and academic responsibilities.

      </p>

      <div class="table-wrapper">

        <table>

          <thead>

            <tr>
              <th>Responsibility</th>
              <th>Workload Points</th>
            </tr>

          </thead>

          <tbody>

            <tr>
              <td>Classes</td>
              <td>1 point per scheduled hour</td>
            </tr>

            <tr>
              <td>Work Shifts</td>
              <td>1 point per scheduled hour</td>
            </tr>

            <tr>
              <td>Assignments</td>
              <td>3 points per assignment</td>
            </tr>

            <tr>
              <td>Examinations</td>
              <td>1 point per scheduled hour + 2 points per exam</td>
            </tr>

          </tbody>

        </table>

      </div>

      <h3>Weekly Workload Levels</h3>

      <div class="level-row">

        <span class="status low">LOW</span>

        <span>Below 15 points</span>

      </div>

      <div class="level-row">

        <span class="status moderate">MODERATE</span>

        <span>15 to below 30 points</span>

      </div>

      <div class="level-row">

        <span class="status high">HIGH</span>

        <span>30 points or above</span>

      </div>

      <p class="muted">

        Thresholds are automatically adjusted for the
        selected date range. Overlapping commitments
        are counted independently.

      </p>

      <p class="muted">

        This indicator is an estimated planning tool,
        not a medical assessment of stress.

      </p>

    </section>

  </div>
</template>

<script>
import WorkloadService from '../services/WorkloadService.js'

export default {

  name: 'Workload',

  data() {

    return {

      startDate: '',
      endDate: '',
      workload: null,
      loading: false,
      errorMessage: ''

    }

  },

  computed: {

    numberOfDays() {

      if (!this.workload) {
        return 7
      }

      const start = Date.parse(this.workload.startDate)
      const end = Date.parse(this.workload.endDate)

      return Math.round(
        (end - start) / 86400000
      ) + 1

    },

    moderateThreshold() {

      return 15 * this.numberOfDays / 7

    },

    highThreshold() {

      return 30 * this.numberOfDays / 7

    },

    workloadPercentage() {

      if (!this.workload) {
        return 0
      }

      return Math.min(
        this.workload.workloadScore /
        this.highThreshold * 100,
        100
      )

    },

    totalHours() {

      if (!this.workload) {
        return 0
      }

      return (
        this.workload.classHours +
        this.workload.workHours +
        this.workload.examHours
      )

    },

    timeDistribution() {

      if (!this.workload) {
        return []
      }

      return [

        {
          label: 'Class Hours',
          hours: this.workload.classHours,
          color: '#2563eb'
        },

        {
          label: 'Work Hours',
          hours: this.workload.workHours,
          color: '#16a34a'
        },

        {
          label: 'Examination Hours',
          hours: this.workload.examHours,
          color: '#d97706'
        }

      ]

    },

    recommendation() {

      const level = this.workload?.workloadLevel

      if (level === 'HIGH') {

        return {

          title: 'Your workload is high.',

          tips: [
            'Prioritize urgent academic responsibilities.',
            'Consider adjusting non-essential commitments.',
            'Review your schedule for overlapping responsibilities.',
            'Allow sufficient time for rest and breaks.'
          ]

        }

      }

      if (level === 'MODERATE') {

        return {

          title: 'Your workload is moderate.',

          tips: [
            'Maintain a consistent study schedule.',
            'Complete high-priority tasks before their deadlines.',
            'Monitor upcoming work shifts and examinations.',
            'Plan regular breaks between responsibilities.'
          ]

        }

      }

      return {

        title: 'Your workload is low.',

        tips: [
          'Use available time to prepare for upcoming assignments.',
          'Review future academic and work commitments.',
          'Maintain a healthy balance between study and work.'
        ]

      }

    }

  },

  mounted() {

    this.selectWeek(0)

  },

  methods: {

    async calculateWorkload() {

      this.errorMessage = ''
      this.workload = null

      if (!this.startDate || !this.endDate) {

        this.errorMessage =
          'Please select both start and end dates.'

        return

      }

      if (this.endDate < this.startDate) {

        this.errorMessage =
          'End date must not be before start date.'

        return

      }

      this.loading = true

      try {

        const response =
          await WorkloadService.calculate(
            this.startDate,
            this.endDate
          )

        this.workload = response.data

      } catch (error) {

        if (error.response?.status === 401) {

          this.$router.replace('/login')

        } else {

          this.errorMessage =
            error.response?.data?.message ||
            'Unable to calculate workload. Please try again.'

        }

      } finally {

        this.loading = false

      }

    },

    selectWeek(offset) {

      const today = new Date()

      const monday = new Date(today)

      const day = today.getDay()

      const difference = day === 0 ? -6 : 1 - day

      monday.setDate(
        today.getDate() + difference + offset * 7
      )

      const sunday = new Date(monday)

      sunday.setDate(monday.getDate() + 6)

      this.startDate = this.formatDate(monday)

      this.endDate = this.formatDate(sunday)

      this.calculateWorkload()

    },

    selectMonth() {

      const today = new Date()

      const firstDay = new Date(
        today.getFullYear(),
        today.getMonth(),
        1
      )

      const lastDay = new Date(
        today.getFullYear(),
        today.getMonth() + 1,
        0
      )

      this.startDate = this.formatDate(firstDay)

      this.endDate = this.formatDate(lastDay)

      this.calculateWorkload()

    },

    formatDate(date) {

      return (
        date.getFullYear() +
        '-' +
        String(date.getMonth() + 1).padStart(2, '0') +
        '-' +
        String(date.getDate()).padStart(2, '0')
      )

    },

    formatNumber(value) {

      return Number(
        Number(value || 0).toFixed(2)
      )

    },

    getPercentage(hours) {

      if (this.totalHours === 0) {
        return 0
      }

      return hours / this.totalHours * 100

    }

  }

}
</script>

<style scoped>

.page {
  padding: 30px;
  min-height: 100vh;
  color: #1e293b;
}

.page-heading {
  margin-bottom: 28px;
}

.page-heading h1 {
  color: #1e3a8a;
  font-size: 28px;
  margin: 0 0 10px;
}

.page-heading p {
  color: #64748b;
  margin: 0;
}

.panel {
  background: white;
  padding: 25px;
  border-radius: 14px;
  margin-bottom: 24px;
  box-shadow: 0 3px 12px rgba(0, 0, 0, 0.05);
}

.panel h2 {
  margin-top: 0;
  font-size: 20px;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

label {
  font-size: 14px;
  font-weight: 600;
  color: #334155;
}

input {
  width: 100%;
  padding: 12px;
  border: 1px solid #cbd5e1;
  border-radius: 8px;
  font-size: 14px;
  background: white;
  color: #1e293b;
}

input:focus {
  outline: none;
  border-color: #2563eb;
  box-shadow: 0 0 0 3px #dbeafe;
}

.quick-buttons {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 20px;
}

button {
  border: none;
  border-radius: 8px;
  padding: 12px 18px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 600;
}

.quick-buttons button {
  background: #e2e8f0;
  color: #334155;
}

.quick-buttons button:hover {
  background: #cbd5e1;
}

.primary-btn {
  background: #2563eb;
  color: white;
}

.primary-btn:hover {
  background: #1d4ed8;
}

button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.section-heading {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 15px;
}

.section-heading h2 {
  margin: 0;
}

.status {
  display: inline-block;
  padding: 7px 15px;
  border-radius: 20px;
  font-size: 13px;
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

.score {
  font-size: 32px !important;
  margin: 25px 0 18px;
}

.progress-track {
  height: 15px;
  background: #e2e8f0;
  border-radius: 10px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  transition: width 0.4s;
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

.scale {
  display: flex;
  justify-content: space-between;
  color: #64748b;
  font-size: 12px;
  margin-top: 8px;
}

.assessment-message {
  padding: 16px;
  margin-top: 22px;
  border-radius: 8px;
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
  font-size: 30px;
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

.distribution-item {
  margin-bottom: 25px;
}

.distribution-heading {
  display: flex;
  justify-content: space-between;
  gap: 15px;
  font-size: 14px;
  margin-bottom: 10px;
}

.distribution-track {
  background: #e2e8f0;
  height: 12px;
  border-radius: 8px;
  overflow: hidden;
}

.distribution-fill {
  height: 100%;
  border-radius: 8px;
}

.total-row {
  display: flex;
  justify-content: space-between;
  gap: 15px;
  padding: 18px 0;
  border-top: 1px solid #e2e8f0;
}

.recommendation {
  padding: 20px;
  border-radius: 10px;
}

.recommendation h3 {
  margin-top: 0;
}

.recommendation li {
  line-height: 1.8;
  font-size: 14px;
}

.muted {
  color: #64748b;
  font-size: 14px;
  line-height: 1.6;
}

.error-message {
  background: #fee2e2;
  color: #b91c1c;
  padding: 15px;
  border-radius: 8px;
  margin-bottom: 18px;
}

.table-wrapper {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  text-align: left;
  font-size: 14px;
  margin: 20px 0;
}

th {
  background: #f1f5f9;
  padding: 14px;
  color: #475569;
}

td {
  padding: 14px;
  border-bottom: 1px solid #e2e8f0;
}

.level-row {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
  font-size: 14px;
}

@media (max-width: 1000px) {

  .summary-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }

}

@media (max-width: 600px) {

  .page {
    padding: 15px;
  }

  .form-grid,
  .summary-grid {
    grid-template-columns: 1fr;
  }

}

</style>