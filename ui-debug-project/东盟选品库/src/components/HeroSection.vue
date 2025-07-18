<template>
  <section class="hero-section">
    <!-- 步骤2: 动态绑定一个基于当前语言环境 (locale) 的 class -->
    <i18n-t keypath="hero.title" tag="h1" :class="`h1-lang-${locale}`">
      <template #ai_text>
        <strong class="ai-highlight">AI</strong>
      </template>
    </i18n-t>
    <!-- <p>{{ t('hero.subtitle') }}</p> -->
  </section>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

const { t, locale } = useI18n()
</script>

<style scoped>
.hero-section {
  text-align: center;
  padding: 80px 20px;
}

/* 默认样式 */
h1 {
  font-size: 48px;
  font-weight: 600;
  margin-bottom: 16px;
  color: #222;
  white-space: nowrap;
}

.ai-highlight {
  color: #4a90e2; /* 您想要的蓝色或其他颜色 */
  /* 可以添加其他样式，比如不同的字重 */
  font-weight: 800;
}

/* 步骤3: 添加针对不同语言的特定样式 */
.h1-lang-zh {
  font-size: 60px;
  font-weight: 800;
  letter-spacing: 2px; /* 为中文标题增加一点字间距 */
}

.h1-lang-en {
  font-size: 60px;
  font-weight: 700; /* 英文使用稍细的字重可能更好看 */
}

.h1-lang-ms {
  font-size: 60px;
  font-weight: 700; /* 英文使用稍细的字重可能更好看 */
}

.h1-lang-th {
  font-size: 60px;
  font-weight: 800; /* 英文使用稍细的字重可能更好看 */
}
.h1-lang-vi {
  font-size: 60px;
  font-weight: 700; /* 英文使用稍细的字重可能更好看 */
}

h1 strong {
  color: #4a90e2;
  /* 模仿Logo的蓝色 */
}

p {
  font-size: 18px;
  color: #666;
  margin-bottom: 32px;
}

input {
  width: 100%;
  padding: 16px 24px;
  font-size: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 30px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  outline: none;
  transition: border-color 0.3s;
}

input:focus {
  border-color: #4a90e2;
}

button:hover {
  background-color: #f5f5f5;
}
</style>
