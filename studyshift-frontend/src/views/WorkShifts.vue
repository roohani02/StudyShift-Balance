<template>
  <div class="page">

    <div class="page-heading">
      <h1>💼 Work Shift Management</h1>
      <p>Manage your part-time work schedule.</p>
    </div>

    <!-- Add or Edit Work Shift -->

    <section class="panel">

      <h2>
        {{ editingId ? 'Edit Work Shift' : 'Add New Work Shift' }}
      </h2>

      <form @submit.prevent="saveShift">

        <div class="form-grid">

          <div class="form-group">
            <label>Workplace Name</label>
            <input
              v-model="form.workplaceName"
              type="text"
              placeholder="Enter workplace name"
              maxlength="255"
              required
            />
          </div>

          <div class="form-group">
            <label>Shift Date</label>
            <input
              v-model="form.shiftDate"
              type="date"
              required
            />
          </div>

          <div class="form-group">
            <label>Start Time</label>
            <input
              v-model="form.startTime"
              type="time"
              required
            />
          </div>

          <div class="form-group">
            <label>End Time</label>
            <input
              v-model="form.endTime"
              type="time"
              required
            />
          </div>

          <div class="form-group full-width">
            <label>Job Role</label>
            <input
              v-model="form.jobRole"
              type="text"
              placeholder="Enter your job role"
              maxlength="255"
            />
          </div>

          <div class="form-group full-width">
            <label>Additional Notes</label>
            <textarea
              v-model="form.notes"
              placeholder="Enter any additional information"
              rows="3"
            ></textarea>
          </div>

        </div>

        <div v-if="errorMessage" class="error-message">
          {{ errorMessage }}
        </div>

        <div v-if="successMessage" class="success-message">
          {{ successMessage }}
        </div>

        <div class="button-group">

          <button
            type="submit"
            class="primary-btn"
            :disabled="saving"
          >
            {{
              saving
                ? 'Saving...'
                : editingId
                  ? 'Update Work Shift'
                  : '+ Add Work Shift'
            }}
          </button>

          <button
            v-if="editingId"
            type="button"
            class="cancel-btn"
            @click="resetForm"
            :disabled="saving"
          >
            Cancel
          </button>

        </div>

      </form>

    </section>

    <!-- Schedule Conflict Warnings -->

    <section v-if="conflicts.length" class="panel">

      <h2>⚠ Schedule Conflict Warnings</h2>

      <div
        v-for="(conflict, index) in conflicts"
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

    <!-- Work Shift List -->

    <section class="panel">

      <div class="section-heading">

        <h2>My Work Shifts</h2>

        <span class="count">
          {{ shifts.length }} Shifts
        </span>

      </div>

      <p v-if="loading">Loading work shifts...</p>

      <p v-else-if="shifts.length === 0" class="muted">
        No work shifts scheduled yet. Add your first shift above.
      </p>

      <div v-else class="table-wrapper">

        <table>

          <thead>
            <tr>
              <th>Workplace</th>
              <th>Date</th>
              <th>Start Time</th>
              <th>End Time</th>
              <th>Job Role</th>
              <th>Notes</th>
              <th>Actions</th>
            </tr>
          </thead>

          <tbody>

            <tr
              v-for="item in shifts"
              :key="item.id"
            >

              <td>{{ item.workplaceName }}</td>

              <td>{{ item.shiftDate }}</td>

              <td>{{ formatTime(item.startTime) }}</td>

              <td>{{ formatTime(item.endTime) }}</td>

              <td>{{ item.jobRole || '—' }}</td>

              <td>{{ item.notes || '—' }}</td>

              <td>

                <div class="button-group">

                  <button
                    class="edit-btn"
                    @click="editShift(item)"
                    :disabled="saving"
                  >
                    Edit
                  </button>

                  <button
                    class="delete-btn"
                    @click="deleteShift(item)"
                    :disabled="saving"
                  >
                    Delete
                  </button>

                </div>

              </td>

            </tr>

          </tbody>

        </table>

      </div>

    </section>

  </div>
</template>

<script>
import WorkShiftService from '../services/WorkShiftService.js'
import ConflictService from '../services/ConflictService.js'

