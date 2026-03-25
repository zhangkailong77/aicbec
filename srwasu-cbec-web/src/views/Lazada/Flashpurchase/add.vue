<template>
  <div class="page-container">
    <h3>创建店铺闪购</h3>
    <div class="box">
       <img src="@/assets/imgs/FlashpurchasetopAdd.png" alt=""/>
    </div>
    <div class="box" style="margin-top: 20px;">
      <h3>时间段</h3>
       <el-date-picker
        v-model="value1"
        type="date"
        placeholder="请选择日期"
        :size="size"
      />
        <el-time-select
        v-model="value"
        style="width: 240px"
        start="08:30"
        step="00:15"
        end="18:30"
        placeholder="请选择时间"
      />
      <h3>商品列表</h3>
      <p>平台活动中的产品：客户支付活动价格；如果不是，客户将以多个渠道价格中的最低价格支付</p>
      <el-button type="primary" round style="margin-top: 20px;"  @click="dialogTableVisible = true">选择SKU</el-button>
      <el-button type="info" round style="margin-top: 20px;" disabled>删除</el-button>
      <div class="flex" style="margin-top: 20px;">
        <div class="boxFlexR">
          <div>批量设置</div>
          <p>已选择,待应用</p>
        </div>
         <div class="boxFlexR">
          <div>优惠设置</div>
           <el-input disabled placeholder="%关闭"/>
        </div>
        <div class="boxFlexR">
          <div>享受店铺闪购价格的商品库存</div>
          <el-input disabled/>
        </div>
        <div class="boxFlexR">
           <el-button type="info" round style="margin-top: 20px;" disabled>全部应用</el-button>
        </div>
      </div>
        <el-table :data="tableData" style="width: 100%;margin-top: 20px;" >
            <el-table-column prop="date" label="基础信息">
                <template #default="scope">
                  <div class="flex">
                    <div>
                      <img :src="scope.row.productImg" alt="" style="width: 48px;height: 48px;margin-right: 20px;"/>
                    </div>
                    <div>
                      <p>{{scope.row.productName}}</p>
                      <p>{{scope.row.phoneType}}</p>
                    </div>
                  </div>
                </template>  
            </el-table-column>  
            <el-table-column prop="price" label="当前销售价"/>
            <el-table-column prop="address" label="店铺闪够价" />
             <el-table-column prop="address" label="享受店铺闪购价格的商品库存" />
             <el-table-column prop="commodityNum" label="当前库存" />
             <el-table-column prop="address" label="操作">
              <template #default>
                <p style="color: #e64a4a;cursor: pointer;">删除</p>
              </template>  
             </el-table-column>
        </el-table>    
    </div>
     <el-dialog v-model="dialogTableVisible" title="选择SKU" width="1000">
        <el-table :data="tableDataSechData" style="width: 100%;"   @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" />
          <el-table-column prop="name" label="基本信息" width="380" >
            <template #default="scope">
              <div class="flex">
                <div>
                  <img :src="scope.row.productImg" alt="" style="width: 48px;height: 48px;margin-right: 20px;"/>
                </div>
                <div>
                  <p>{{scope.row.productName}}</p>
                  <p>{{scope.row.phoneType}}</p>
                </div>
              </div>
            </template>  
          </el-table-column>  
          <el-table-column prop="price" label="零售价格"/>
          <el-table-column prop="name" label="当前销售价格">
             <template #default>
               <p>฿12000</p>
             </template> 
          </el-table-column>     
          <el-table-column prop="name" label="当前库存"/>
          <el-table-column label="过去30天销售数量"/>
          <el-table-column label="最近30天加入SFS次数"/>
        </el-table>
        <template #footer>
          <div class="dialog-footer">
            <el-button @click="dialogTableVisible = false">取消</el-button>
            <el-button type="primary" @click="tableDataSechDataButton()">
              确定
            </el-button>
          </div>
        </template>
     </el-dialog> 
  </div>
</template>
<script lang="ts" setup>
import * as AliExpressApi from '@/api/lazada/commodity'
const value1=ref()
const value=ref()
const dialogTableVisible=ref(false)
const multipleSelection = ref([])
const tableDataSechData=ref([])
const tableData=ref([])
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}
/** 初始化 **/
onMounted(async () => {
  getList()
})
const getList = async () => {
  const data = await AliExpressApi.lazadapage();
  console.log(data.list)
  tableDataSechData.value = data.list
}
const tableDataSechDataButton=()=>{
tableData.value=multipleSelection.value
dialogTableVisible.value=false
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
.boxFlexR{
  margin-right: 20px;
}
</style>