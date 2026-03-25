<template>
  <div class="box-card">
    <div class="content-container">
      <div class="img-container">
        <img src="@/assets/imgs/ozon/blank.png" alt="暂无数据" />
      </div>
      <div class="text-container">
        <h3>还未设置推广活动</h3>
        <p>点击“创建广告活动”按钮，设置推广活动</p>
        <el-button class="create-ad-button" @click="$emit('create-ad')">创建广告活动</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
defineEmits(['create-ad']);
</script>

<style scoped>
.box-card {
  display: flex;
  width: 85%;
  height: 300px;
  margin-top: 2%;
  margin-left: 8%;
  background-color: #f7f9fe;
  border-radius: 10px;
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

.img-container {
  margin-right: 20px;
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