export default {

  name: 'WorkShifts',

  data() {

    return {

      shifts: [],
      conflicts: [],

      form: {
        workplaceName: '',
        shiftDate: '',
        startTime: '',
        endTime: '',
        jobRole: '',
        notes: ''
      },

      editingId: null,
      loading: true,
      saving: false,
      successMessage: '',
      errorMessage: ''

    }

  },

  mounted() {
    this.loadData()
  },

  methods: {

    async loadData() {

      this.loading = true

      try {

        const [shiftResponse, conflictResponse] =
          await Promise.all([
            WorkShiftService.getAll(),
            ConflictService.getAll()
          ])

        this.shifts = shiftResponse.data

        this.conflicts = conflictResponse.data.filter(
          conflict =>
            conflict.firstItem?.type === 'WORK' ||
            conflict.secondItem?.type === 'WORK'
        )

      } catch (error) {

        this.handleError(error)

      } finally {

        this.loading = false

      }

    },

    async saveShift() {

      this.errorMessage = ''
      this.successMessage = ''

      if (this.form.endTime <= this.form.startTime) {

        this.errorMessage =
          'End time must be after start time.'

        return

      }

      this.saving = true

      try {

        if (this.editingId) {

          await WorkShiftService.update(
            this.editingId,
            this.form
          )

          this.successMessage =
            'Work shift updated successfully!'

        } else {

          await WorkShiftService.create(this.form)

          this.successMessage =
            'Work shift added successfully!'

        }

        this.resetForm()

        await this.loadData()

      } catch (error) {

        this.handleError(error)

      } finally {

        this.saving = false

      }

    },

    editShift(item) {

      this.editingId = item.id

      this.form = {

        workplaceName: item.workplaceName,
        shiftDate: item.shiftDate,
        startTime: this.formatTime(item.startTime),
        endTime: this.formatTime(item.endTime),
        jobRole: item.jobRole || '',
        notes: item.notes || ''

      }

      this.errorMessage = ''
      this.successMessage = ''

      window.scrollTo({
        top: 0,
        behavior: 'smooth'
      })

    },

    async deleteShift(item) {

      const confirmed = window.confirm(
        `Are you sure you want to delete this shift at "${item.workplaceName}"?`
      )

      if (!confirmed) {
        return
      }

      this.errorMessage = ''
      this.successMessage = ''
      this.saving = true

      try {

        await WorkShiftService.delete(item.id)

        if (this.editingId === item.id) {
          this.resetForm()
        }

        this.successMessage =
          'Work shift deleted successfully!'

        await this.loadData()

        window.scrollTo({
          top: 0,
          behavior: 'smooth'
        })

      } catch (error) {

        this.handleError(error)

      } finally {

        this.saving = false

      }

    },

    resetForm() {

      this.editingId = null

      this.form = {
        workplaceName: '',
        shiftDate: '',
        startTime: '',
        endTime: '',
        jobRole: '',
        notes: ''
      }

    },

    formatTime(time) {

      return time ? time.substring(0, 5) : ''

    },

    handleError(error) {

      if (error.response?.status === 401) {

        this.$router.replace('/login')
        return

      }

      const data = error.response?.data

      if (data?.message) {

        this.errorMessage = data.message

      } else if (data && typeof data === 'object') {

        this.errorMessage =
          Object.values(data).join(' ')

      } else {

        this.errorMessage =
          'Something went wrong. Please try again.'

      }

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
  border-radius: 14px;
  padding: 25px;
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
  margin-bottom: 22px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.full-width {
  grid-column: 1 / -1;
}

label {
  font-size: 14px;
  font-weight: 600;
  color: #334155;
}

input,
textarea {
  width: 100%;
  padding: 12px;
  border: 1px solid #cbd5e1;
  border-radius: 8px;
  font-size: 14px;
  color: #1e293b;
  background: white;
}

textarea {
  resize: vertical;
}

input:focus,
textarea:focus {
  outline: none;
  border-color: #2563eb;
  box-shadow: 0 0 0 3px #dbeafe;
}

.button-group {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

button {
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 600;
}

button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.primary-btn {
  padding: 12px 22px;
  background: #2563eb;
  color: white;
}

.primary-btn:hover {
  background: #1d4ed8;
}

.cancel-btn {
  padding: 12px 20px;
  background: #e2e8f0;
  color: #475569;
}

.edit-btn {
  padding: 8px 13px;
  background: #dbeafe;
  color: #1d4ed8;
}

.delete-btn {
  padding: 8px 13px;
  background: #fee2e2;
  color: #b91c1c;
}

.section-heading {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
}

.section-heading h2 {
  margin: 0;
}

.count {
  background: #dcfce7;
  color: #15803d;
  padding: 7px 12px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: bold;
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
  white-space: nowrap;
}

td {
  padding: 14px;
  border-bottom: 1px solid #e2e8f0;
  overflow-wrap: anywhere;
}

tr:hover td {
  background: #f8fafc;
}

.muted {
  color: #64748b;
  font-size: 14px;
}

.error-message {
  background: #fee2e2;
  color: #b91c1c;
  padding: 14px;
  border-radius: 8px;
  margin-bottom: 18px;
}

.success-message {
  background: #dcfce7;
  color: #15803d;
  padding: 14px;
  border-radius: 8px;
  margin-bottom: 18px;
}

.conflict-card {
  background: #fef2f2;
  border-left: 4px solid #dc2626;
  color: #b91c1c;
  padding: 15px;
  margin-top: 12px;
  border-radius: 8px;
}

.conflict-card p {
  margin-bottom: 0;
  font-size: 13px;
}

@media (max-width: 700px) {

  .page {
    padding: 15px;
  }

  .form-grid {
    grid-template-columns: 1fr;
  }

}

</style>