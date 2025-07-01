// src/router/index.js
import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Login.vue' // 我们的首页
import Register from '../views/Register.vue' // 即将创建的报名页

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/register',
    name: 'Register',
    component: Register
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router