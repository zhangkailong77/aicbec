<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 09:24:31
 * @LastEditTime: 2024-01-12 09:22:34
 * @LastEditors: Please set LastEditors
 * @Reference: 
-->
<template>
  <div>
    <div
      class="relative flex items-center bg-[var(--top-header-bg-color)] layout-border__bottom dark:bg-[var(--el-bg-color)]"
    >
      <TopHeader @change="(e) => changeMenu(e)" />
    </div>
    <div
      class="absolute left-0 top-[var(--logo-height)+1px] h-[calc(100%-1px-var(--logo-height))] w-full flex"
    >
      <SideMenu :menuData="refSideMenu" class="relative layout-border__right !h-full" />
      <div
        :class="[
          `${prefixCls}-content`,
          'h-[100%]',
          {
            'w-[calc(100%-var(--left-menu-min-width))] left-[var(--left-menu-min-width)]': collapse,
            'w-[calc(100%-var(--left-menu-max-width))] left-[var(--left-menu-max-width)]': !collapse
          }
        ]"
        style="transition: all var(--transition-time-02)"
      >
        <ElScrollbar
          v-loading="pageLoading"
          :class="[
            `${prefixCls}-content-scrollbar`,
            {
              '!h-[calc(100%-var(--tags-view-height))] mt-[calc(var(--tags-view-height))]':
                fixedHeader && tagsView
            }
          ]"
        >
          <AppView />
        </ElScrollbar>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { useAppStore } from '@/store/modules/app'
// import SideMenu from './Menu.vue'
import SideMenu from './Menu.vue'
import AppView from '../AppView.vue'
// import ToolHeader from './ToolHeader.vue'

import { ElScrollbar } from 'element-plus'
import { useDesign } from '@/hooks/web/useDesign'

import TopHeader from './TopHeaderAliExpress.vue'

const { getPrefixCls } = useDesign()

const prefixCls = getPrefixCls('layout')

const appStore = useAppStore()

const pageLoading = computed(() => appStore.getPageLoading)

// 标签页
const tagsView = computed(() => appStore.getTagsView)

// 菜单折叠
const collapse = computed(() => appStore.getCollapse)

// 固定头部
const fixedHeader = computed(() => appStore.getFixedHeader)

// 侧边菜单
const refSideMenu = ref([])
const changeMenu = (menu: any) => {
  refSideMenu.value = menu
}
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}
:deep(.el-scrollbar__view) {
  > section {
    padding: 20px 40px;
  }
}
</style>
