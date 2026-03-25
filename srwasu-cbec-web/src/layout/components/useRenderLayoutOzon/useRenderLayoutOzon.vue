<template>
  <div class="wrap">
    <!-- 第一行：头部 -->
    <div class="top-header-cls">
      <TopHeaderOzon />
    </div>

    <!-- 第二行：内容区域 -->
    <div class="content-wrapper">
      <!-- 主要内容区域：滚动区域 -->
      <div
        class="content"
        :class="[`${prefixCls}-content`, 'h-[100%]', 'w-[100%]']"
        style="transition: all var(--transition-time-02)"
      >
        <ElScrollbar
          v-loading="pageLoading"
          :native="true"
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
import { computed } from 'vue'
import { useAppStore } from '@/store/modules/app'

import AppView from '../AppView.vue'
import { ElScrollbar } from 'element-plus'
import { useDesign } from '@/hooks/web/useDesign'
import TopHeaderOzon from './TopHeaderOzon.vue'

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
</script>

<style scoped lang="less">
.wrap {
  display: flex;
  flex-direction: column;
  height: 100vh;
  background: #ffffff;
}

.top-header-cls {
  flex-shrink: 0;
}

.content-wrapper {
  display: flex;
  flex-direction: column;
  flex: 1;
  overflow: hidden;
}

.content {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: auto;
}
</style>
