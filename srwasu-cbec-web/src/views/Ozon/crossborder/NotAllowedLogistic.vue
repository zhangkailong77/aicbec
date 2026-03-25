<template>
  <div class="not-allowed-logistic">
    <div class="image-container">
      <img src="@/assets/imgs/ozon/warning.png" alt="手握旗子" />
    </div>
    <h1 class="title">现在设置物流还为时过早</h1>
    <p class="subtitle">
      如果您想要开始使用该部分，请填写公司详细信息，
      通过验证并签署要约协议
    </p>
    <button class="button" @click="handleSetting">转到设置</button>
  </div>
</template>

<script setup>
import { useRouter } from "vue-router";

const router = useRouter();

const handleSetting = () => {
  router.push("/settings");
};
</script>

<style scoped>
.not-allowed-logistic {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 84vh;
  text-align: center;
  background-color: #fff;
}

.image-container img {
  max-width: 200px;
  margin-bottom: 24px;
}

.title {
  font-size: 24px;
  font-weight: bold;
  color: #222;
  margin-bottom: 16px;
}

.subtitle {
  font-size: 16px;
  color: #666;
  line-height: 1.5;
  margin-bottom: 24px;
}

.button {
  background-color: #007bff;
  color: #fff;
  font-size: 16px;
  font-weight: bold;
  padding: 10px 20px;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.button:hover {
  background-color: #0056b3;
}
</style>
