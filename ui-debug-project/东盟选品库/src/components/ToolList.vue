<template>
  <div class="tool-list-container">
    <div v-for="group in toolGroups" :key="group.id" class="tool-list">
      <div class="list-header">
        <h2>{{ t('groups.' + group.id) }}</h2>
        <span>更新时间: {{ group.updateTime }}</span>
      </div>
      <div class="tool-grid">
        <!-- 
          关键改动 1: 
          监听从 ToolCard 组件发出的 @show-details 事件, 
          并调用 openModal 方法
        -->
        <ToolCard
          v-for="tool in group.tools"
          :key="tool.id"
          :tool="tool"
          @show-details="openModal"
        />
      </div>
    </div>

    <!-- 
      关键改动 2:
      添加 Modal 组件到模板中。
      - :visible 属性绑定到我们的状态，控制其显示/隐藏。
      - :content 属性传递需要显示的数据。
      - @close 事件监听弹窗的关闭请求。
    -->
    <Modal :visible="isModalVisible" :content="selectedToolContent" @close="closeModal" />
  </div>
</template>

<script setup>
// 关键改动 3: 引入 ref 用于创建响应式状态
import { ref } from 'vue'
import { useI18n } from 'vue-i18n'
import ToolCard from './ToolCard.vue'
// 关键改动 4: 引入我们之前创建的 Modal 组件
import Modal from './Modal.vue'

const { t } = useI18n()

defineProps({
  toolGroups: {
    type: Array,
    required: true,
  },
})

// --- 关键改动 5: 添加管理弹窗的状态和方法 ---

// 控制弹窗是否可见，默认为 false (隐藏)
const isModalVisible = ref(false)
// 存储当前被点击卡片的详细数据，用于传递给弹窗
const selectedToolContent = ref({})

/**
 * 打开弹窗的方法。
 * @param {object} toolData - 从 ToolCard 组件传递过来的 tool 对象。
 */
const openModal = (toolData) => {
  // 检查这个工具对象是否有 'details' 字段
  if (toolData && toolData.details) {
    selectedToolContent.value = toolData.details
    isModalVisible.value = true
  } else {
    // 如果没有 details，可以选择不做任何事，或在控制台给出提示
    console.warn('此卡片没有可供弹窗显示的详细内容 (details)。')
  }
}

/**
 * 关闭弹窗的方法。
 */
const closeModal = () => {
  isModalVisible.value = false
}
</script>

<style scoped>
.tool-list-container {
  max-width: 1200px;
  margin: 40px auto;
  padding: 0 20px;
}

.list-header {
  display: flex;
  align-items: center;
  margin-bottom: 24px;
}

.list-header h2 {
  margin: 0;
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.list-header span {
  margin-left: 16px;
  font-size: 14px;
  color: #666;
}

.tool-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 24px;
  margin-bottom: 40px;
}

@media (max-width: 768px) {
  .tool-grid {
    grid-template-columns: 1fr;
  }
}
</style>
