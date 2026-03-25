
import type { App } from 'vue'
import * as ElementPlusIconsVue from '@element-plus/icons-vue' // 引入 ElementPlus 图标

export const setupElementPlusIcon = (app: App<Element>) => {

  for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
  }
}
