<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-05-14 17:50:02
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="page-view-container">
    <div class="page-box-top">
       <h3>商品管理</h3>
       <div class="page-box-right">
          <el-button class="button-bg" type="primary" plain>A/B实验</el-button>
          <el-button class="button-bg el-icon--right" type="primary" plain>
            批量管理<el-icon class="el-icon--right"><ArrowDown /></el-icon>
            </el-button>
          <el-button type="primary" @click="addCommodity()">
            添加新商品<el-icon class="el-icon--right"><ArrowDown /></el-icon>
          </el-button>
       </div>
    </div>
     <el-alert title="欢迎使用新的商品管理。学习如何使用 (ID, MY, PH, SG, TH, VN)" type="success" show-icon />
     <el-card>
         <template #header>
          <div class="page-box-top">
            <div style=" display: flex;">
              <span style="font-size: 1.125rem;font-weight: 600;">商品总览</span>
              <div class="CircleCheckText" style="margin-left: 20px;" v-if="!cardState">
              <span><el-icon style=""><CircleCheck color='#2cb360' size='24'/></el-icon></span>
               <span>预警下没有商品我们将继续检测</span>
             </div>
            </div>
            
            <el-button  v-if="cardState" class="button-bg el-icon--right buttonborder-hide" type="primary" plain>
            隐藏<el-icon class="el-icon--right"><ArrowUp /></el-icon>
            </el-button>
             <el-button v-else class="button-bg el-icon--right buttonborder-hide" type="primary" plain @click="cardStateLink()">
            细节展示<el-icon class="el-icon--right"><ArrowDown /></el-icon>
            </el-button>
          </div>
            
            
        </template>
        <div class="card-body-box" v-if="cardState">
          <div class="card-subordinate-box">
            <div>商品限制</div>
            <el-progress :percentage="7"  status="success"/>
          </div>
          <div class="card-subordinate-box" style=" margin: 0 10px;">
             <div>质量预警</div>
             <div class="CircleCheckText">
              <span><el-icon style=""><CircleCheck color='#2cb360' size='24'/></el-icon></span>
               <span>预警下没有商品我们将继续检测</span>
             </div>
            
          </div>
          <div class="card-subordinate-box">
            <div>
              
            </div>
              <div>商品优化器  <el-button style="float: right;"  type="primary" plain>让他们完美</el-button></div>
              <div class="CircleCheckText">
              <span><el-icon style=""><Warning color='#eb7e10' size='24'/></el-icon></span>
               <span>{{commodityNumber}}个商品与完美尽一步之遥</span>
             </div>
          </div>
        </div>
     </el-card>
          <div class="lazada-main-tab">
             <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
                <el-tab-pane label="全部商品" name="全部商品">
                <el-card>
                      <template #header>
                        <div class="page-box-top">
                            <div style=" display: flex;">
                                <div>筛选商品:</div>
                                <el-button size="small" type="primary" plain class="card-button">售罄</el-button>
                            </div>
                            <div>
                              <el-button size="small" type="primary" plain class="card-button"  @click="getList">搜索</el-button>
                              <el-button size="small" type="info" plain class="card-button" @click="resetForm">重置</el-button>
                            </div>
                            
                        </div>
                        <el-row :gutter="10">
                            <el-col :span="8">
                                <!-- <el-input
                                  v-model="titleValue"
                                  style="width: 100%;"
                                  placeholder="Please input"
                                  class="input-with-select"
                                >
                                    <template #prepend>
                                      <el-select v-model="selecttitle" placeholder="标题" style="width: 115px">
                                        <el-option label="标题" value="1" />
                                        <el-option label="商品ID" value="2" />
                                        <el-option label="卖家Sku" value="3" />
                                        <el-option label="店铺Sku" value="4" />
                                      </el-select>
                                    </template>
                                </el-input>  -->
                                 <el-input
                                  v-model="searchForm.productName"
                                  style="width: 100%;"
                                  placeholder="商品名称"
                                  class="input-with-select"
                                /> 
                            </el-col>
                            <el-col :span="8">
                               <el-input
                                  v-model="searchForm.productCategory"
                                  style="width: 100%;"
                                  placeholder="类别"
                                  class="input-with-select"
                                /> 
                            </el-col>  
                                 <el-col :span="8">
                               <el-input
                                  v-model="searchForm.sellerSku"
                                  style="width: 100%;"
                                  placeholder="卖家SKU"
                                  class="input-with-select"
                                /> 
                            </el-col> 
                        </el-row>
                      </template>  
          <span class="selectnumtext">已选中{{selectproduct}}个商品</span>
            <el-dropdown>
              <el-button style="color: #409eff;border-color: #409eff;border-radius: 10px;">
                导出<el-icon class="el-icon--right"><ArrowDown /></el-icon>
                </el-button>
                <template #dropdown>
                    <el-dropdown-menu>
                      <el-dropdown-item :disabled='elelxtStatu'>导出选中商品</el-dropdown-item>
                      <el-dropdown-item>导出所有筛选商品</el-dropdown-item>
                    </el-dropdown-menu>
                </template>
             </el-dropdown>
            <el-table :data="tableData" border  class="productTable"  @selection-change="handleSelectionChange" ref="multipleTableRef">
                <el-table-column type="selection" width="55" />
                <el-table-column prop="date" label="商品信息">
                    <template #default="scope">
                      <div style="display: flex;">
                          <div class="tableImgBox">
                              <imgPrivew :url="scope.row.productImg" />
                          </div>
                          <div class="cp_describe">
                              <span>{{ scope.row.productName || '' }}</span>
                              <span class="describe-tip">卖家SKU: {{ scope.row.sellerSku || '' }} 
                                <el-tooltip
                                    class="box-item"
                                    effect="dark"
                                    content="点击复制到剪切板"
                                    placement="top-start"
                                  >
                                  <el-icon class="tableImgTextIcon"><Document /></el-icon>
                                  </el-tooltip></span>
                          </div>
                      </div>
                      
                    </template>  
                </el-table-column>
                <el-table-column prop="name" label="价格">
                   <template #default="scope">
                    <div> {{scope.row.specialPrice || scope.row.price }}—{{scope.row.promotionPrice || scope.row.price - 50}}
                        <el-tooltip placement="top" style="width: 20%;">
                            <template #content>促销价<br /><span>进行中</span><span style="float: right;">3</span> </template>
                            <el-icon class="tableImgTextIcon"><Aim color='#1a71ff'/></el-icon>
                        </el-tooltip>
                        <el-icon style="margin-left: 4px;" class="tableImgTextIcon" @click="dialogTableVisible = true"><EditPen /></el-icon>
                      </div>
                   </template>
                </el-table-column>
                <el-table-column prop="address" label="库存">
                   <template #default="scope">
                    {{scope.row.commodityNum || '120'}}
                    <el-icon style="margin-left: 4px;" class="tableImgTextIcon"  @click="dialogInventoryVisibleEdit(scope)"><EditPen /></el-icon>
                   </template>
                </el-table-column>  
                <el-table-column prop="address" label="激活">
                   <template #default="{row}">
                      <el-switch  v-model='row.flag' />
                   </template>
                </el-table-column>
                <el-table-column prop="address" label="商品质量">
                  <template #default>
                       <el-popover
                        placement="top-start"
                        title="顶级"
                        :width="400"
                        trigger="hover"
                      >
                       <p>商品分数越高，越容易被搜索到和获得更高转化率。请提高商品分数：</p>
                       <div class="popoverbox">
                          <p>内容质量</p>
                          <p>图像质量<span style="color: '#ff6000'">中等</span></p>
                       </div>
                       <div class="popoverButton">
                         <p>了解更多</p>
                         <el-button style="margin-top: 10px;"  size="small" type="primary">立即优化</el-button>
                       </div>
                        <template #reference>
                            <p>顶级 <el-icon class="tableImgTextIcon"><Warning /></el-icon> </p>
                        </template>
                      </el-popover>
                   </template>
                </el-table-column>
                 <el-table-column>
                  <template #default="scope">
                      <p @click="ProductEdit(scope)" style="cursor: pointer;">编辑 </p>
                       <el-dropdown>
                      <span class="el-dropdown-link" style="color: #409eff;cursor: pointer;">
                        更多
                        <el-icon class="el-icon--right">
                          <arrow-down />
                        </el-icon>
                      </span>
                      <template #dropdown>
                        <el-dropdown-menu>
                          <el-dropdown-item>拷贝</el-dropdown-item>
                          <el-dropdown-item>设置库存提醒</el-dropdown-item>
                          <el-dropdown-item @click="Productdele(scope)">删除</el-dropdown-item>
                          <el-dropdown-item>搜索升级</el-dropdown-item>
                          <el-dropdown-item>在附属公司上推广</el-dropdown-item>
                        </el-dropdown-menu>
                      </template>
                    </el-dropdown>
                   </template>
                </el-table-column>
             </el-table>
                   <div class="mt-15px mb-40px flex justify-end pr-20px">
                  <el-pagination
          layout="prev, pager, next, sizes" :total="total" @current-change="getListNo"
                    :page-sizes="[12, 24, 48]" @size-change="getListSize" v-model:current-page="searchForm.pageNo"
                    v-model:current-size="searchForm.pageSize" />
                </div>
               </el-card>
                </el-tab-pane>
                <el-tab-pane label="在线商品" name="在线商品">
                    <el-empty description="description" />
                </el-tab-pane>
                <el-tab-pane label="下架商品" name="下架商品">
                    <el-empty description="description" />
                </el-tab-pane>
                <el-tab-pane label="草稿箱" name="草稿箱">
                  <div class="box" style="height: 800px;">
                    <div class="imgBgBox">
                      <img src="https://img.alicdn.com/imgextra/i3/O1CN01937XJc1v1nr0pZgrg_!!6000000006113-55-tps-179-153.svg" alt=""/>
                    </div>
                  </div>
                </el-tab-pane>
                <el-tab-pane label="审核中" name="审核中">
                  <div class="box" style="height: 800px;">
                    <div class="imgBgBox">
                      <img src="https://img.alicdn.com/imgextra/i3/O1CN01937XJc1v1nr0pZgrg_!!6000000006113-55-tps-179-153.svg" alt=""/>
                    </div>
                  </div>
                </el-tab-pane>
                <el-tab-pane label="违规下架" name="违规下架">
                  <div class="box" style="height: 800px;">
                    <div class="imgBgBox">
                      <img src="https://img.alicdn.com/imgextra/i3/O1CN01937XJc1v1nr0pZgrg_!!6000000006113-55-tps-179-153.svg" alt=""/>
                    </div>
                  </div>
                </el-tab-pane>
                <el-tab-pane label="删除" name="删除">
                  <div class="box" style="height: 800px;">
                    <div class="imgBgBox">
                      <img src="https://img.alicdn.com/imgextra/i3/O1CN01937XJc1v1nr0pZgrg_!!6000000006113-55-tps-179-153.svg" alt=""/>
                    </div>
                  </div>
                </el-tab-pane>
             </el-tabs> 
        </div>
      
              <el-dialog v-model="dialogTableVisible" title="编辑价格">
                <el-input
                  v-model="editname"
                  style="width: 240px"
                  size="large"
                  placeholder="属性名称/卖家SKU/店铺SKU"
                  :suffix-icon="Search"
                />
                 <div class="flex" style="margin-top: 10px;">
                <el-input
                  v-model="input155"
                  style="width: 200px"
                  placeholder="零售价"
                  :formatter="(value) => `$ ${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
                  :parser="(value) => value.replace(/\$\s?|(,*)/g, '')"
                />
                <el-input
                  v-model="input156"
                  style="width: 200px"
                  placeholder="日常促销价"
                  :formatter="(value) => `$ ${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
                  :parser="(value) => value.replace(/\$\s?|(,*)/g, '')"
                />
                <el-select
                  v-model="input157"
                  placeholder="设置促销日期"
                  size="large"
                  style="width: 200px"
                >
                 <el-option
                  v-for="item in options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
                </el-select>
                <el-date-picker
                  v-if="pickerState"
                  v-model="input158"
                  type="daterange"
                  range-separator="-"
                  start-placeholder="起始日期"
                  end-placeholder="结束日期"
                />
                <el-button  :disabled="!pickerState" class="button-bg" type="primary" plain>全部应用</el-button>
                 </div>
                  <el-table :data="gridData" border style="margin-top: 10px;">
                    <el-table-column property="information" label="商品信息">
                          <template #default>
                                <div style="display: flex;">
                                    <div class="tableImgBox">
                                        <img src="https://lzd-img-global.slatic.net/g/p/1917e9a1a1f987206f9b0f00f82d6884.jpg"/>
                                    </div>
                                    <div class="cp_describe">
                                        <span>222</span>
                                        <span>33 <el-tooltip
                                              class="box-item"
                                              effect="dark"
                                              content="点击复制到剪切板"
                                              placement="top-start"
                                            >
                                            <el-icon class="tableImgTextIcon"><Document /></el-icon>
                                            </el-tooltip></span>
                                        <span class="describe-tip">规格:44 
                                          <el-tooltip
                                              class="box-item"
                                              effect="dark"
                                              content="点击复制到剪切板"
                                              placement="top-start"
                                            >
                                            <el-icon class="tableImgTextIcon"><Document /></el-icon>
                                            </el-tooltip></span>
                                    </div>
                                </div>
                          </template>  
                    </el-table-column>
                    <el-table-column property="retailprice" label="零售价">
                        <template #default>
                           <el-input
                              v-model="input156"
                              style="width: 200px"
                              placeholder="日常促销价"
                              :formatter="(value) => `$ ${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
                              :parser="(value) => value.replace(/\$\s?|(,*)/g, '')"
                            />
                        </template>
                    </el-table-column >
                    <el-table-column property="Promotionalprice" label="日常促销价">
                       <template #default>
                           <el-input
                              v-model="input156"
                              style="width: 200px"
                              placeholder="日常促销价"
                              :formatter="(value) => `$ ${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
                              :parser="(value) => value.replace(/\$\s?|(,*)/g, '')"
                            />
                            <el-icon  @click="dialogClockVisible = true"><Clock color='#1a71ff'/></el-icon>
                        </template>
                    </el-table-column>  
                  </el-table>
              </el-dialog>
                <el-dialog
                  v-model="dialogClockVisible"
                  title="促销时间"
                  width="500"
                >
                      <el-select
                        v-model="input157"
                        placeholder="设置促销日期"
                        size="large"
                        style="width: 200px"
                      >
                      <el-option
                        v-for="item in options"
                        :key="item.value"
                        :label="item.label"
                        :value="item.value"
                      />
                      </el-select>
                       <el-date-picker
                          v-if="pickerState"
                          v-model="input158"
                          type="daterange"
                          range-separator="-"
                          start-placeholder="起始日期"
                          end-placeholder="结束日期"
                        />
                   <template #footer>
                      <div class="dialog-footer">
                        <el-button @click="dialogClockVisible = false">取消</el-button>
                        <el-button type="primary" @click="dialogClockVisible = false">
                          确定
                        </el-button>
                      </div>
                    </template>
                </el-dialog>
              <el-dialog v-model="dialogInventoryVisible" title="编辑库存">
                <div class="flex" style="margin-top: 10px;">
                   <el-input
                      v-model="editname"
                      style="width: 240px"
                      size="large"
                      placeholder="属性名称/卖家SKU/店铺SKU"
                      :suffix-icon="Search"
                    />
                    <div>
                          <el-input-number
                          v-model="num"
                          class="mx-4"
                          :min="1"
                          :max="10"
                          placeholder="库存变更"
                          controls-position="right"
                          @change="handleChange"
                        />
                        <el-button  :disabled="!pickerState" class="button-bg" type="primary" plain>全部应用</el-button>
                    </div>
                </div>  
                   <el-table :data="gridData" border style="margin-top: 10px;">
                        <el-table-column property="information" label="商品信息">
                          <template #default>
                                <div style="display: flex;">
                                    <div class="tableImgBox">
                                        <img src="https://lzd-img-global.slatic.net/g/p/1917e9a1a1f987206f9b0f00f82d6884.jpg"/>
                                    </div>
                                    <div class="cp_describe">
                                        <span>222</span>
                                        <span>33 <el-tooltip
                                              class="box-item"
                                              effect="dark"
                                              content="点击复制到剪切板"
                                              placement="top-start"
                                            >
                                            <el-icon class="tableImgTextIcon"><Document /></el-icon>
                                            </el-tooltip></span>
                                        <span class="describe-tip">规格:44 
                                          <el-tooltip
                                              class="box-item"
                                              effect="dark"
                                              content="点击复制到剪切板"
                                              placement="top-start"
                                            >
                                            <el-icon class="tableImgTextIcon"><Document /></el-icon>
                                            </el-tooltip></span>
                                    </div>
                                </div>
                          </template>  
                    </el-table-column>
                     <el-table-column property="information" label="仓库">
                        <template #default>
                          <p>所有仓库</p>
                          <p>Main Warehouse</p>
                        </template>
                     </el-table-column>
                      <el-table-column property="information" label="库存">
                         <template #default>
                          <p>996</p>
                          <el-input-number
                          v-model="num"
                          class="mx-4"
                          :min="1"
                          :max="10000"
                          placeholder="996"
                          controls-position="right"
                          @change="handleChange"
                        />
                        </template>
                      </el-table-column>
                   </el-table> 
              </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import imgPrivew from './components/imgPrivew.vue';
