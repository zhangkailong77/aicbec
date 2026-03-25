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
        <h2>其它优惠券</h2>
        <sapn class="title">通过优惠券优惠提高消费者购买的订单金额</sapn>
      </div>
      <div class="flex" style=" justify-content: center;">
          <img src="@/assets/imgs/OtherCoupons.png" alt=""/>
      </div>
      <div style="margin-top: 20px;text-align: center;">
         <el-button class='btn' type="primary" :icon="Plus" @click="FlashpurchaseAdd">马上创建</el-button>
      </div>    
    </div>
    
    <div class="box" style="margin-top: 20px;"> 
      <h3>店铺券列表</h3>
         <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="所有状态" name="所有状态"/>
             <el-tab-pane label="未开始" name="未开始"/> 
             <el-tab-pane label="进行中" name="进行中"/> 
             <el-tab-pane label="暂停" name="暂停"/> 
             <el-tab-pane label="已过期" name="已过期"/> 
         </el-tabs> 
         <div class="flex">
           <el-input v-model="searchForm.sid" style="width: 400px" placeholder="营销ID" />
            
             <el-button size="small" type="primary" plain class="card-button" style="margin-top: 4px;margin-left: 50px;" @click="getList">搜索</el-button>
         </div>
         <el-table :data="tableData" style="width: 100%; margin-top: 20px;" border>
    <el-table-column prop="name" label="优惠券名称">
        <template #default="scope">
            <p>优惠券名称：{{ scope.row.name }}</p>
            <p>ID: {{ scope.row.sid }}</p>
        </template>
    </el-table-column>
    <el-table-column prop="activity_period" label="活动时间（从领取开始计算）"  width="300">
        <template #default="scope">
            <p>从 {{ scope.row.useBeginTime }}</p>
            <p>至 {{ scope.row.useEndTime }}</p>
        </template>
    </el-table-column>
    <el-table-column prop="applicable_range" label="适用范围">
       
            <p>全部商品</p>
        
    </el-table-column>
    <el-table-column prop="claimed" label="已领取">
        <template #default="scope">
            <p>0/{{ scope.row.count }}</p>
        </template>
    </el-table-column>
    <el-table-column prop="coupon_type" label="优惠券类型">
        
            <p>优惠卷</p>
      
    </el-table-column>
    <el-table-column prop="discount_details" label="优惠详情"   width="300">
        <template #default="scope">
            <p>优惠为: ฿{{ scope.row.limitMax }}</p>
            <p>当订单金额大于等于: ฿{{ scope.row.limitMin}}</p>
        </template>
    </el-table-column>
    <el-table-column prop="status" label="状态">
    <template #default="scope">
        <p v-if="new Date() < new Date(scope.row.useBeginTime)">未开始</p>
        <p v-else-if="new Date() > new Date(scope.row.useEndTime)">已结束</p>
        <p v-else>进行中</p>
    </template>
</el-table-column>
    <el-table-column prop="actions" label="操作">
       
          <p style="color: #1a71ff;cursor: pointer;" @click="FlashpurchaseAdd">查看</p>
              <p style="color: #1a71ff;cursor: pointer;" >管理商品</p>
              <p style="color: #1a71ff;cursor: pointer;" >复制</p>
              <p style="color: #1a71ff;cursor: pointer;">分享链接</p>
    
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
import * as AliExpressApi from '@/api/lazada/commodity'
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
const activeName = ref('所有状态')
const { push } = useRouter()
const total=ref(0)
const tableData=ref([])
const FlashpurchaseAdd=()=>{
push({
      path: "/lazada/OtherCoupons/add"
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
.title{
  font-size: 22px;
}
.btn {
  width: 240px;
  height: 42px;
  border-radius: 6px;
  font-size: 20px;
}
</style>