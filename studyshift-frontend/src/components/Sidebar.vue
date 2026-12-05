<template>
  <aside class="sidebar">

    <div class="brand">
      <span class="logo">🎓</span>
      <h2>StudyShift Balance</h2>
      <p>Student Management System</p>
    </div>

    <div class="menu-heading">WORKSPACE</div>

    <nav class="navigation">

      <router-link to="/dashboard">
        <span>🏠</span> Dashboard
      </router-link>

      <router-link to="/classes">
        <span>🎓</span> Class Schedule
      </router-link>

      <router-link to="/work-shifts">
        <span>💼</span> Work Shifts
      </router-link>

      <router-link to="/academic-tasks">
        <span>📝</span> Academic Tasks
      </router-link>

      <router-link to="/schedule">
        <span>📅</span> Combined Calendar
      </router-link>

      <router-link to="/workload">
        <span>📊</span> Workload Analysis
      </router-link>

    </nav>

    <div class="bottom-section">

      <div v-if="errorMessage" class="error-message">
        {{ errorMessage }}
      </div>

      <button
        class="logout-btn"
        @click="logout"
        :disabled="loading"
      >
        {{ loading ? 'Logging out...' : '↪ Log Out' }}
      </button>

      <p class="footer">
        Study smarter. Stay balanced.
      </p>

    </div>

  </aside>
</template>

<script>
import AuthService from '../services/AuthService.js'

export default {
  name: 'Sidebar',

  data() {
    return {
      loading: false,
      errorMessage: ''
    }
  },

  methods: {

    async logout() {

      this.loading = true
      this.errorMessage = ''

      try {

        await AuthService.logout()

        await this.$router.replace('/login')

      } catch (error) {

        if (error.response?.status === 401) {
          await this.$router.replace('/login')
        } else {
          this.errorMessage =
            'Unable to log out. Please try again.'
        }

      } finally {

        this.loading = false

      }
    }
  }
}
</script>

<style scoped>

.sidebar {
  width: 250px;
  height: 100vh;
  position: sticky;
  top: 0;
  background: #0f172a;
  color: white;
  display: flex;
  flex-direction: column;
  padding: 25px 18px;
  box-sizing: border-box;
  overflow-y: auto;
}

.brand {
  text-align: center;
  padding-bottom: 25px;
  border-bottom: 1px solid #334155;
}

.logo {
  font-size: 38px;
}

.brand h2 {
  font-size: 19px;
  margin: 12px 0 8px;
}

.brand p {
  color: #94a3b8;
  font-size: 11px;
}

.menu-heading {
  color: #94a3b8;
  font-size: 11px;
  font-weight: bold;
  letter-spacing: 1.5px;
  margin: 28px 12px 15px;
}

.navigation {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.navigation a {
  display: flex;
  align-items: center;
  gap: 12px;
  text-decoration: none;
  color: #cbd5e1;
  padding: 13px 12px;
  border-radius: 8px;
  font-size: 14px;
  transition: 0.2s;
}

.navigation a:hover {
  background: #1e293b;
  color: white;
}

.navigation a.router-link-active {
  background: #2563eb;
  color: white;
}

.bottom-section {
  margin-top: auto;
  padding-top: 25px;
}

.logout-btn {
  width: 100%;
  border: 1px solid #475569;
  background: #1e293b;
  color: white;
  border-radius: 8px;
  padding: 13px;
  font-size: 14px;
  font-weight: bold;
  cursor: pointer;
}

.logout-btn:hover {
  background: #b91c1c;
}

.logout-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.footer {
  color: #94a3b8;
  text-align: center;
  font-size: 11px;
  margin-top: 20px;
}

.error-message {
  color: #fca5a5;
  font-size: 12px;
  margin-bottom: 12px;
}

</style>