import { ref, reactive, onMounted } from 'vue'
import { ArrowDown,CircleCheck,Warning,ArrowUp,Document,Aim,EditPen,Search,Clock } from '@element-plus/icons-vue'
import * as AliExpressApi from '@/api/lazada/commodity'
const { push } = useRouter()
const selectproduct=ref<Number>(0)
const total = ref(0)
const commodityNumber=ref()
const selecttitle=ref()
const titleValue=ref()
const multipleTableRef = ref<InstanceType<typeof ElTable>>()
const multipleSelection = ref<User[]>([])
const cardState=ref(true)
const activeName = ref('全部商品')
const dialogTableVisible = ref(false)
const dialogClockVisible=ref(false)
const dialogInventoryVisible=ref(false)
const editname=ref('')
const input155=ref(null)
const input156=ref(null)
const input157=ref('')
const input158=ref('')
const num=ref(null)
const pickerState=ref(false)
const valueswitch=ref(true)
const Productstatus=ref(true)
const elelxtStatu=ref(true)
const inventoryEdit=ref({})
const cardStateLink = () => {
cardState.value=!cardState.value
}
const tableData: any = ref([]) 
const gridData = [
  {
    information:'商品信息',
    retailprice:'2,9655',
    Promotionalprice:'2,456'
  }
]
const options = [
  { value: '1',label: '长效日期'},
  { value: '2',label: '设置日期'}
]

