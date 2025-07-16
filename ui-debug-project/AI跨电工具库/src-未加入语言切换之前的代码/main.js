import './assets/main.css'

import { createApp } from 'vue'
import App from './App.vue'

// 直接创建应用实例并挂载，没有中间的 app.use() 步骤
createApp(App).mount('#app')

// 或者写成更易读的格式：
// const app = createApp(App)
// app.mount('#app')