<template>
  <div class="auth-page">
    <div class="auth-card">

      <div class="brand">
        <span class="logo">🎓</span>
        <h1>StudyShift Balance</h1>
        <p>Balance your education and work.</p>
      </div>

      <h2>Create your account</h2>
      <p class="subtitle">
        Start organizing your academic and work responsibilities.
      </p>

      <form @submit.prevent="register">

        <div class="form-group">
          <label>Full Name</label>
          <input
            v-model="form.name"
            type="text"
            placeholder="Enter your full name"
            maxlength="255"
            required
          />
        </div>

        <div class="form-group">
          <label>Email Address</label>
          <input
            v-model="form.email"
            type="email"
            placeholder="Enter your email"
            maxlength="255"
            required
          />
        </div>

        <div class="form-group">
          <label>Password</label>
          <input
            v-model="form.password"
            type="password"
            placeholder="Create a password"
            minlength="8"
            maxlength="64"
            required
          />

          <small>
            At least 8 characters, including uppercase,
            lowercase and a number.
          </small>
        </div>

        <div class="form-group">
          <label>Confirm Password</label>
          <input
            v-model="confirmPassword"
            type="password"
            placeholder="Confirm your password"
            required
          />
        </div>

        <div v-if="errorMessage" class="error-message">
          {{ errorMessage }}
        </div>

        <div v-if="successMessage" class="success-message">
          {{ successMessage }}
        </div>

        <button type="submit" :disabled="loading">
          {{ loading ? 'Creating account...' : 'Create Account' }}
        </button>

      </form>

      <p class="login-link">
        Already have an account?
        <router-link to="/login">Log in</router-link>
      </p>

    </div>
  </div>
</template>

<script>
import AuthService from '../services/AuthService.js'

export default {
  name: 'Register',

  data() {
    return {
      form: {
        name: '',
        email: '',
        password: ''
      },

      confirmPassword: '',
      errorMessage: '',
      successMessage: '',
      loading: false
    }
  },

  methods: {
    async register() {

      this.errorMessage = ''
      this.successMessage = ''

      if (this.form.password !== this.confirmPassword) {
        this.errorMessage = 'Passwords do not match.'
        return
      }

      this.loading = true

      try {

        const response = await AuthService.register(this.form)

        this.successMessage = response.data.message

        this.form = {
          name: '',
          email: '',
          password: ''
        }

        this.confirmPassword = ''

        this.$router.push('/login')

      } catch (error) {

        const data = error.response?.data

        if (data?.message) {
          this.errorMessage = data.message

        } else if (data && typeof data === 'object') {
          this.errorMessage = Object.values(data).join(' ')

        } else {
          this.errorMessage =
            'Registration failed. Please try again.'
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
  margin-bottom: 25px;
}

.logo {
  font-size: 40px;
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
  margin-bottom: 18px;
}

label {
  display: block;
  font-size: 14px;
  font-weight: 600;
  color: #334155;
  margin-bottom: 8px;
}

input {
  width: 100%;
  padding: 12px;
  border: 1px solid #cbd5e1;
  border-radius: 8px;
  font-size: 14px;
  color: #1e293b;
  background: white;
  box-sizing: border-box;
}

input:focus {
  outline: none;
  border-color: #2563eb;
  box-shadow: 0 0 0 3px #dbeafe;
}

small {
  display: block;
  font-size: 12px;
  color: #64748b;
  margin-top: 6px;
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

.success-message {
  background: #dcfce7;
  color: #15803d;
  padding: 12px;
  border-radius: 8px;
  margin-bottom: 15px;
}

.login-link {
  text-align: center;
  margin-top: 22px;
  font-size: 14px;
  color: #64748b;
}

.login-link a {
  color: #2563eb;
  font-weight: 600;
  text-decoration: none;
}

</style>