const tablesubset=[
  {
    img:'11',
    biaoti:'22',
    DetailsIntroduction:'33',
    Subprice:'44',
    Subinventory:'55',
    SubState:'1'
  },
   {
    img:'11',
    biaoti:'22',
    DetailsIntroduction:'33',
    Subprice:'44',
    Subinventory:'55',
    SubState:'1'
  },
   {
    img:'11',
    biaoti:'22',
    DetailsIntroduction:'33',
    Subprice:'44',
    Subinventory:'55',
    SubState:'1'
  }
]
const searchForm = reactive({
  productName: '',
  productCategory: '',
  sellerSku: "",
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
const resetForm = () => {
  searchForm.productName = '';
  searchForm.productCategory = '';
  searchForm.sellerSku = '';
  getList()
}
const dialogInventoryVisibleEdit=(scope)=>{
  inventoryEdit.value=scope.row
  console.log(inventoryEdit.value)
  dialogInventoryVisible.value=true
}
const handleSelectionChange = (val: User[]) => {
  selectproduct.value=val.length
  if(selectproduct.value!==0){
    elelxtStatu.value=false
  }else{
     elelxtStatu.value=true
  }
  multipleSelection.value = val
}
/** 初始化 **/
onMounted(async () => {
  getList()
})
const getList = async () => {
  const data = await AliExpressApi.lazadapage(searchForm);
  console.log(data.list)
  tableData.value = data.list
  // list.value.forEach(element => {
  //   if (element.productImg) {
  //     element.productImg = element.productImg.split(",")[0]
  //   }
  // });
  commodityNumber.value=data.total
  total.value = data.total
}
const Productdele = async(scope)=>{
  await AliExpressApi.lazadadelete({ id: scope.row.id });
  ElMessage({
    message: '删除成功',
    type: 'success',
  })
  getList()
}
const ProductEdit = async(scope)=>{
   push({
    path: "/lazada/lazadaorder/NewCommodity",
    query: { id: scope.row.id }
  })
}
const addCommodity=()=>{
     push({
    path: "/lazada/lazadaorder/NewCommodity"
  })
}
</script>

<style scoped lang="less">
.page-view-container{
    height: 100%;
    padding: 12px 0;
    margin: 0 24px;
}
.wrap {
  background: #fff;
}
.page-box-top{
  display: flex;
  justify-content: space-between;
}
.page-box-right{
   display: flex;
  justify-content: left;
}
.button-bg{
  background: #fff;
}
.button-bg:hover{
  background: #409eff;
}
::v-deep(.el-alert--success.is-light){
color: rgba(0,0,0,.65);
  background: #e2efff;
}

::v-deep(.el-card.is-always-shadow){
    min-width: 100px;
    border: 0 solid transparent;
    border-radius: 18px;
    box-shadow: 0 1px 12px 1px rgba(132,152,208,.07);
    background: #fff;
    overflow: hidden;
    margin-top: 20px;
}
::v-deep(.el-card__header){
  border: none;
   padding-bottom: 10;
   line-height: 40px;
}
::v-deep(.el-card__body){
  padding-top: 0;
}
::v-deep(.el-button:focus-visible){
  outline:none;
}
.card-body-box{
  display: flex;
  justify-content: space-between;
  padding-bottom: 0;
}
.card-subordinate-box{
    padding: 10px 10px 14px 16px;
    display: flex;
    flex: 1 1;
    flex-direction: column;
    justify-content: space-between;
    min-height: 70px;
    background: #f5f8fd;
    background: var(--background-card-table, #f5f8fd);
    border-radius: 8px;
    border-radius: var(--corner-2, 8px);
}
.CircleCheckText span{
  font-size: 14px;
  margin-left: 6px;
}
.CircleCheckText i{
  top: 2px;
}
.buttonborder-hide{
  border: none;
}
.buttonborder-hide:hover{
  background: none;
  color: #409eff;
}
::v-deep(.el-font-size-base){
  font-size: 16px;
}
.lazada-main-tab{
  margin-top: 20px;
}
.card-button{
  margin-top: 10px;
  margin-left: 10px;
}
.ShowBOx{
  min-height: 628px;
  border: 0 solid transparent;
  border-radius: 18px;
  box-shadow: 0 1px 12px 1px rgba(132, 152, 208, 0.07);
  background: #fff;
  overflow: hidden;
  margin-top: 20px;
  padding-top: 20px;
  padding-left: 40px;
  padding-right: 40px;
}
.selectnumtext{
    margin: 0px 20px 0px 0px;
    color: var(--color-text-2,#858B9C);
}
.productTable{
  width: 100%;
  margin-top: 20px;
  border-radius: 8px;
}
.el-table thead {
  background: #fbfcfd;
}
.tableImgBox{
  width: 50px;
  height: 50px;
}
.tableImgBox img{width: 100%;height: 100%;}
 .cp_describe {
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;
    align-items: flex-start;
    >span:first-child{
      color: #000;
      font-weight: 500;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      word-wrap: break-word;
    }
    >span:nth-child(2){
      color: #9c9c9c;
      font-size: 12px;
    }
     >span:nth-child(3){
      color: #9c9c9c;
      font-size: 12px;
    }
    }
    .tableImgTextIcon{
      margin-left: 4px;
      position: relative;
      top: 2px;
    }
    ::v-deep(.el-input__wrapper){
      height: 30px;
      margin-right: 10px;
    }
    ::v-deep(.el-input-number){
      margin-left: 0;
    }
    .popoverbox{
      padding: 10px;
      background: #f1f1f1;
      height: 60px;
      width: 95%;
    }
    .popoverbox p{
      margin-top: 6px;
    }
    .popoverButton{
      display: flex;
      justify-content: space-between;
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
.box{
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
</style>
