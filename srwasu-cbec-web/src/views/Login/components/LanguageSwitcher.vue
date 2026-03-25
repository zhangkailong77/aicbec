<template>
  <div class="language-switcher">
    <!-- 模板简化：移除了 style 绑定，直接将文字作为按钮内容 -->
    <button
      v-for="lang in availableLanguages"
      :key="lang.code"
      class="lang-button"
      :class="{ active: locale === lang.code }"
      :aria-label="lang.name"
      @click="switchLanguage(lang.code)"
    >
      {{ lang.nativeName }}
    </button>
  </div>
</template>


<script setup>
import { ref, useAttrs, onMounted } from 'vue'
import { useRoute } from 'vue-router'

// 定义emit事件
const emit = defineEmits(['language-change'])

// 获取传递的属性
const attrs = useAttrs()


const route = useRoute()

// 获取初始语言：优先从URL参数获取，然后从localStorage获取，最后默认为'zh'
const getInitialLocale = () => {
  const urlLocale = route.query.locale
  if (urlLocale && typeof urlLocale === 'string') {
    return urlLocale
  }
  return localStorage.getItem('locale') || 'zh'
}

const locale = ref(getInitialLocale());

// 确保语言列表中包含 nativeName 用于显示
const availableLanguages = [
  { code: 'zh', name: '简体中文',  nativeName: '中文' },
  { code: 'en', name: 'English',  nativeName: 'English' },
  { code: 'th', name: 'ภาษาไทย',  nativeName: 'ไทย' },
  { code: 'vi', name: 'Tiếng Việt',  nativeName: 'Tiếng Việt' },
  { code: 'ms', name: 'Bahasa Melayu', nativeName: 'Melayu' },
];

const switchLanguage = (langCode) => {
  locale.value = langCode;
  localStorage.setItem('locale', langCode);
  // 触发事件通知父组件语言变化
  emit('language-change', langCode);
};

// 组件挂载时，如果URL中有locale参数，更新localStorage并触发事件
onMounted(() => {
  const urlLocale = route.query.locale
  if (urlLocale && typeof urlLocale === 'string' && urlLocale !== locale.value) {
    locale.value = urlLocale
    localStorage.setItem('locale', urlLocale)
    emit('language-change', urlLocale)
  }
})

// 禁用自动属性继承
defineOptions({
  inheritAttrs: false
})
</script>


<style scoped>
.language-switcher {
  display: flex;
  align-items: center;
  gap: 16px; 

  position: relative; /* 必须先设置定位，z-index 才会生效 */
  z-index: 10;      /* 设置一个较高的层级，数字越大越靠上 */
}

/* --- 样式重构：为纯文本按钮设计的全新样式 --- */
.lang-button {
  /* 1. 使用内边距代替固定宽高，让按钮尺寸自适应文字内容，更灵活 */
  padding: 8px 16px;
  
  /* 2. 基础外观：定义背景、文字颜色、边框和形状 */
  background-color: #f5f5f5; /* 浅灰色背景 */
  color: #333; /* 深色文字 */
  border: 2px solid #e0e0e0; /* 默认边框 */
  border-radius: 999px; /* 使用大圆角创建胶囊形状 */
  font-size: 14px;
  font-weight: 600;
  
  /* 3. 交互基础 */
  cursor: pointer;
  outline: none;
  transition: all 0.3s ease;
}

/* 4. 鼠标悬浮交互：保留了原有的动效，并增加了边框颜色变化 */
.lang-button:hover {
  transform: translateY(-2px); /* 向上浮动效果 */
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); /* 添加更柔和的阴影 */
  border-color: #ccc; /* 边框颜色变深 */
}

/* 5. 激活状态：当语言被选中时，样式更加突出 */
.lang-button.active {
  /* 1. 核心修改：使用线性渐变替换纯色背景 */
  background: linear-gradient(135deg, #5e72e4 0%, #825ee4 100%);
  
  /* 2. 边框设为透明，让渐变背景延伸到边缘，效果更佳 */
  border-color: transparent;
  
  /* 3. 文字颜色保持为白色，确保对比度 */
  color: #fff; 
  
  /* 4. 将阴影颜色从红色辉光改为匹配渐变的蓝色辉光 */
  box-shadow: 0 0 15px rgba(94, 114, 228, 0.6);
}


/* --- 响应式样式调整 --- */
@media (max-width: 390px) {
  .language-switcher {
    gap: 8px; 
  }

  /* 在小屏幕上，同步缩小按钮的内边距和字体大小 */
  .lang-button {
    padding: 6px 12px;
    font-size: 12px;
  }
}
</style>