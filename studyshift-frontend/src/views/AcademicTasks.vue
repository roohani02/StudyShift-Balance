<template>
  <div class="page">

    <div class="page-heading">
      <h1>📝 Academic Tasks</h1>
      <p>Manage your assignments, examinations and deadlines.</p>
    </div>

    <!-- Add or Edit Academic Task -->

    <section class="panel">

      <h2>
        {{ editingId ? 'Edit Academic Task' : 'Add New Academic Task' }}
      </h2>

      <form @submit.prevent="saveTask">

        <div class="form-grid">

          <div class="form-group">
            <label>Task Type</label>

            <select v-model="form.taskType">
              <option value="ASSIGNMENT">Assignment</option>
              <option value="EXAM">Examination</option>
            </select>
          </div>

          <div class="form-group">
            <label>Course Name</label>

            <input
              v-model="form.courseName"
              type="text"
              placeholder="Enter course name"
              maxlength="255"
              required
            />
          </div>

          <div class="form-group full-width">
            <label>Task Title</label>

            <input
              v-model="form.title"
              type="text"
              placeholder="Enter assignment or examination title"
              maxlength="255"
              required
            />
          </div>

          <div class="form-group full-width">
            <label>Description</label>

            <textarea
              v-model="form.description"
              placeholder="Enter task details"
              rows="3"
            ></textarea>
          </div>

          <div class="form-group">
            <label>Due Date / Exam Date</label>

            <input
              v-model="form.dueDate"
              type="date"
              required
            />
          </div>

          <div class="form-group">
            <label>
              {{
                form.taskType === 'EXAM'
                  ? 'Exam Start Time'
                  : 'Deadline Time'
              }}
              (Optional)
            </label>

            <input
              v-model="form.startTime"
              type="time"
            />
          </div>

          <div
            v-if="form.taskType === 'EXAM'"
            class="form-group"
          >
            <label>Exam End Time (Optional)</label>

            <input
              v-model="form.endTime"
              type="time"
            />
          </div>

          <div class="form-group">
            <label>Priority Level</label>

            <select v-model="form.priority">
              <option value="LOW">Low</option>
              <option value="MEDIUM">Medium</option>
              <option value="HIGH">High</option>
            </select>
          </div>

        </div>

        <p
          v-if="form.taskType === 'EXAM'"
          class="muted"
        >
          Enter both exam times to enable schedule conflict detection.
        </p>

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
                  ? 'Update Academic Task'
                  : '+ Add Academic Task'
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

    <!-- Examination Conflict Warnings -->

    <section v-if="conflicts.length" class="panel">

      <h2>⚠ Examination Conflict Warnings</h2>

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

    <!-- Academic Task List -->

    <section class="panel">

      <div class="section-heading">

        <h2>My Academic Tasks</h2>

        <span class="count">
          {{ tasks.length }} Tasks
        </span>

      </div>

      <!-- Filters -->

      <div class="filter-grid">

        <div class="form-group">

          <label>Filter by Task Type</label>

          <select v-model="typeFilter">
            <option value="ALL">All Tasks</option>
            <option value="ASSIGNMENT">Assignments</option>
            <option value="EXAM">Examinations</option>
          </select>

        </div>

        <div class="form-group">

          <label>Filter by Priority</label>

          <select v-model="priorityFilter">
            <option value="ALL">All Priorities</option>
            <option value="LOW">Low Priority</option>
            <option value="MEDIUM">Medium Priority</option>
            <option value="HIGH">High Priority</option>
          </select>

        </div>

      </div>

      <p v-if="loading">Loading academic tasks...</p>

      <p
        v-else-if="filteredTasks.length === 0"
        class="muted"
      >
        No academic tasks match your selection.
      </p>

      <div v-else class="table-wrapper">

        <table>

          <thead>
            <tr>
              <th>Type</th>
              <th>Course</th>
              <th>Title</th>
              <th>Date</th>
              <th>Time</th>
              <th>Priority</th>
              <th>Description</th>
              <th>Actions</th>
            </tr>
          </thead>

          <tbody>

            <tr
              v-for="item in filteredTasks"
              :key="item.id"
            >

              <td>
                <span
                  class="type-label"
                  :class="item.taskType.toLowerCase()"
                >
                  {{ item.taskType }}
                </span>
              </td>

              <td>{{ item.courseName }}</td>

              <td>{{ item.title }}</td>

              <td>{{ item.dueDate }}</td>

              <td>
                {{ formatTime(item.startTime) || '—' }}

                <span v-if="item.endTime">
                  – {{ formatTime(item.endTime) }}
                </span>
              </td>

              <td>
                <span
                  class="priority-label"
                  :class="item.priority.toLowerCase()"
                >
                  {{ item.priority }}
                </span>
              </td>

              <td>{{ item.description || '—' }}</td>

              <td>

                <div class="button-group">

                  <button
                    class="edit-btn"
                    @click="editTask(item)"
                    :disabled="saving"
                  >
                    Edit
                  </button>

                  <button
                    class="delete-btn"
                    @click="deleteTask(item)"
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
import AcademicTaskService from '../services/AcademicTaskService.js'
import ConflictService from '../services/ConflictService.js'

