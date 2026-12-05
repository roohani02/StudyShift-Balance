<template>
  <div class="page">

    <div class="page-heading">
      <h1>📅 Combined Calendar</h1>
      <p>View all your academic and work responsibilities in one place.</p>
    </div>

    <div v-if="errorMessage" class="error-message">
      {{ errorMessage }}
    </div>

    <!-- Calendar Section -->

    <section class="panel">

      <div class="calendar-header">

        <button @click="previousMonth">
          ❮
        </button>

        <h2>{{ monthTitle }}</h2>

        <button @click="nextMonth">
          ❯
        </button>

        <button class="today-btn" @click="goToToday">
          Today
        </button>

      </div>

      <!-- Category Filters -->

      <div class="filters">

        <label
          v-for="category in categories"
          :key="category.value"
          class="filter-item"
        >

          <input
            type="checkbox"
            :value="category.value"
            v-model="selectedTypes"
          />

          <span
            class="color-dot"
            :class="category.value.toLowerCase()"
          ></span>

          {{ category.label }}

        </label>

      </div>

      <p v-if="loading">Loading calendar...</p>

      <div v-else class="calendar-wrapper">

        <div class="calendar-grid">

          <div
            v-for="day in weekdays"
            :key="day"
            class="weekday"
          >
            {{ day }}
          </div>

          <div
            v-for="(day, index) in calendarDays"
            :key="index"
            class="calendar-day"
            :class="{
              empty: !day,
              today: day && day.date === todayDate
            }"
          >

            <template v-if="day">

              <div class="day-number">
                {{ day.number }}
              </div>

              <button
                v-for="item in day.events"
                :key="item.type + '-' + item.id"
                class="calendar-event"
                :class="item.type.toLowerCase()"
                @click="selectedItem = item"
                :title="item.title"
              >

                <span v-if="item.startTime">
                  {{ formatTime(item.startTime) }}
                </span>

                {{ item.title }}

              </button>

            </template>

          </div>

        </div>

      </div>

    </section>

    <!-- Conflict Warnings -->

    <section
      v-if="monthlyConflicts.length"
      class="panel"
    >

      <h2>
        ⚠ Schedule Conflict Warnings
      </h2>

      <div
        v-for="(conflict, index) in monthlyConflicts"
        :key="index"
        class="conflict-card"
      >

        <strong>{{ conflict.message }}</strong>

        <p>
          {{ conflict.date }} |
          {{ formatTime(conflict.overlapStart) }} –
          {{ formatTime(conflict.overlapEnd) }}
        </p>

      </div>

    </section>

    <!-- Combined Schedule List -->

    <section class="panel">

      <div class="section-heading">

        <h2>Combined Schedule – {{ monthTitle }}</h2>

        <span class="count">
          {{ monthlyItems.length }} Responsibilities
        </span>

      </div>

      <p v-if="loading">Loading responsibilities...</p>

      <p
        v-else-if="monthlyItems.length === 0"
        class="muted"
      >
        No responsibilities match your selection for this month.
      </p>

      <div v-else class="table-wrapper">

        <table>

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
              v-for="item in monthlyItems"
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

                {{ formatTime(item.startTime) || '—' }}

                <span v-if="item.endTime">
                  – {{ formatTime(item.endTime) }}
                </span>

              </td>

              <td>

                <span
                  v-if="item.priority"
                  class="priority-label"
                  :class="item.priority.toLowerCase()"
                >
                  {{ item.priority }}
                </span>

                <span v-else>—</span>

              </td>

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

    <!-- Event Details Modal -->

    <div
      v-if="selectedItem"
      class="modal-overlay"
      @click.self="selectedItem = null"
    >

      <div class="modal">

        <h2>{{ selectedItem.title }}</h2>

        <p>
          <strong>Type:</strong>
          {{ selectedItem.type }}
        </p>

        <p>
          <strong>Date:</strong>
          {{ selectedItem.date }}
        </p>

        <p>
          <strong>Start / Deadline:</strong>
          {{ formatTime(selectedItem.startTime) || 'Not specified' }}
        </p>

        <p>
          <strong>End Time:</strong>
          {{ formatTime(selectedItem.endTime) || 'Not applicable' }}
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
          class="today-btn"
          @click="selectedItem = null"
        >
          Close
        </button>

      </div>

    </div>

  </div>
</template>

<script>
import ScheduleService from '../services/ScheduleService.js'
import ConflictService from '../services/ConflictService.js'

