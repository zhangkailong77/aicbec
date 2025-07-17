<template>
  <!-- v-if="visible" 控制弹窗的显示与隐藏 -->
  <div v-if="visible" class="modal-overlay" @click.self="close">
    <div class="modal-content">
      <button class="close-button" @click="close">×</button>
      <!-- 弹窗标题 -->
      <div class="modal-header">
        <!-- <span class="activity-tag">活动</span> -->
        <h2>{{ content.title }}</h2>
        <!-- <p class="publish-date">发布日期: {{ content.date }}</p> -->
        <a
          v-if="content.downloadLink"
          :href="content.downloadLink"
          class="download-button"
          target="_blank"
          rel="noopener noreferrer"
          download
        >
          下载产品资料
        </a>
      </div>
      <!-- 弹窗主体内容 -->
      <div class="modal-body">
        <p>{{ content.mainText }}</p>
        <!-- 训练时间 -->
        <div class="training-section">
          <h3></h3>
          <p>{{ content.trainingTime }}</p>
        </div>
        <!-- 训练内容 -->
        <div class="training-section">
          <h3>产品特点</h3>
          <ul>
            <li v-for="item in content.trainingItems" :key="item">{{ item }}</li>
          </ul>
          <img
            v-if="content.image"
            :src="getImageUrl(content.image)"
            alt="详情图片"
            class="modal-image"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
defineProps({
  visible: {
    // 控制弹窗是否可见
    type: Boolean,
    required: true,
  },
  content: {
    // 弹窗要显示的内容
    type: Object,
    default: () => ({}),
  },
})

const emit = defineEmits(['close'])

const close = () => {
  emit('close') // 触发关闭事件
}

const getImageUrl = (path) => {
  // 添加一个安全检查，如果路径不存在，就返回空字符串，避免报错
  if (!path) {
    return ''
  }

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
/* 弹窗样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.6);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  background-color: white;
  padding: 30px;
  border-radius: 15px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
  width: 90%;
  max-width: 800px;
  position: relative;
  max-height: 90vh;
  overflow-y: auto;
  scrollbar-gutter: stable;
}

.close-button {
  position: absolute;
  top: 15px;
  right: 15px;
  background: none;
  border: none;
  font-size: 28px;
  cursor: pointer;
  color: #888;
}

.modal-header {
  text-align: center;
  margin-bottom: 20px;
}

.download-button {
  display: inline-block;
  margin-top: 15px; /* 与上方的日期保持一些间距 */
  padding: 8px 20px;
  background-color: #4a90e2; /* 使用和标签类似的蓝色 */
  color: white;
  border-radius: 6px;
  text-decoration: none; /* 移除 a 标签的下划线 */
  font-size: 14px;
  font-weight: 500;
  transition: background-color 0.3s ease, transform 0.2s ease;
}

.download-button:hover {
  background-color: #3c7ac0; /* 鼠标悬停时颜色变深 */
  transform: translateY(-2px); /* 轻微上浮效果 */
}

.modal-body .training-section {
  margin-top: 20px;
}

.activity-tag {
  background-color: #8a2be2;
  color: white;
  padding: 5px 15px;
  border-radius: 5px;
  font-size: 14px;
  display: inline-block;
  margin-bottom: 15px;
}

.modal-header h2 {
  font-size: 24px;
  font-weight: 600;
  margin: 0 0 10px;
}

.publish-date {
  font-size: 14px;
  color: #999;
}

.modal-body .training-section {
  margin-top: 20px;
}

.modal-body h3 {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 10px;
  color: #333;
}

.modal-image {
  width: 100%;
  border-radius: 10px;
  margin-bottom: 15px;
}

.modal-body ul {
  list-style-type: none;
  padding-left: 0;
}

.modal-body ul li {
  background-color: #f9f9f9;
  padding: 10px;
  border-radius: 5px;
  margin-bottom: 8px;
  font-size: 14px;
}
</style>
