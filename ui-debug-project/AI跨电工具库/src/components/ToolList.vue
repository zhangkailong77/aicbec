<template>
  <div class="tool-list-container">
    <div v-for="group in toolGroups" :key="group.id" class="tool-list">
      <div class="list-header">
        <h2>{{ t('groups.' + group.id) }}</h2>
        <span>更新时间: {{ group.updateTime }}</span>
      </div>
      <div class="tool-grid">
        <ToolCard v-for="tool in group.tools" :key="tool.id" :tool="tool" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { useI18n } from 'vue-i18n'
import ToolCard from './ToolCard.vue'

const { t } = useI18n()

defineProps({
  toolGroups: {
    type: Array,
    required: true,
  },
})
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
