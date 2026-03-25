<template>
  <div class="inventory">
    <div class="inventory-header">
      <div class="box release">
        <div class="release-header">
          <p>发布一件新商品</p>
          <p>首先搜索亚马逊商品目录</p>
        </div>
        <el-input class="release-input" v-model="input" readonly placeholder="商品名称、UPC、EAN、ISBN或ASIN"
          @click="createCommodity" />
        <div class="release-foter">
          <span>若亚马逊的商品目录没有该商品：</span>
          <div @click="createCommodity">创建新商品信息</div>
        </div>
      </div>
      <div class="box inventbox">
        <div class="head">库存</div>
        <div class="creteShop">
          <div @click="manageInventory">管理库存</div>
        </div>
      </div>
    </div>
    <div class="inventory-foter">
      <div class="head">无法找到?</div>
      <div class="foter">
        <p>若亚马逊的商品目录中没有您想要的商品</p>
        <p>您可以创建新商品的详细信息页面</p>
        <div class="creteShop">
          <div @click="createCommodity">创建新商品</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { useRouter } from "vue-router"
const router = useRouter()
const input = ref('')

const manageInventory = () => {
  router.push('/amazon/inventory/inventoryManagement')
}

const createCommodity = () => {
  router.push('/amazon/inventory/inventSearch')
}

</script>

<style scoped >
.inventory {
  padding: 0 40px;
}

.inventory-header {
  display: flex;
}

.inventory-header .box {
  height: 150px;
  border: 1px solid #d1d1d1;
  border-radius: 5px;
  box-sizing: border-box;
}

.inventory-header .release {
  width: 50%;
  padding: 10px 20px;
  margin-right: 20px;
}

.release-header p {
  margin: 0;
  font-size: 12px;
}

.release-input {
  width: 300px;
  margin-top: 10px;
  cursor: pointer;
}

.release-foter {
  display: flex;
  align-items: center;
  margin-top: 20px;
  font-size: 12px;
}

.release-foter>div {
  width: 100px;
  height: 30px;
  font-size: 12px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #f3f3f5;
  border-radius: 100px;
}

.inventbox {
  width: 200px;
}

.inventory-foter {
  width: 300px;
  height: 180px;
  margin-top: 30px;
  overflow: hidden;
  border: 1px solid #d1d1d1;
  border-radius: 5px;
}

.head {
  height: 50px;
  padding: 0 20px;
  font-size: 13px;
  font-weight: 600;
  line-height: 50px;
  background: #f3f3f5;
  box-sizing: border-box;
}

.foter {
  padding: 0 20px;
  font-size: 12px;
  box-sizing: border-box;
}

.creteShop {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.creteShop>div {
  width: 100px;
  height: 30px;
  font-size: 12px;
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  background: #f3f3f5;
  border-radius: 100px;
}
</style>