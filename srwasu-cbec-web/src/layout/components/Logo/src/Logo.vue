<!--
 * @Author: lijiangdong
 * @Date: 2024-03-03 11:36:17
 * @LastEditTime: 2024-03-05 11:18:55
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\layout\components\Logo\src\Logo.vue
 * @Description: new js file
-->

<script lang="ts" setup>
import { computed, onMounted, ref, unref, watch } from 'vue'
import { useAppStore } from '@/store/modules/app'
import { useDesign } from '@/hooks/web/useDesign'

defineOptions({ name: 'Logo' })

const { getPrefixCls } = useDesign()

const prefixCls = getPrefixCls('logo')

const appStore = useAppStore()

const show = ref(false)

const title = computed(() => appStore.getTitle)

const layout = computed(() => appStore.getLayout)

const collapse = computed(() => appStore.getCollapse)

onMounted(() => {
  if (unref(collapse)) show.value = false
})

watch(
  () => collapse.value,
  (collapse: boolean) => {
    if (unref(layout) === 'topLeft' || unref(layout) === 'cutMenu') {
      show.value = true
      return
    }
    if (!collapse) {
      setTimeout(() => {
        show.value = !collapse
      }, 400)
    } else {
      show.value = !collapse
    }
  }
)

watch(
  () => layout.value,
  (layout) => {
    if (layout === 'top' || layout === 'cutMenu') {
      show.value = true
    } else {
      if (unref(collapse)) {
        show.value = false
      } else {
        show.value = true
      }
    }
  }
)
</script>

<template>
  <div>
    <!-- <router-link :class="[
      prefixCls,
      layout !== 'classic' ? `${prefixCls}__Top` : '',
      'flex !h-[var(--logo-height)] items-center cursor-pointer pl-8px relative decoration-none overflow-hidden'
    ]" to="/index">
      <img class="h-[calc(var(--logo-height)-10px)] w-[calc(var(--logo-height)-10px)]" src="@/assets/imgs/logo.png" />
      <div v-if="show" :class="[
        'ml-10px text-16px font-700',
        {
        
 'text-[var(--logo-title-text-color)]': layout === 'classic',
          'text-[var(--top-header-text-color)]':
            layout === 'topLeft' || layout === 'top' || layout === 'cutMenu'
        }
      ]">
        {{ title }}
      </div>
    </router-link> -->
    <div
:class="[
      prefixCls,
      layout !== 'classic' ? `${prefixCls}__Top` : '',
      'flex !h-[var(--logo-height)] items-center cursor-pointer pl-8px relative decoration-none overflow-hidden'
    ]" to="/index">
      <!-- <img class="h-[calc(var(--logo-height)-10px)] w-[calc(var(--logo-height)-10px)]" src="@/assets/imgs/logo.png" /> -->
      <!-- <img class="h-[calc(var(--logo-height)-10px)]" src="@/assets/imgs/logo.png" /> -->
      <!-- <img class="h-[calc(var(--logo-height)-20px)]" src="@/assets/imgs/login-title.png" /> -->
      <!-- <div
v-if="show" :class="[
        'ml-10px text-16px font-700',
        {
          'text-[var(--logo-title-text-color)]': layout === 'classic',
          'text-[var(--top-header-text-color)]':
            layout === 'topLeft' || layout === 'top' || layout === 'cutMenu'
        }
      ]">
        {{ title }}
      </div> -->
    </div>
  </div>
</template>
