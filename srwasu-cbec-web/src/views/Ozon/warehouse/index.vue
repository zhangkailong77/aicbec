<template>
  <div class="ozon-wrap">
    <div class="ozon-page-container">

      <div class="title-container">
        <h2 class="page-title">我的仓库</h2>
        <div class="button-container">
          <span
            class="button-blue"
            :style="{ padding: '10px 16px' }"
            @click="handleCreateWarehouseClick"
          >创建仓库</span
          >
          <OzonThreeDotMenu :buttonBackgroundColor="'#f5f5f5'" :iconColor="'#0f66ff'" />
        </div>
      </div>


      <ElSkeleton v-if="isLoading" :rows="5" animated/>

      <div v-else>
        <div v-if="warehouses">

          <OzonTabsBar class="state-tabs" :tabs="tabs" v-model:selectedTab="selectedTab" />

          <NoDataCard
            v-if="filteredWarehouses.length === 0"
            :title="noDataConfig[selectedTab].title"
            :description="noDataConfig[selectedTab].description"
            :buttonText="noDataConfig[selectedTab].buttonText"
            :image="noDataConfig[selectedTab].image"
            @button-click="handleTabCardButtonClick"
          />

          <div v-else class="warehouse-list-container">
            <div v-for="(warehouse, idx) in filteredWarehouses" :key="idx" class="warehouse-item">
              <OzonWarehouseItem :warehouse="warehouse" />
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, ref, onMounted } from 'vue'
import { OzonWarehouseItem, NoDataCard } from '@/views/Ozon/warehouse/components'
import { OzonTabsBar, OzonThreeDotMenu } from '@/views/Ozon/components'
import * as OzonApi from '@/api/ozon/warehouse'
import router from "@/router";

// 图片导入
import wrongImage from '@/assets/imgs/ozon/p1.png'
import archiveImage from '@/assets/imgs/ozon/p1.png'
import activeImage from '@/assets/imgs/ozon/p2.png'
import allImage from '@/assets/imgs/ozon/p3.png'

// 仓库数据和加载状态
const warehouses = ref(null)
const isLoading = ref(true)

// 查询仓库信息
const getWarehouse = async () => {
  try {
    return await OzonApi.getWarehouses();
  } catch (error) {
    console.error('Error fetching warehouse data:', error)
    return []
  }
}

// 组件挂载时获取仓库数据
onMounted(async () => {
  isLoading.value = true
  warehouses.value = await getWarehouse()
  isLoading.value = false
})

// 当前选中的 Tab
const selectedTab = ref('active')

// 各个 Tab 的空数据配置
const noDataConfig = {
  active: {
    title: '没有活跃的仓库',
    description: '请检查处于其他状态的仓库。',
    buttonText: '前往所有仓库',
    image: activeImage
  },
  archived: {
    title: '没有已归档的仓库',
    description: '请检查处于其他状态的仓库。',
    buttonText: '转到活跃仓库',
    image: archiveImage
  },
  error: {
    title: '没有带有错误的仓库',
    description: '这里显示带有仓库、方式和商品配送错误的仓库。',
    buttonText: '转到活跃仓库',
    image: wrongImage
  },
  all: {
    title: '没有任何仓库',
    description: '目前没有任何仓库，请创建一个新的仓库。',
    buttonText: '创建仓库',
    image: allImage
  }
}

// 计算每个 Tab 对应的仓库数量
const tabCounts = computed(() => {
  const counts = {
    active: 0,
    archived: 0,
    error: 0,
    all: warehouses.value.length
  }

  warehouses.value.forEach((w) => {
    // 统计活跃仓库 (包括 draft)
    if (w.status === 'active' || w.status === 'draft') {
      counts.active += 1
    }
    // 统计档案仓库
    if (w.status === 'archived') {
      counts.archived += 1
    }
    // 统计错误仓库 (只有 status 为 active 且 isError 为 true 的仓库才算错误)
    if (w.isError && w.status === 'active') {
      counts.error += 1
    }
  })

  return counts
})

// 定义包含数量的 Tabs 数组
const tabs = computed(() => [
  { label: '活跃', value: 'active', count: tabCounts.value.active, showCount: true },
  { label: '档案', value: 'archived', count: tabCounts.value.archived, showCount: true },
  {
    label: '错误',
    value: 'error',
    count: tabCounts.value.error,
    showCount: true,
    countColor: '#d3003d',
    countTextColor: 'rgba(255,255,255,0.95)'
  },
  { label: '所有', value: 'all', count: tabCounts.value.all, showCount: true }
])

// 根据选中的 Tab 筛选仓库
const filteredWarehouses = computed(() => {
  return warehouses.value.filter((w) => {
    if (selectedTab.value === 'active') {
      return w.status === 'active' || w.status === 'draft'
    } else if (selectedTab.value === 'archived') {
      return w.status === 'archived'
    } else if (selectedTab.value === 'error') {
      return w.isError && w.status === 'active'
    } else if (selectedTab.value === 'all') {
      return true
    }
    return false
  })
})

// 处理按钮点击
function handleTabCardButtonClick() {
  if (selectedTab.value === 'active') {
    selectedTab.value = 'all';
  } else if (selectedTab.value === 'archived') {
    selectedTab.value = 'active';
  } else if (selectedTab.value === 'error') {
    selectedTab.value = 'active';
  } else if (selectedTab.value === 'all') {
    router.push({ path: '/ozonLogistics/warehouse/create' });
  }
}

function handleCreateWarehouseClick() {
  router.push({ path: '/ozonLogistics/warehouse/create' })
}
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.title-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.page-title {
  font-size: 34px;
  font-weight: bold;
  color: #1f2937;
  margin: 20px 0;
}

.button-container {
  display: flex;
  align-items: center;
}

.state-tabs {
  margin-top: 10px;
  width: auto;
  height: 44px;
}

.warehouse-list-container {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 26px;
  padding-top: 20px;
}

.warehouse-item {
  margin-bottom: 16px;
}
</style>
