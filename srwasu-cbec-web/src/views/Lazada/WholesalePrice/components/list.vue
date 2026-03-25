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
        <el-button class="btn" type="primary" :icon="Plus" @click="FlashpurchaseAdd">创建批发价格</el-button>
      </div>
    </div>

    <div class="box" style="margin-top: 20px;">
      <img src="@/assets/imgs/shopw.png" alt="" />
    </div>
  </div>
</template>
<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
const { push } = useRouter()
const total = ref(0)
const tableData = ref([])
const FlashpurchaseAdd = () => {
  push({
    path: "/lazada/WholesalePrice/add"
  })
}
const searchForm = reactive({
  sid: '',
  earlyTime: '',
  pageNo: 1,
  pageSize: 12,
})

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
</style>