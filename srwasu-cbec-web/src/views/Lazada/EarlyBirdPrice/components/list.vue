<!--
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-28 09:37:21
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-04-28 15:20:44
 * @FilePath: List.vue
 * @Descripttion: 
-->
<template>
  <div class="page-container">
    <div class="box" style="margin-top: 20px;">
      <div style="text-align: center;">

        <sapn class="title">通过为大量商品提供折扣来增加购物篮的大小。</sapn>
      </div>
      <div class="flex" style=" justify-content: center;">
        <img src="@/assets/imgs/WholesalePrice.png" alt="" />
      </div>
      <div style="margin-top: 20px;text-align: center;">
        <el-button class="btn" type="primary" :icon="Plus" @click="FlashpurchaseAdd">马上创建</el-button>
      </div>
    </div>
    <div >
      <div class="flex" style=" justify-content: center;">
      <h3>- Lazada买家APP预览 -</h3>
      </div>
      <div class="img-container">
      <img src="https://img.lazcdn.com/g/tps/imgextra/i2/O1CN018pYO4v1WWcFUCqMxF_!!6000000002796-2-tps-480-734.png_2200x2200q75.png_.webp" alt="" />
      
      <img src="https://img.lazcdn.com/g/tps/imgextra/i4/O1CN01jELcr31a7f8MlOoIG_!!6000000003283-2-tps-510-734.png_2200x2200q75.png_.webp" alt="" />
      </div>
    </div>
  </div>
</template>
<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
const activeName = ref('所有状态')
const { push } = useRouter()
const total = ref(0)
const tableData = ref([])
const FlashpurchaseAdd = () => {
  push({
    path: "/lazada/EarlyBirdPrice/add"
  })
}
const searchForm = reactive({
  sid: '',
  earlyTime: '',
  pageNo: 1,
  pageSize: 12,
})
const getListNo = (val: number) => {
  searchForm.pageNo = val
  getList()
}
const getListSize = (val: number) => {
  searchForm.pageSize = val
  getList()
}
/** 初始化 **/
onMounted(async () => {
  getList()
})
const getList = async () => {
  const data = await AliExpressApi.lazadacouponpage(searchForm);
  console.log(data.list)
  tableData.value = data.list
  total.value = data.total
}


</script>
<style scoped lang="less">
.page-container {
  max-width: 1800px;
  width: 100%;
  margin: 0 auto;
}

.box {
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}

p {
  font-size: 14px;
  margin-top: 6px;
  margin-bottom: 6px;
}

.tableImgTextIcon {
  margin-left: 4px;
  position: relative;
  top: 8px;
  margin-right: 10px;
}

.title {
  font-size: 18px;
}

.btn {
  width: 240px;
  height: 42px;
  border-radius: 6px;
  font-size: 20px;
}
.img-container {
  display: flex;
  justify-content: center; /* Optional: Center the images horizontally */
}

.img-container img {
  margin-right: 200px; /* Add right margin to the first image */
}

.img-container img:last-child {
  margin-right: 0; /* Remove right margin from the last image */
}
</style>