export default {

  name: 'Schedule',

  data() {

    const now = new Date()

    return {

      items: [],
      conflicts: [],

      currentYear: now.getFullYear(),
      currentMonth: now.getMonth(),

      weekdays: [
        'Sun',
        'Mon',
        'Tue',
        'Wed',
        'Thu',
        'Fri',
        'Sat'
      ],

      categories: [
        {
          value: 'CLASS',
          label: 'Classes'
        },
        {
          value: 'WORK',
          label: 'Work Shifts'
        },
        {
          value: 'ASSIGNMENT',
          label: 'Assignments'
        },
        {
          value: 'EXAM',
          label: 'Examinations'
        }
      ],

      selectedTypes: [
        'CLASS',
        'WORK',
        'ASSIGNMENT',
        'EXAM'
      ],

      selectedItem: null,
      loading: true,
      errorMessage: ''

    }

  },

  computed: {

    monthTitle() {

      return new Date(
        this.currentYear,
        this.currentMonth,
        1
      ).toLocaleDateString('en-CA', {
        month: 'long',
        year: 'numeric'
      })

    },

    todayDate() {

      const today = new Date()

      return this.formatDate(
        today.getFullYear(),
        today.getMonth(),
        today.getDate()
      )

    },

    monthPrefix() {

      return (
        this.currentYear +
        '-' +
        String(this.currentMonth + 1).padStart(2, '0')
      )

    },

    monthlyItems() {

      return this.items

        .filter(item =>
          item.date.startsWith(this.monthPrefix) &&
          this.selectedTypes.includes(item.type)
        )

        .sort((a, b) => {

          const dateCompare =
            a.date.localeCompare(b.date)

          if (dateCompare !== 0) {
            return dateCompare
          }

          return (a.startTime || '99:99')
            .localeCompare(b.startTime || '99:99')

        })

    },

    monthlyConflicts() {

      return this.conflicts.filter(
        conflict =>
          conflict.date.startsWith(this.monthPrefix) &&
          this.selectedTypes.includes(conflict.firstItem?.type) &&
          this.selectedTypes.includes(conflict.secondItem?.type)
      )

    },

    calendarDays() {

      const firstDay = new Date(
        this.currentYear,
        this.currentMonth,
        1
      ).getDay()

      const numberOfDays = new Date(
        this.currentYear,
        this.currentMonth + 1,
        0
      ).getDate()

      const days = []

      // Empty cells before the first day

      for (let i = 0; i < firstDay; i++) {

        days.push(null)

      }

      // Actual calendar dates

      for (let day = 1; day <= numberOfDays; day++) {

        const date = this.formatDate(
          this.currentYear,
          this.currentMonth,
          day
        )

        days.push({

          number: day,

          date: date,

          events: this.monthlyItems.filter(
            item => item.date === date
          )

        })

      }

      // Complete the final calendar row

      while (days.length % 7 !== 0) {

        days.push(null)

      }

      return days

    }

  },

  mounted() {

    this.loadData()

  },

  methods: {

    async loadData() {

      this.loading = true
      this.errorMessage = ''

      try {

        const [scheduleResponse, conflictResponse] =
          await Promise.all([
            ScheduleService.getAll(),
            ConflictService.getAll()
          ])

        this.items = scheduleResponse.data

        this.conflicts = conflictResponse.data

      } catch (error) {

        if (error.response?.status === 401) {

          this.$router.replace('/login')

        } else {

          this.errorMessage =
            'Unable to load your combined schedule.'

        }

      } finally {

        this.loading = false

      }

    },

    previousMonth() {

      if (this.currentMonth === 0) {

        this.currentMonth = 11
        this.currentYear--

      } else {

        this.currentMonth--

      }

    },

    nextMonth() {

      if (this.currentMonth === 11) {

        this.currentMonth = 0
        this.currentYear++

      } else {

        this.currentMonth++

      }

    },

    goToToday() {

      const today = new Date()

      this.currentYear = today.getFullYear()
      this.currentMonth = today.getMonth()

    },

    formatDate(year, month, day) {

      return (
        year +
        '-' +
        String(month + 1).padStart(2, '0') +
        '-' +
        String(day).padStart(2, '0')
      )

    },

    formatTime(time) {

      return time ? time.substring(0, 5) : ''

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
  padding: 24px;
  border-radius: 14px;
  margin-bottom: 24px;
  box-shadow: 0 3px 12px rgba(0, 0, 0, 0.05);
}

.panel h2 {
  font-size: 20px;
  margin-top: 0;
}

.calendar-header {
  display: flex;
  align-items: center;
  justify-content: center;
  flex-wrap: wrap;
  gap: 20px;
  margin-bottom: 25px;
}

.calendar-header h2 {
  margin: 0;
  min-width: 180px;
  text-align: center;
}

button {
  border: none;
  border-radius: 7px;
  padding: 10px 15px;
  cursor: pointer;
  font-weight: 600;
}

.calendar-header button {
  background: #e2e8f0;
  color: #334155;
}

.today-btn,
.calendar-header .today-btn {
  background: #2563eb;
  color: white;
}

.filters {
  display: flex;
  gap: 20px;
  flex-wrap: wrap;
  margin-bottom: 25px;
}

.filter-item {
  display: flex;
  align-items: center;
  gap: 7px;
  font-size: 13px;
  color: #475569;
  cursor: pointer;
}

.color-dot {
  width: 11px;
  height: 11px;
  border-radius: 50%;
}

.color-dot.class {
  background: #2563eb;
}

.color-dot.work {
  background: #16a34a;
}

.color-dot.assignment {
  background: #9333ea;
}

.color-dot.exam {
  background: #d97706;
}

.calendar-wrapper {
  overflow-x: auto;
}

.calendar-grid {
  display: grid;
  grid-template-columns: repeat(7, minmax(0, 1fr));
  border-top: 1px solid #e2e8f0;
  border-left: 1px solid #e2e8f0;
  min-width: 650px;
}

.weekday {
  background: #f1f5f9;
  text-align: center;
  font-weight: bold;
  color: #475569;
  padding: 13px 5px;
  font-size: 13px;
  border-right: 1px solid #e2e8f0;
  border-bottom: 1px solid #e2e8f0;
}

.calendar-day {
  min-height: 115px;
  padding: 7px;
  border-right: 1px solid #e2e8f0;
  border-bottom: 1px solid #e2e8f0;
  background: white;
  min-width: 0;
}

.calendar-day.empty {
  background: #f8fafc;
}

.calendar-day.today {
  background: #eff6ff;
  box-shadow: inset 0 0 0 2px #2563eb;
}

.day-number {
  font-size: 13px;
  font-weight: bold;
  margin-bottom: 8px;
}

.calendar-event {
  display: block;
  width: 100%;
  text-align: left;
  padding: 6px;
  margin-bottom: 5px;
  font-size: 11px;
  border-radius: 5px;
  white-space: normal;
  overflow-wrap: anywhere;
  line-height: 1.4;
}

.calendar-event:hover {
  opacity: 0.8;
}

.calendar-event span {
  font-weight: bold;
}

.class {
  background: #dbeafe;
  color: #1d4ed8;
}

.work {
  background: #dcfce7;
  color: #15803d;
}

.assignment {
  background: #f3e8ff;
  color: #7e22ce;
}

.exam {
  background: #ffedd5;
  color: #c2410c;
}

.section-heading {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 15px;
  margin-bottom: 20px;
}

.section-heading h2 {
  margin: 0;
}

.count {
  background: #dbeafe;
  color: #1d4ed8;
  font-size: 12px;
  font-weight: bold;
  padding: 7px 12px;
  border-radius: 20px;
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
  padding: 14px;
  color: #475569;
  white-space: nowrap;
}

td {
  padding: 14px;
  border-bottom: 1px solid #e2e8f0;
}

.type-label,
.priority-label {
  display: inline-block;
  font-size: 11px;
  font-weight: bold;
  border-radius: 6px;
  padding: 6px 9px;
}

.low {
  background: #dcfce7;
  color: #15803d;
}

.medium {
  background: #fef3c7;
  color: #b45309;
}

.high {
  background: #fee2e2;
  color: #b91c1c;
}

.details-btn {
  background: #dbeafe;
  color: #1d4ed8;
  padding: 8px 13px;
}

.conflict-card {
  background: #fef2f2;
  border-left: 4px solid #dc2626;
  color: #b91c1c;
  padding: 15px;
  border-radius: 8px;
  margin-bottom: 12px;
}

.conflict-card p {
  font-size: 13px;
  margin-bottom: 0;
}

.muted {
  color: #64748b;
  font-size: 14px;
}

.error-message {
  background: #fee2e2;
  color: #b91c1c;
  border-radius: 8px;
  padding: 15px;
  margin-bottom: 20px;
}

.modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(15, 23, 42, 0.55);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  padding: 20px;
}

.modal {
  background: white;
  padding: 30px;
  border-radius: 15px;
  width: 100%;
  max-width: 500px;
  max-height: 90vh;
  overflow-y: auto;
  overflow-wrap: anywhere;
}

.modal p {
  line-height: 1.6;
}

@media (max-width: 700px) {

  .page {
    padding: 15px;
  }

  .panel {
    padding: 15px;
  }

  .calendar-header {
    gap: 10px;
  }

}

</style>