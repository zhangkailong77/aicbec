<template>
  <div class="lang-switcher">
    <el-dropdown trigger="click" @command="setLocale" popper-class="custom-dropdown-menu">
      
      <span class="el-dropdown-link solid-style-btn">
        <!-- 核心修改：替换为 IconPark 的图标 -->
        <el-icon class="lang-icon">
          <IIconParkOutlineTranslation />
        </el-icon>
        
        <span>{{ currentLanguageName }}</span>
        
        <el-icon class="el-icon--right"><IEpArrowDown /></el-icon>
      </span>
      
      <template #dropdown>
        <el-dropdown-menu>
          <el-dropdown-item 
            v-for="lang in supportedLanguages" 
            :key="lang.code" 
            :command="lang.code"
            :disabled="locale === lang.code"
          >
            {{ lang.name }}
          </el-dropdown-item>
        </el-dropdown-menu>
      </template>
    </el-dropdown>
  </div>
</template>

<script setup>
// ... script 部分代码保持不变 ...
import { computed } from 'vue';
import { useI18n } from 'vue-i18n';
const { t, locale } = useI18n();
const supportedLanguages = [
  { code: 'zh', name: t('common.lang_zh') },
  { code: 'en', name: t('common.lang_en') },
  { code: 'th', name: t('common.lang_th') },
  { code: 'vi', name: t('common.lang_vi') },
  { code: 'ms', name: t('common.lang_ms') },
];
const currentLanguageName = computed(() => {
  const current = supportedLanguages.find(lang => lang.code === locale.value);
  return current ? current.name : 'Language';
});
const setLocale = (langCode) => { locale.value = langCode; };
</script>

<style>
/* 
  核心修改：这部分样式需要是全局的（不带 scoped），
  因为 ElDropdown 的菜单是挂载在 body 下的，
  scoped 样式无法穿透。
*/
.el-popper.is-light.custom-dropdown-menu {
  /* 玻璃效果 */
  background: rgba(255, 255, 255, 0.5) !important;
  border: 1px solid rgba(255, 255, 255, 0.3) !important;
  backdrop-filter: blur(10px) !important;
  -webkit-backdrop-filter: blur(10px) !important;
  border-radius: 12px !important;
  box-shadow: 0 8px 32px 0 rgba(0, 0, 0, 0.1) !important;
  padding: 8px !important;
}

/* 菜单项的样式 */
.custom-dropdown-menu .el-dropdown-menu__item {
  color: #1d1d1f !important; /* 深色文字，保证清晰度 */
  border-radius: 8px !important;
  transition: all 0.2s ease !important;
}

/* 菜单项悬浮时的样式 */
.custom-dropdown-menu .el-dropdown-menu__item:not(.is-disabled):hover {
  background-color: rgba(0, 0, 0, 0.1) !important;
  color: #000 !important;
}

/* 菜单项禁用时的样式 */
.custom-dropdown-menu .el-dropdown-menu__item.is-disabled {
  color: rgba(0, 0, 0, 0.3) !important;
}

/* 隐藏 Popper 的小箭头 */
.el-popper.is-light.custom-dropdown-menu .el-popper__arrow::before {
  background: transparent !important;
  border: none !important;
}
</style>

<style scoped>
.lang-switcher {
  /* position: fixed;
  top: 24px;
  right: 24px;
  z-index: 100; */
}

.solid-style-btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  padding: 8px 20px;
  font-size: 16px;
  font-weight: 500;
  background-color: #000;
  color: #fff;
  border: none;
  border-radius: 9999px;
  transition: all 0.3s ease;
}

.solid-style-btn:hover {
  background-color: #333;
  transform: scale(1.05);
}

.el-dropdown-link:focus-visible {
  outline: none;
}

.lang-icon {
  margin-right: 8px;
  font-size: 18px;
}

.el-icon--right {
  margin-left: 4px;
}
</style>