<template>
  <div class="box-card">
    <div class="content-container">
      <div class="img-container">
        <img src="@/assets/imgs/ozon/nofound.png" alt="暂无数据" />
      </div>
      <div class="text-container">
        <h3>未找到任何内容</h3>
        <p>请调整搜索条件</p>
        <el-button class="create-ad-button" @click="$emit('create-ad')">重置筛选</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
defineEmits(['create-ad']);
</script>

<style scoped>
.box-card {
  position: relative;
  display: flex;
  width: 100%;
  height: 300px;
  background-color: #f4faff;
  border-radius: 20px;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.content-container {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}


.img-container img {
  max-width: 150px;
}

.text-container {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.text-container h3 {
  margin-top: 0;
  margin-bottom: 10px;
  color: black;
}

.text-container p {
  margin-bottom: 15px;
  color: black;
}

.create-ad-button {
  height: 43px;
  padding: 10px 20px;
  font-size: 16px;
  font-weight: bold;
  color: #fff;
  cursor: pointer;
  background-color: #005bff;
  border: none;
  border-radius: 8px;
  transition: background-color 0.3s ease;
}

.create-ad-button:hover {
  background-color: #0056b3;
}
</style>