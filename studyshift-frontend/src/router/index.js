import { createRouter, createWebHistory } from 'vue-router'

import Login from '../views/Login.vue'
import Register from '../views/Register.vue'
import Dashboard from '../views/Dashboard.vue'
import Classes from '../views/Classes.vue'
import WorkShifts from '../views/WorkShifts.vue'
import AcademicTasks from '../views/AcademicTasks.vue'
import Schedule from '../views/Schedule.vue'
import Workload from '../views/Workload.vue'

import AuthService from '../services/AuthService.js'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },

  {
    path: '/login',
    name: 'Login',
    component: Login
  },

  {
    path: '/register',
    name: 'Register',
    component: Register
  },

  {
    path: '/dashboard',
    name: 'Dashboard',
    component: Dashboard,
    meta: {
      requiresAuth: true
    }
  },

  {
    path: '/classes',
    name: 'Classes',
    component: Classes,
    meta: {
      requiresAuth: true
    }
  },

  {
    path: '/work-shifts',
    name: 'WorkShifts',
    component: WorkShifts,
    meta: {
      requiresAuth: true
    }
  },

  {
    path: '/academic-tasks',
    name: 'AcademicTasks',
    component: AcademicTasks,
    meta: {
      requiresAuth: true
    }
  },

  {
    path: '/schedule',
    name: 'Schedule',
    component: Schedule,
    meta: {
      requiresAuth: true
    }
  },

  {
    path: '/workload',
    name: 'Workload',
    component: Workload,
    meta: {
      requiresAuth: true
    }
  },

  {
    path: '/:pathMatch(.*)*',
    redirect: '/login'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// Protect private pages

router.beforeEach(async (to) => {

  if (to.meta.requiresAuth) {

    try {

      await AuthService.getCurrentUser()

      return true

    } catch (error) {

      return '/login'

    }
  }

  return true
})

export default router