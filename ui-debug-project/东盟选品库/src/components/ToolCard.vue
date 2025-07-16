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
  // 假设你的图片相对于 src 目录的路径是正确的
  // 例如，如果图片在 src/assets/images/ 下，路径应该是 '../assets/images/your-image.png'
  // Vite 会自动处理这个路径
  try {
    return new URL(imagePath, import.meta.url).href
  } catch (e) {
    console.error(`图片路径无效: ${imagePath}`, e)
    return '' // 返回一个空的或者默认的占位图路径
  }
}
</script>

<style scoped>
/* 样式与之前版本基本一致，只是确保 cursor: pointer 在根元素上 */
.tool-card {
  background-color: #fff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  transition:
    transform 0.3s ease,
    box-shadow 0.3s ease;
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
