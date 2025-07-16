// src/router/index.js
import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Login.vue' // 我们的首页
import Register from '../views/Register.vue' // 即将创建的报名页
import AIToolkitPage from '../views/AIToolkitPage.vue' // AI工具库页面

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home,
    meta: {} 
  },
  {
    path: '/register',
    name: 'Register',
    component: Register,
    meta: {
      hideAdminIcon: true // 这个标记会告诉 App.vue 在此页面隐藏管理员图标
    }
  },
  {
    path: '/ai-toolkit', // 为AI工具库定义一个路径
    name: 'AIToolkit',
    component: AIToolkitPage
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router