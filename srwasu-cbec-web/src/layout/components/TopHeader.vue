<template>
  <div class="top-header-cls">
    <div class="top-header-logo">
      <img src="@/assets/imgs/logo.png" />
      {{ title }}
    </div>
    <Menu class="h-[var(--top-tool-height)] px-10px" style="width: 600px" />
    <!-- <ToolHeader /> -->
    <UserInfo />
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useAppStore } from '@/store/modules/app'

import { Menu } from '@/layout/components/Menu'
// import ToolHeader from './ToolHeader.vue'
import { UserInfo } from '@/layout/components/UserInfo'

defineOptions({ name: 'TopHeader' })

const appStore = useAppStore()
// logo
const logo = computed(() => appStore.logo)
// title
const title = computed(() => appStore.getTitle)
</script>

<style scoped lang="less">
.top-header-cls {
  background: #050505;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 100px;
}

.top-header-logo {
  color: #fff;
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: bold;

  >img {
    width: 40px;
    height: 40px;
    margin-right: 10px;
  }
}
</style>
