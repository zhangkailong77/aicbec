<template>
  <div class="language-switcher" v-bind="attrs">
    <button
      v-for="lang in availableLanguages"
      :key="lang.code"
      class="lang-button"
      :class="{ active: locale === lang.code }"
      :aria-label="lang.name"
      @click="switchLanguage(lang.code)"
      :style="{ backgroundImage: 'url(' + lang.flag + ')' }"
    >
      <!-- 新增的文字区域，用于覆盖在背景图之上 -->
      <span class="name-section">
        {{ lang.nativeName }}
      </span>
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

// 从 assets 导入国旗图片
import cnFlag from '@/assets/imgs/language/cn.png';
import usFlag from '@/assets/imgs/language/us.png';
import thFlag from '@/assets/imgs/language/th.png';
import vnFlag from '@/assets/imgs/language/vn.png';
import myFlag from '@/assets/imgs/language/my.png';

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
  { code: 'zh', name: '简体中文', flag: cnFlag, nativeName: '中文' },
  { code: 'en', name: 'English', flag: usFlag, nativeName: 'English' },
  { code: 'th', name: 'ภาษาไทย', flag: thFlag, nativeName: 'ไทย' },
  { code: 'vi', name: 'Tiếng Việt', flag: vnFlag, nativeName: 'Tiếng Việt' },
  { code: 'ms', name: 'Bahasa Melayu', flag: myFlag, nativeName: 'Melayu' },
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
/* 外部容器样式保持不变 */
.language-switcher {
  display: flex;
  align-items: center;
  gap: 16px;
  /* 可以根据喜好调整按钮间距 */
}

/* --- 核心修改部分 --- */
.lang-button {
  /* 1. 设置尺寸和基础布局 */
  width: 84px;
  /* 按钮宽度 */
  height: 62px;
  /* 按钮高度 */
  border-radius: 14px;
  /* 按钮的圆角 */
  padding: 0;
  border: 2px solid transparent;
  cursor: pointer;
  outline: none;
  transition: all 0.3s ease;

  /* 2. 关键：为背景图和覆盖层做准备 */
  position: relative;
  /* 让内部的 .name-section 可以绝对定位 */
  overflow: hidden;
  /* 隐藏超出圆角的部分，确保整体形状正确 */

  /* 3. 背景图样式 */
  background-size: cover;
  /* 让背景图铺满整个按钮 */
  background-position: center;
  /* 让背景图居中显示 */
}

.lang-button:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 18px rgba(0, 0, 0, 0.2);
}

.lang-button.active {
  border-color: #ee220b;
  /* 激活时的红色边框 */
  box-shadow: 0 0 15px rgba(218, 32, 11, 0.8);
}

/* 新增：文字区域的样式 */
.name-section {
  /* 1. 定位在按钮底部 */
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  /* 宽度撑满整个按钮 */
  height: 26px;
  /* 文字区域的高度 */

  /* 2. 外观样式 */
  background-color: #f5f5f5;
  /* 纯色背景，类似图片中的效果 */
  color: #333;
  font-size: 14px;
  font-weight: 600;

  /* 3. 关键：只设置底部圆角，与父按钮的圆角匹配 */
  border-radius: 0 0 12px 12px;

  /* 4. 文本居中 */
  display: flex;
  justify-content: center;
  align-items: center;
}
</style>