<template>
  <div class="datareport">
    <div class="navList">
      <RouterLink active-class="active" to="/amazon/datareport/dataper">数据透视</RouterLink>
      <RouterLink active-class="active" to="/amazon/datareport/dataVisuali">可视化图形</RouterLink>
      <RouterLink active-class="active" to="/amazon/datareport/dataanalysis">数据分析</RouterLink>
    </div>
    
    <div class="container">
      <RouterView/>
    </div>

    
  </div>
</template>

<script lang="ts" setup name="Datareport">
import { RouterLink, RouterView } from 'vue-router';

</script>

<style scoped >
.datareport{
  padding: 30px;
}

.navList a{
  margin-right: 50px;
  font-size: 13px;
  color: #666;
  text-decoration: none;
}

.navList a.active{
  color: black!important;
}

.container{
  /* margin-top: 30px; */
}
</style>