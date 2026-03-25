<template>
  <div class="inventory">
    <ul class="navList">
      <li><RouterLink active-class="active" to="/amazon/inventory/inventoryManagement">管理库存</RouterLink></li>
      <li><RouterLink active-class="active" to="/amazon/inventory/inventoryFba">管理FBA</RouterLink></li>
      <li><RouterLink active-class="active" to="/amazon/inventory/inventoryLogistics">物流管理</RouterLink></li>
      <li><RouterLink active-class="active" to="/amazon/inventory/inventoryCommodity">添加商品</RouterLink></li>
      <li><RouterLink active-class="active" to="/amazon/inventory/inventoryFreight">运费模板</RouterLink></li>
    </ul>

    <RouterView/>
  </div>
</template>

<script lang="ts" setup name="Inventory">
import { RouterLink, RouterView } from "vue-router"

</script>

<style scoped >
.navList{
  display: flex;
}

.navList li{
  width: 100px;
  list-style: none;
}

.navList li a{
  font-size: 13px;
  color: #555;
  text-decoration: none;
}

.navList li a.active{
  color: #000!important;
}
</style>