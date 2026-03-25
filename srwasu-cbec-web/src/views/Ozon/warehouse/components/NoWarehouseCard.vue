<!--
 * @Author: 这货不是酷盖
 * @Date: 2025/1/14 16:41
 * @LastEditors: 这货不是酷盖
 * @LastEditTime: 2025/1/14 16:41
 * @FilePath: NoWarehouseCard.vue
 * @Description:
-->
<template >
  <div class="no-warehouse-card">
    <!-- 如果传入了图片地址，就显示图片；可以根据需求设置默认图 -->
    <img
      v-if="image"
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
      class="no-warehouse-button"
      @click="onButtonClick"
    >
      {{ buttonText }}
    </button>
  </div>
</template>

<script lang="ts" setup>
defineOptions({ name: "NoWarehouseCard" });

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
    default: '' // 若不需要图片，可不传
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
  max-width: 150px;
  margin-bottom: 8px;
}

h2 {
  font-size: 1.3em;
  margin: 8px 0;
}

p {
  font-size: 1em;
  margin: 4px 0;
}

.no-warehouse-button {
  margin-top: 20px;
  padding: 10px 16px;
  background-color: rgba(84, 91, 94, 0.13);
  border: none;
  border-radius: 4px;
  color: rgb(84, 86, 255);
  cursor: pointer;
  font-weight: bold;
}
</style>
