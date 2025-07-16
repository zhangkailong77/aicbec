import './assets/main.css'
import { createApp } from 'vue'
import App from './App.vue'
import { createI18n } from 'vue-i18n'

// 导入语言文件
import zh from './locales/zh.json'
import en from './locales/en.json'
import th from './locales/th.json'
import vi from './locales/vi.json'
import ms from './locales/ms.json'

// 创建 i18n 实例
const i18n = createI18n({
  legacy: false, // 使用组合式 API
  locale: 'zh', // 默认语言
  fallbackLocale: 'en', // 回退语言
  messages: {
    zh,
    en,
    th,
    vi,
    ms,
  },
})

// 创建应用实例并使用 i18n 插件
const app = createApp(App)
app.use(i18n)
app.mount('#app')
