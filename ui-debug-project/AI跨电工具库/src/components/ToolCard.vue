<template>
  <!-- 
    用一个 a 标签包裹整个卡片
    :href="tool.link" - 将链接地址绑定到我们新加的 link 属性上
    target="_blank" - 让链接在新标签页中打开，这是外部链接的最佳实践
    rel="noopener noreferrer" - 使用 target="_blank" 时的安全措施
    class="card-link-wrapper" - 我们会用这个 class 来移除 a 标签的默认样式
  -->
  <a :href="tool.link" target="_blank" rel="noopener noreferrer" class="card-link-wrapper">
    <div class="tool-card">
      <img :src="getImageUrl(tool.image)" :alt="tool.name" class="tool-image" />
      <div class="tool-content">
        <h3 class="tool-name">
          {{ tool.name }}
          <span>→</span>
        </h3>
        <p class="tool-description">{{ tool.description }}</p>
        <div class="tool-tags">
          <span v-for="tag in tool.tags" :key="tag" class="tag">{{ tag }}</span>
        </div>
      </div>
    </div>
  </a>
</template>

<script setup>
// script 部分不需要任何改动
defineProps({
  tool: {
    type: Object,
    required: true,
  },
})

const getImageUrl = (path) => {
  // 从路径中提取文件名
  const fileName = path.split('/').pop()

  // 使用动态导入，让Vite在构建时处理
  const imageModules = import.meta.glob('../assets/images/*.png', { eager: true })
  const imagePath = `../assets/images/${fileName}`

  if (imageModules[imagePath]) {
    return imageModules[imagePath].default
  }

  // 如果找不到，返回原始路径
  return path
}
</script>

<style scoped>
/* 新增样式，移除 a 标签的默认下划线和颜色 */
.card-link-wrapper {
  text-decoration: none;
  /* 移除下划线 */
  color: inherit;
  /* 继承父元素的颜色，让卡片内文字颜色不受影响 */
  display: block;
  /* 让 a 标签像块级元素一样，可以设置宽高并占满空间 */
}

/* 原始样式保持不变 */
.tool-card {
  background-color: #fff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  /* 我们不再需要在这里设置 cursor: pointer，因为 a 标签自带 */
  display: flex;
  flex-direction: column;
  height: 100%;
  /* 让卡片填满 a 标签的高度 */
}

.tool-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
}

.tool-image {
  width: 100%;
  height: 180px;
  object-fit: cover;
  border-bottom: 1px solid #f0f0f0;
  background-color: #f0f0f0;
}

/* ... 其他样式保持不变 ... */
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