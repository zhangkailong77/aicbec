<template>
  <div class="discount-container">
    <h1 class="title">促销活动</h1>
    <!-- 控制栏 -->
    <DiscountControls />
  </div>
</template>

<script setup>
  import { ref } from 'vue';
  import DiscountControls from './components/DiscountControls.vue';
  import DiscountEmpty from './components/DiscountEmpty.vue';
  

</script>

<style scoped>

.discount-container {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  justify-content: flex-start;
  padding: 24px;
  text-align: left;
  background-color: #fff;
}

.title{
  margin-left: 10%;
  font-size: 32px;
}



</style>
