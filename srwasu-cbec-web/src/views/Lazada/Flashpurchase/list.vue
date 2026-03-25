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
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/lazada/lazadaorder/index' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/lazada/marketing/marketingTools' }"> 营销工具</el-breadcrumb-item>
        <el-breadcrumb-item>店铺闪购</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3>店铺闪购</h3>
    <div class="box flex">
      <el-icon class="tableImgTextIcon"><EditPen color='#409eff'/></el-icon>
      <p>感谢您使用营销工具，请留下您的宝贵建议</p>
    </div>
    <div class="box" style="margin-top: 20px;">
      <div style="text-align: center;">
        <h3>店铺闪购</h3>
        <p>通过商品限时折扣来提升订单数</p>
      </div>
      <div class="flex" style=" justify-content: center;">
          <img src="@/assets/imgs/Flashpurchasetop.png" alt=""/>
      </div>
      <div style="margin-top: 20px;text-align: center;">
         <el-button class='btn' type="primary" :icon="Plus" @click="FlashpurchaseAdd">马上创建</el-button>
      </div>    
    </div>
    <div class="box" style="margin-top: 20px;"> 
      <h3>店铺闪购列表</h3>
         <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="所有状态" name="所有状态"/>
             <el-tab-pane label="未开始" name="未开始"/> 
             <el-tab-pane label="进行中" name="进行中"/> 
             <el-tab-pane label="暂停" name="暂停"/> 
             <el-tab-pane label="已过期" name="已过期"/> 
         </el-tabs> 
         <div class="flex">
           <el-input v-model="searchForm.sid" style="width: 400px" placeholder="营销ID" />
            <div style="width: 400px;">
                      <el-date-picker
                      v-model="searchForm.earlyTime"
                      type="datetimerange"
                      range-separator="-"
                      start-placeholder="起始日期"
                      end-placeholder="结束日期"
                      style="margin-left: 10px;"
                      />
            </div>
             <el-button size="small" type="primary" plain class="card-button" style="margin-top: 4px;margin-left: 50px;" @click="getList">搜索</el-button>
         </div>
           <el-table :data="tableData" style="width: 100%;margin-top: 20px;" border>
            <el-table-column prop="date" label="产品">
                <template #default="scope">
                  <p>店铺闪购</p>
                  <p>ID:{{scope.row.sid}}</p>
                  <p>查看商品</p>
                </template>  
            </el-table-column>  
            <el-table-column prop="earlyTime" label="生效时间"/>
            <el-table-column prop="address" label="状态">
              <template #default>
                  <p>已过期</p>
                </template>  
            </el-table-column>  
             <el-table-column prop="address" label="操作">
               <template #default>
                  <p style="color: #1a71ff;cursor: pointer;" @click="FlashpurchaseAdd">查看</p>
                  <p style="color: #1a71ff;cursor: pointer;" @click="FlashpurchaseAdd">复制</p>
                </template>  
             </el-table-column> 
          </el-table>
          <el-pagination
              style="margin-top: 20px;"
              layout="prev, pager, next, sizes" 
              :total="total" 
              @current-change="getListNo"
              :page-sizes="[12, 24, 48]" 
              @size-change="getListSize" 
              v-model:current-page="searchForm.pageNo"
              v-model:current-size="searchForm.pageSize" />
    </div>
  </div>
</template>
<script lang="ts" setup>
import { EditPen,Plus } from '@element-plus/icons-vue'
import * as AliExpressApi from '@/api/lazada/commodity'
const activeName = ref('所有状态')
const { push } = useRouter()
const total=ref(0)
const tableData=ref([])
const FlashpurchaseAdd=()=>{
push({
      path: "/lazada/Flashpurchase/add"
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
.page-container{
  max-width: 1800px;
  width: 100%;
  margin: 0 auto;
}
.box{
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
p{
  font-size: 14px;
  margin-top: 6px;
  margin-bottom: 6px;
}
.tableImgTextIcon{
  margin-left: 4px;
  position: relative;
  top: 8px;
  margin-right: 10px;
}
.btn {
  width: 240px;
  height: 42px;
  border-radius: 6px;
  font-size: 20px;
}
</style>