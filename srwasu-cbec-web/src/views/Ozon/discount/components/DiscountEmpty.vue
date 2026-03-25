<template>
  <div class="box-card">
    <div class="content-container">
      <div class="img-container">
        <img src="@/assets/imgs/ozon/empty-basket.jpg" alt="暂无数据" />
      </div>
      <h1 class="title">无促销活动</h1>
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
  background-color: white;
  border-radius: 10px;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.content-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.img-container {
  margin-right: 20px;
}

.img-container img {
  max-width: 240px;
}

.title {
  margin-top: 20px;
  font-size: 33px;
  font-weight: bold;
}
</style>
