<!--
 * @Author: 这货不是酷盖
 * @Date: 2025/1/14 16:41
 * @LastEditors: 这货不是酷盖
 * @LastEditTime: 2025/1/14 16:41
 * @FilePath: NoDataCard.vue
 * @Description:
-->
<template >
  <div class="no-warehouse-card">
    <img
      v-if="image"
      :style="{ width: imageWidth, height: imageHeight }"
      class="no-warehouse-image"
      :src="image"
      alt="No Warehouse"
    />

    <!-- 标题 -->
    <h2>{{ title }}</h2>

    <!-- 描述文案 -->
    <p v-if="description">{{ description }}</p>

    <!-- 按钮（可选） -->
    <button
      v-if="buttonText"
      class="button-white"
      @click="onButtonClick"
    >
      {{ buttonText }}
    </button>
  </div>
</template>

<script lang="ts" setup>
defineOptions({ name: "NoDataCard" });

const props = defineProps({
  /**
   * 主标题，如“没有带有错误的仓库”
   */
  title: {
    type: String,
    default: '暂无仓库'
  },
  /**
   * 描述文案
   */
  description: {
    type: String,
    default: ''
  },
  /**
   * 按钮文字，不传或为空时可不显示按钮
   */
  buttonText: {
    type: String,
    default: ''
  },
  /**
   * 图片地址，可以是本地/assets 也可以是网络图片
   */
  image: {
    type: String,
    default: ''
  },
  /**
   * 图片宽度，支持传入具体的数字或者百分比等
   */
  imageWidth: {
    type: [String, Number],
    default: '180px' // 默认宽度
  },
  /**
   * 图片高度，支持传入具体的数字或者百分比等
   */
  imageHeight: {
    type: [String, Number],
    default: 'auto' // 默认高度自动
  }
})

const emits = defineEmits(['buttonClick'])

function onButtonClick() {
  emits('buttonClick')
}
</script>

<style scoped>
.no-warehouse-card {
  width: 100%;
  height: 480px;
  background-color: #f5faff;
  border-radius: 8px;
  margin: 20px auto;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.no-warehouse-image {
  width: 180px;
  height: 180px;
}

h2 {
  font-size: 1.3em;
  margin: 8px 0;
}

p {
  font-size: 1em;
  margin: 0;
  padding-bottom: 10px;
}

.button-white {
  margin-top: 10px;
  background-color: #e6e9f0;
  color: #007bff;
  font-weight: bold;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s, transform 0.1s;
  user-select: none;
  border: transparent;
  padding: 10px;
}

.button-white:hover {
  background-color: #c4c8d3;
}

.button-white:active {
  background-color: #a8acb8;
  transform: scale(0.95);
}
</style>
