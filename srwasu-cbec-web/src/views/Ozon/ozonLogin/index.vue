<template>
  <div style="display: flex;flex-direction: column; height: 100%; overflow-y: auto;">
    <img src="../../../assets/imgs/ozon/img.png" class="logoImg" />
    <router-view />
  </div>
</template>

<script lang="ts" setup>
</script>

<style scoped>
.logoImg {
  width: 230px;
  margin: 10px 20px;
}
</style>