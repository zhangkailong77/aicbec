<template>
    <div class="tool-list-container">
        <div class="list-header">
            <!-- 
        核心改动：移除了 $t() 函数，直接显示从 props 传来的 title 字符串。
      -->
            <h2>{{ title }}</h2>
            <span>更新时间: {{ updateTime }}</span>
        </div>
        <div class="tool-grid">
            <ToolCard v-for="tool in tools" :key="tool.id" :tool="tool" />
        </div>
    </div>
</template>

<script setup>
// Script 部分不需要任何改动，它本身就和 i18n 无关
import ToolCard from './ToolCard.vue';

defineProps({
    title: {
        type: String,
        required: true
    },
    updateTime: {
        type: String,
        required: true
    },
    tools: {
        type: Array,
        required: true
    }
});
</script>

<style scoped>
/* 样式部分也不需要改动 */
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
    font-size: 24px;
    font-weight: 600;
    color: #333;
}

.list-header span {
    margin-left: 16px;
    font-size: 14px;
    color: #999;
}

.tool-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
    gap: 24px;
}
</style>