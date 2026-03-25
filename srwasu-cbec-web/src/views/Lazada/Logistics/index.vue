<!--
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-17 09:31:11
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-04-19 10:37:29
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="page-view-container">
    <h3>物流中心</h3>
    <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick" style="margin-top: 20px;">
      <el-tab-pane label="等待取件" name="等待取件">
          <div class="box" style="height: 800px;">
            <div class="imgBgBox">
              <img src="https://img.alicdn.com/imgextra/i3/O1CN01937XJc1v1nr0pZgrg_!!6000000006113-55-tps-179-153.svg" alt=""/>
            </div>
          </div>
      </el-tab-pane> 
      <el-tab-pane label="等待发货" name="等待发货">
        <div class="box">
          <h3>等待发货</h3>
            <el-table :data="tableData" style="width: 100%" border>
              <el-table-column prop="date" label="仓库">
                <!-- <template #default>
                  <div>
                    
                  </div>
                </template> -->
              </el-table-column>
              <el-table-column prop="name" label="物流服务提供商"/>
              <el-table-column prop="address" label="包裹数量" />
            </el-table>
        </div>
        <div class="box" style="margin-top: 20px;">
          <h3>送货服务评价</h3>
          <p>显示过去3天的投递服务记录。请提供您的反馈，以便我们可以更好地为您提供服务。</p>
          <p>评价</p>
          <el-row :gutter="20">
            <el-col :span=6 class="evaluateBox">
                <div style="display: flex; justify-content: space-between;">
                  <div>LEX TH</div>
                  <el-button size="small"  type="primary">评价</el-button>
                </div>
                <div><el-icon class="tableImgTextIcon"><Help  color='#1a71ff'/></el-icon><span>Dop-Ship Smile-Soi Big C Om Yai</span></div>
                 <div><span style="margin-left: 22px;">16/24/2024</span></div>
                 <div><el-icon class="tableImgTextIcon"><Help color='#1a71ff'/></el-icon><span>投递成功</span></div>
                 <div><el-icon class="tableImgTextIcon"><Help color='#1a71ff'/></el-icon><span>น.ส.กนกวรรณ โอภาดีดังกุลYC1292</span></div>
            </el-col>
             <el-col :span=6 class="evaluateBox">
                <div style="display: flex; justify-content: space-between;">
                  <div>LEX TH</div>
                  <el-button size="small"  type="primary">评价</el-button>
                </div>
                <div><el-icon class="tableImgTextIcon"><Help  color='#1a71ff'/></el-icon><span>Dop-Ship Smile-Soi Big C Om Yai</span></div>
                 <div><span style="margin-left: 22px;">16/24/2024</span></div>
                 <div><el-icon class="tableImgTextIcon"><Help color='#1a71ff'/></el-icon><span>投递成功</span></div>
                 <div><el-icon class="tableImgTextIcon"><Help color='#1a71ff'/></el-icon><span>น.ส.กนกวรรณ โอภาดีดังกุลYC1292</span></div>
            </el-col>
          </el-row>
        </div>
      </el-tab-pane> 
      <el-tab-pane label="未成功投递和客户退货" name="未成功投递和客户退货">
         <el-button :type="primary">尝试返回</el-button>
         <el-button :type="primary">需求取货</el-button>
          <div class="box" style="margin-top: 20px;">
             <h3>未成功投递和客户退货</h3>
             <div>在这个表格中，您将看到正在尝试向您投递的包裹。</div>
                 <el-table :data="tableDataTwo" style="width: 100%;margin-top: 20px;" border>
              <el-table-column prop="warehouse" label="仓库">
                <!-- <template #default>
                  <div>
                    
                  </div>
                </template> -->
              </el-table-column>
              <el-table-column prop="Returns" label="退货运输提供商"/>
              <el-table-column prop="Numberofpackages" label="包裹数量" />
              <el-table-column prop="Waybillnumber" label="运单号" />
               <el-table-column prop="type" label="类型" />
            </el-table>
          </div>
          <div class="box" style="margin-top: 20px;">
            <h3>退货评价</h3>
            <div>评级说明</div>
          </div>  
      </el-tab-pane> 
    </el-tabs>
  </div>
</template>
<script lang="ts" setup>
import { Help} from '@element-plus/icons-vue'
const activeName = ref('等待发货')
const activeNameTwo=ref('需要取货')
const primary=ref('primary')
const tableData = [
  {
    date: '2016-05-03',
    name: 'Tom',
    address: 'No. 189, Grove St, Los Angeles',
  },
  
]
const tableDataTwo=[
  {
    warehouse:'西北仓库',    
    Returns:'大运物流',
    Numberofpackages:'10',
    Waybillnumber:'123456789',
    type:'商品',
  }
]
</script>
<style scoped lang="less">
</style>
<style scoped lang="less">
.page-view-container{
    height: 100%;
    padding: 12px 0;
    margin: 0 24px;
}
.box{
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
.searchText{
  line-height: 30px;
  font-size: 14px;
  margin-right: 10px;;
}
.evaluateBox{
  border: 1px solid #dcdcdc;
  border-radius: 8px;
  padding: 10px;
  padding-left: 20px;
  background: #fff;
  margin-left: 10px;
}
.evaluateBox span{
  font-size: 14px;
}
.tableImgTextIcon{
  margin-right: 10px;
  position: relative;
  top: 2px;
}
.imgBgBox{
  width:230px ;
  height: 200px;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: -50%, -50%;
  transform: translate(-50%, -50%);
}
.imgBgBox img{
  width: 100%;
  height: 100%;
}
</style>