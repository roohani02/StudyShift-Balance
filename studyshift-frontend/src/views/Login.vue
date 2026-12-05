<template>
  <div class="auth-page">
    <div class="auth-card">

      <div class="brand">
        <span class="logo">🎓</span>
        <h1>StudyShift Balance</h1>
        <p>Balance your education and work.</p>
      </div>

      <h2>Welcome back!</h2>

      <p class="subtitle">
        Log in to manage your academic and work schedule.
      </p>

      <form @submit.prevent="login">

        <div class="form-group">
          <label for="email">Email Address</label>

          <input
            id="email"
            v-model="form.email"
            type="email"
            placeholder="Enter your email"
            autocomplete="email"
            required
          />
        </div>

        <div class="form-group">
          <label for="password">Password</label>

          <input
            id="password"
            v-model="form.password"
            :type="showPassword ? 'text' : 'password'"
            placeholder="Enter your password"
            autocomplete="current-password"
            required
          />
        </div>

        <div class="password-option">
          <label>
            <input
              type="checkbox"
              v-model="showPassword"
            />
            Show password
          </label>
        </div>

        <div v-if="errorMessage" class="error-message">
          {{ errorMessage }}
        </div>

        <button type="submit" :disabled="loading">
          {{ loading ? 'Logging in...' : 'Log In' }}
        </button>

      </form>

      <p class="register-link">
        Don't have an account?
        <router-link to="/register">
          Create an account
        </router-link>
      </p>

      <div class="footer">
        Study smarter. Work better. Stay balanced.
      </div>

    </div>
  </div>
</template>

<script>
import AuthService from '../services/AuthService.js'

export default {
  name: 'Login',

  data() {
    return {
      form: {
        email: '',
        password: ''
      },

      showPassword: false,
      errorMessage: '',
      loading: false
    }
  },

  methods: {

    async login() {

      this.errorMessage = ''
      this.loading = true

      try {

        await AuthService.login(this.form)

        this.form.password = ''

        await this.$router.push('/dashboard')

      } catch (error) {

        const data = error.response?.data

        if (error.response?.status === 401) {

          this.errorMessage = 'Invalid email or password.'

        } else if (data?.message) {

          this.errorMessage = data.message

        } else if (data && typeof data === 'object') {

          this.errorMessage = Object.values(data).join(' ')

        } else {

          this.errorMessage =
            'Unable to log in. Please try again.'
        }

      } finally {

        this.loading = false

      }
    }
  }
}
</script>

<style scoped>

.auth-page {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 30px 20px;
  background: linear-gradient(135deg, #eef2ff, #ecfdf5);
  font-family: Arial, sans-serif;
  box-sizing: border-box;
}

.auth-card {
  width: 100%;
  max-width: 440px;
  background: white;
  padding: 35px;
  border-radius: 20px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
  box-sizing: border-box;
}

.brand {
  text-align: center;
  margin-bottom: 30px;
}

.logo {
  font-size: 45px;
}

.brand h1 {
  font-size: 26px;
  color: #1e3a8a;
  margin: 10px 0;
}

.brand p {
  color: #64748b;
  font-size: 14px;
}

h2 {
  color: #1e293b;
  margin-bottom: 8px;
}

.subtitle {
  color: #64748b;
  font-size: 14px;
  line-height: 1.5;
  margin-bottom: 25px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  font-size: 14px;
  font-weight: 600;
  color: #334155;
  margin-bottom: 8px;
}

.form-group input {
  width: 100%;
  padding: 12px;
  border: 1px solid #cbd5e1;
  border-radius: 8px;
  font-size: 14px;
  color: #1e293b;
  background: white;
  box-sizing: border-box;
}

.form-group input:focus {
  outline: none;
  border-color: #2563eb;
  box-shadow: 0 0 0 3px #dbeafe;
}

.password-option {
  margin-bottom: 20px;
  color: #64748b;
  font-size: 13px;
}

.password-option label {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}

button {
  width: 100%;
  padding: 13px;
  border: none;
  border-radius: 8px;
  background: #2563eb;
  color: white;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
}

button:hover {
  background: #1d4ed8;
}

button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.error-message {
  background: #fee2e2;
  color: #b91c1c;
  padding: 12px;
  border-radius: 8px;
  margin-bottom: 15px;
  font-size: 14px;
}

.register-link {
  text-align: center;
  margin-top: 22px;
  font-size: 14px;
  color: #64748b;
}

.register-link a {
  color: #2563eb;
  font-weight: 600;
  text-decoration: none;
}

.footer {
  border-top: 1px solid #e2e8f0;
  margin-top: 25px;
  padding-top: 20px;
  text-align: center;
  color: #94a3b8;
  font-size: 12px;
}

</style>