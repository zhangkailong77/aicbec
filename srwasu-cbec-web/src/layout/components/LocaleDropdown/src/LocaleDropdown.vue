<script lang="ts" setup>
import { computed, unref } from 'vue'
import { useLocaleStore } from '@/store/modules/locale'
import { useLocale } from '@/hooks/web/useLocale'
import { propTypes } from '@/utils/propTypes'
import { useDesign } from '@/hooks/web/useDesign'

defineOptions({ name: 'LocaleDropdown' })

const { getPrefixCls } = useDesign()

const prefixCls = getPrefixCls('locale-dropdown')

defineProps({
  color: propTypes.string.def('')
})

const localeStore = useLocaleStore()

const langMap = computed(() => localeStore.getLocaleMap)

const currentLang = computed(() => localeStore.getCurrentLocale)

// 根据当前语言返回对应的图标
const currentIcon = computed(() => {
  const lang = unref(currentLang).lang
  switch (lang) {
    case 'zh-CN':
      return 'zmdi:translate' // 中文图标
    case 'en':
      return 'zmdi:translate' // 英文图标，使用相同的图标但配合文字区分
    default:
      return 'zmdi:translate'
  }
})

// 根据当前语言返回显示文本
const currentLangText = computed(() => {
  const lang = unref(currentLang).lang
  switch (lang) {
    case 'zh-CN':
      return '中文'
    case 'en':
      return 'EN'
    default:
      return '语言'
  }
})

const setLang = (lang: LocaleType) => {
  if (lang === unref(currentLang).lang) return
  // 需要重新加载页面让整个语言多初始化
  window.location.reload()
  localeStore.setCurrentLocale({
    lang
  })
  const { changeLocale } = useLocale()
  changeLocale(lang)
}
</script>

<template>
  <ElDropdown :class="prefixCls" trigger="click" @command="setLang">
    <div class="locale-dropdown-trigger">
      <Icon
        :class="$attrs.class"
        :color="color"
        :size="18"
        class="cursor-pointer !p-0"
        :icon="currentIcon"
      />
      <span class="locale-text">{{ currentLangText }}</span>
    </div>
    <template #dropdown>
      <ElDropdownMenu>
        <ElDropdownItem v-for="item in langMap" :key="item.lang" :command="item.lang">
          {{ item.name }}
        </ElDropdownItem>
      </ElDropdownMenu>
    </template>
  </ElDropdown>
</template>

<style scoped>
.locale-dropdown-trigger {
  display: flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  padding: 4px 8px;
  border-radius: 4px;
  transition: background-color 0.2s ease;
}

.locale-dropdown-trigger:hover {
  background-color: rgba(0, 0, 0, 0.05);
}

.locale-text {
  font-size: 13px;
  font-weight: 600;
  color: var(--top-header-text-color);
  text-transform: uppercase;
  letter-spacing: 0.5px;
}
</style>