export default {

  name: 'AcademicTasks',

  data() {

    return {

      tasks: [],
      conflicts: [],

      form: {
        taskType: 'ASSIGNMENT',
        courseName: '',
        title: '',
        description: '',
        dueDate: '',
        startTime: '',
        endTime: '',
        priority: 'MEDIUM'
      },

      typeFilter: 'ALL',
      priorityFilter: 'ALL',

      editingId: null,
      loading: true,
      saving: false,
      successMessage: '',
      errorMessage: ''

    }

  },

  computed: {

    filteredTasks() {

      return this.tasks.filter(task => {

        const matchesType =
          this.typeFilter === 'ALL' ||
          task.taskType === this.typeFilter

        const matchesPriority =
          this.priorityFilter === 'ALL' ||
          task.priority === this.priorityFilter

        return matchesType && matchesPriority

      })

    }

  },

  watch: {

    'form.taskType'(newType) {

      if (newType === 'ASSIGNMENT') {
        this.form.endTime = ''
      }

    }

  },

  mounted() {

    this.loadData()

  },

  methods: {

    async loadData() {

      this.loading = true

      try {

        const [taskResponse, conflictResponse] =
          await Promise.all([
            AcademicTaskService.getAll(),
            ConflictService.getAll()
          ])

        this.tasks = taskResponse.data

        this.conflicts = conflictResponse.data.filter(
          conflict =>
            conflict.firstItem?.type === 'EXAM' ||
            conflict.secondItem?.type === 'EXAM'
        )

      } catch (error) {

        this.handleError(error)

      } finally {

        this.loading = false

      }

    },

    async saveTask() {

      this.errorMessage = ''
      this.successMessage = ''

      if (
        this.form.taskType === 'EXAM' &&
        this.form.endTime &&
        !this.form.startTime
      ) {

        this.errorMessage =
          'Enter an exam start time before entering an end time.'

        return

      }

      if (
        this.form.taskType === 'EXAM' &&
        this.form.startTime &&
        this.form.endTime &&
        this.form.endTime <= this.form.startTime
      ) {

        this.errorMessage =
          'Exam end time must be after start time.'

        return

      }

      const payload = {

        taskType: this.form.taskType,
        courseName: this.form.courseName,
        title: this.form.title,
        description: this.form.description,
        dueDate: this.form.dueDate,

        startTime: this.form.startTime || null,

        endTime:
          this.form.taskType === 'EXAM'
            ? this.form.endTime || null
            : null,

        priority: this.form.priority

      }

      this.saving = true

      try {

        if (this.editingId) {

          await AcademicTaskService.update(
            this.editingId,
            payload
          )

          this.successMessage =
            'Academic task updated successfully!'

        } else {

          await AcademicTaskService.create(payload)

          this.successMessage =
            'Academic task added successfully!'

        }

        this.resetForm()

        await this.loadData()

      } catch (error) {

        this.handleError(error)

      } finally {

        this.saving = false

      }

    },

    editTask(item) {

      this.editingId = item.id

      this.form = {

        taskType: item.taskType,
        courseName: item.courseName,
        title: item.title,
        description: item.description || '',
        dueDate: item.dueDate,
        startTime: this.formatTime(item.startTime),
        endTime: this.formatTime(item.endTime),
        priority: item.priority || 'MEDIUM'

      }

      this.errorMessage = ''
      this.successMessage = ''

      window.scrollTo({
        top: 0,
        behavior: 'smooth'
      })

    },

    async deleteTask(item) {

      const confirmed = window.confirm(
        `Are you sure you want to delete "${item.title}"?`
      )

      if (!confirmed) {
        return
      }

      this.saving = true
      this.errorMessage = ''
      this.successMessage = ''

      try {

        await AcademicTaskService.delete(item.id)

        if (this.editingId === item.id) {
          this.resetForm()
        }

        this.successMessage =
          'Academic task deleted successfully!'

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
        taskType: 'ASSIGNMENT',
        courseName: '',
        title: '',
        description: '',
        dueDate: '',
        startTime: '',
        endTime: '',
        priority: 'MEDIUM'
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

.form-grid,
.filter-grid {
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
textarea,
select {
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
textarea:focus,
select:focus {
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
  margin-bottom: 20px;
}

.section-heading h2 {
  margin: 0;
}

.count {
  background: #f3e8ff;
  color: #7e22ce;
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

.type-label,
.priority-label {
  display: inline-block;
  padding: 6px 10px;
  border-radius: 6px;
  font-size: 11px;
  font-weight: bold;
}

.assignment {
  background: #f3e8ff;
  color: #7e22ce;
}

.exam {
  background: #ffedd5;
  color: #c2410c;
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

  .form-grid,
  .filter-grid {
    grid-template-columns: 1fr;
  }

}

</style>