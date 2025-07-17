<template>
  <div class="tool-card" @click="handleCardClick">
    <img :src="getImageUrl(tool.image)" :alt="tool.name" class="tool-image" />
    <div class="tool-content">
      <h3 class="tool-name">
        {{ tool.name }}
        <!-- 如果是链接，显示一个箭头，增加可辨识度 -->
        <span v-if="tool.link && !tool.details">→</span>
      </h3>
      <p class="tool-description">{{ tool.description }}</p>
      <div class="tool-tags">
        <span v-for="tag in tool.tags" :key="tag" class="tag">{{ tag }}</span>
      </div>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  tool: {
    type: Object,
    required: true,
  },
})

// 定义组件可以发出的事件
const emit = defineEmits(['show-details'])

/**
 * 卡片点击事件的统一处理器
 */
const handleCardClick = () => {
  // 优先检查是否有 details 对象，如果有，就触发弹窗事件
  if (props.tool.details) {
    emit('show-details', props.tool)
  }
  // 否则，如果它有 link，就执行链接跳转
  else if (props.tool.link) {
    // 在新标签页中打开链接，这是外部链接的最佳实践
    window.open(props.tool.link, '_blank', 'noopener,noreferrer')
  }
  // 如果两者都没有，点击将不执行任何操作
}

const getImageUrl = (imagePath) => {
  // 添加一个安全检查，如果路径不存在，就返回空字符串，避免报错
  if (!imagePath) {
    return ''
  }

  // 从路径中提取文件名
  const fileName = imagePath.split('/').pop()

  // 使用动态导入，让Vite在构建时处理
  const imageModules = import.meta.glob('../assets/images/*.png', { eager: true })
  const imagePathKey = `../assets/images/${fileName}`

  if (imageModules[imagePathKey]) {
    return imageModules[imagePathKey].default
  }

  // 如果找不到，返回原始路径
  return imagePath
}
</script>

<style scoped>
/* 样式与之前版本基本一致，只是确保 cursor: pointer 在根元素上 */
.tool-card {
  background-color: #fff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  display: flex;
  flex-direction: column;
  height: 100%;
  cursor: pointer; /* 让鼠标悬停时显示手型光标 */
}

.tool-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
}

.tool-image {
  width: 100%;
  height: 180px; /* 可以根据你的设计调整高度 */
  object-fit: cover;
  border-bottom: 1px solid #f0f0f0;
  background-color: #f0f0f0;
}

.tool-content {
  padding: 16px;
  flex-grow: 1;
  display: flex;
  flex-direction: column;
}

.tool-name {
  font-size: 18px;
  font-weight: 600;
  margin: 0 0 8px 0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.tool-name span {
  color: #999;
  transition: transform 0.3s ease;
}

.tool-card:hover .tool-name span {
  transform: translateX(5px);
}

.tool-description {
  font-size: 14px;
  color: #666;
  margin: 0 0 16px 0;
  flex-grow: 1;
  line-height: 1.5;
}

.tool-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-top: auto; /* 让标签始终在底部 */
}

.tag {
  background-color: #f0f5ff;
  color: #4a90e2;
  font-size: 12px;
  padding: 4px 8px;
  border-radius: 6px;
  border: 1px solid #d9e8ff;
}
</style>
