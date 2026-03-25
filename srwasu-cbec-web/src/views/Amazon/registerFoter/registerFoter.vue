<template>
  <div class="foter">
    <div class="foter-header">
      <div>为此页评级</div>
      <div>获取支持</div>
      <div>政策和协议</div>
    </div>
    <div class="foter-foter">
      <div>杭州千仞</div>
      <div>©1999-2021年，亚马逊公司或其附属公司</div>
    </div>
  </div>
</template>

<script lang="ts" setup>


</script>

<style scoped >
.foter{
  width: 100%;
  background: #f6f6f6;
  border-top: 1px solid #ddd;
  border-bottom: 1px solid #ddd;
}

.foter-header{
  display: flex;
  padding: 30px;
  font-size: 16px;
  color: #999;
  box-shadow: 0 1px 2px #ccc;
  box-sizing: border-box;
}

.foter-header div{
  width: 100px;
  text-align: center;
}

.foter-header div:nth-child(2){
  border-right: 1px solid;
  border-left: 1px solid;
  border-color: #ddd;
}

.foter-foter{
  display: flex;
  padding: 30px;
  font-size: 16px;
  color: #999;
  box-sizing: border-box;
}

.foter-foter div:first-child{
  width: 100px;
  margin-right: 20px;
  text-align: center;
  border-right: 1px solid #ddd;
}
</style>