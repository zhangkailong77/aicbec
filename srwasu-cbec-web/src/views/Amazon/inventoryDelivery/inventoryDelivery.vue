<template>
  <div class="delivery">
    <div class="delivery-header">
      <div class="delivery-home" @click="back">管理库存</div>
      <span>></span>
      <div>转为亚马逊配送</div>
    </div>
    <div class="delivery-head">转为亚马逊配送</div>
    <!-- 入库计划 -->
    <div class="warehousing">
      <div class="warehousing-header">入库计划</div>
      <div class="warehousing-content">
        <div class="div" v-if="addshopFlag">
          <p class="tit">入库计划</p>
          <p>创建新的入库计划</p>
        </div>
        <div class="div">
          <p class="tit">起运地</p>
          <p>{{
            `${defaultAdres?.country || ''} ${defaultAdres?.province || ''} ${defaultAdres?.city || ''} ${defaultAdres?.address || ''
            }`
          }}</p>
          <p>{{ defaultAdres?.address2 }}</p>
          <div class="address" v-if="addshopFlag" @click="anotherAddress">从另一地址发货</div>
        </div>
        <div class="div">
          <p class="tit">包装类型</p>
          <p v-if="!addshopFlag">{{ packaging }}</p>
          <div v-else>
            <el-radio-group v-model="packagingType">
              <el-radio label="0" size="large">混装包装</el-radio>
              <el-radio label="1" size="large">原厂包装发货</el-radio>
            </el-radio-group>
          </div>
        </div>
        <div class="InventoryPlan" @click="inventory" v-if="addshopFlag">继续处理入库计划</div>
      </div>
    </div>
    <!-- 所有商品 -->
    <div class="allProducts">
      <div class="all-header">
        <span class="tit">所有商品</span>
        <el-button class="add-disabled" v-if="addshopFlag" disabled>添加商品</el-button>
        <button class="addCommodity" v-else @click="addshangpin">添加商品</button>
      </div>
      <div class="table" style="width: 100%; margin-top: 30px" v-if="jixuFlag">
        <el-table :data="tableDatas" style="width: 100%" :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" border>
          <el-table-column prop="companyName" label="卖家" />
          <el-table-column label="商家信息">
            <template #default="scope">
              <div class="shop-div">
                <img :src="scope.row.spuImgsList?.[0]?.imgUrl" class="imgStyle" />
                <span>{{ scope.row.title }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="goodsStatus" label="状况">
            <template #default="scope">
              <div class="shop-div">
                <span v-if="scope.row.goodsStatus == 1">已上架</span>
                <span v-if="scope.row.goodsStatus == 0">未上架</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="ymxSkuList" label="商品规格">
            <template #default="scope">
              <div class="shop-div" v-for="(item, index) in scope.row.ymxSkuList" :key="index">
                <span>{{ `${item.skuContent} : ${item.skuValue}` }}</span>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="stock" label="商品数量" />
          <el-table-column label="操作">
            <template #default="scope">
              <el-button link type="primary" size="small" @click="del(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="table" style="width: 100%; margin-top: 30px" v-else>
        <el-table :data="handleAdres" style="width: 100%" :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" @selection-change="adresSelectionChange" border>
          <el-table-column type="selection" />
          <el-table-column prop="name" label="FBA仓库" />
          <el-table-column prop="city" label="目的地" />
          <el-table-column label="详细地址">
            <template #default="scope">
              <div class="shop-div">
                <span>{{ scope.row.fullAddress }}</span>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="continue" v-if="!addshopFlag && chuliFlag">
        <div @click="jixu">继续</div>
      </div>
      <div class="continue" v-if="!chuliFlag">
        <div @click="chuli">处理货件</div>
      </div>
    </div>

    <!-- 处理货件弹窗 -->
    <el-dialog v-model="chuliVisible" title="" width="20%" top="5%" :before-close="handleClose">
      <div class="fahuo">
        <span>发货成功</span>
      </div>
      <template #footer>
        <span class="fahuo-footer">
          <el-button type="primary" @click="chuliVisible = false">返回首页</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 添加商品弹窗 -->
    <el-dialog v-model="dialogVisible" v-if="dialogVisible" title="添加产品" width="40%" top="5%" :showClose="false">
      <div class="el-dialog-content">
        <el-input class="input" v-model="inputText" @input="handleInputChange" placeholder="通过商品名搜索商品" />
        <div calss="table" style="margin-top: 30px">
          <el-table :data="tableData" style="width: 100%" v-model="selection" :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" @selection-change="handleSelectionChange" border>
            <el-table-column type="selection" />
            <el-table-column prop="spuImgsList" label="商品图片" style="flex: 1">
              <template #default="scope">
                <img :src="scope.row.spuImgsList?.[0]?.imgUrl" class="imgStyle" />
              </template>
            </el-table-column>
            <el-table-column prop="title" label="商品名称" style="flex: 1" />
            <el-table-column prop="price" label="价格" style="flex: 1" />
          </el-table>
        </div>

        <div class="elPagination">
          <el-pagination v-model:current-page="currentPage" v-model:page-size="pageSize" prev-text="上一页" next-text="下一页" :small="small" :disabled="disabled" :background="background" layout="prev, pager, next, jumper" :total="total" @current-change="handleCurrentChange" />
        </div>
      </div>

      <template #footer>
        <div class="footer">
          <span class="dialog-footer">
            <el-button @click="dialogVisible = false">取消</el-button>
            <el-button type="primary" @click="tianjia">添加</el-button>
          </span>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  addressesPaging,
  addAddress,
  getPageIdsGoods,
  ordersCreate,
  warehousesPage,
  accountInfo,
  getPageExceptId,
  getSellerId
} from '@/api/amazon/index.ts'
import { useUserStore } from '@/store/modules/user'
const router = useRouter()
const route = useRoute()
const store = useUserStore()
const packagingType = ref('0')
const packaging = ref()
const defaultAdres = ref()
const addshopFlag = ref(true)
const dialogVisible = ref(false)
const inputText = ref()
const jixuFlag = ref(true)
const chuliFlag = ref(true)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref()
const small = ref(false)
const background = ref(false)
const disabled = ref(false)
const handleAdres = ref([])
const adresValId = ref()
const chuliVisible = ref(false)
const goodsIds = ref([])
const sellerVal = ref()
const goodList = ref([])
const tableData = ref([])
const selection = ref([])
const tableDatas = ref([])
const ids = ref([])

async function init() {
  try {
    const result = addressesPaging({ type: 4 })
    const data = await result
    data.list.forEach((item) => {
      if (item.enable == 1) {
        defaultAdres.value = item
      }
    })
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

//获取仓库地址分页
async function warehouses() {
  try {
    const result = await warehousesPage()
    handleAdres.value.push(result)
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

//所有商品列表
async function allProducts() {
  try {
    const result = await getPageIdsGoods({
      ids: route.query.id,
      agreement: 0
    })
    tableDatas.value = result.list
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

//获取卖家信息
async function PageExceptId() {
  try {
    const result = await getPageExceptId({
      pageNo: currentPage.value,
      pageSize: pageSize.value,
      id: route.query.id,
      agreement: 0,
      sellerId: getSellerId()
    })
    tableData.value = result.list
    console.log('###', result)
    total.value = result.total
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}
//获得(除了当前id，并是自己配送)亚马逊库存商品分页
async function sellerInfo() {
  try {
    const result = await accountInfo({ uid: store.user.id })
    sellerVal.value = result
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

onMounted(async () => {
  init()
  //所有商品列表
  allProducts()
  //获取仓库地址
  warehouses()
  //获取卖家信息
  sellerInfo()

  PageExceptId()
})

const back = () => {
  router.go(-1)
}

//从另一地址发货
const anotherAddress = () => {
  router.push('/amazon/inventoryAddress')
}

//继续处理入库计划
const inventory = () => {
  // console.log(packagingType.value)
  if (packagingType.value == '1') {
    packaging.value = '原厂包装发货'
  } else {
    packaging.value = '混装包装'
  }
  addshopFlag.value = false
}

//添加商品
const addshangpin = () => {
  dialogVisible.value = true
}

const handleCurrentChange = async (val: number) => {
  console.log(`current page: ${val}`)
  const result = await getPageExceptId({
    pageNo: `${val}`,
    pageSize: pageSize.value,
    id: route.query.id,
    agreement: 0
  })
  tableData.value = result.list
  total.value = result.total
}

//搜索
const handleInputChange = async () => {
  const result = await getPageExceptId({
    pageNo: currentPage.value,
    pageSize: pageSize.value,
    id: route.query.id,
    agreement: 0,
    title: inputText.value
  })
  tableData.value = result.list
  total.value = result.total
}

const handleSelectionChange = (e) => {
  console.log(e)
  e.forEach((item) => {
    goodList.value.push(item.id)
  })

  // goodList.value
}

//添加
const tianjia = async (e) => {
  dialogVisible.value = false

  ids.value.push(goodList.value)
  ids.value[0].unshift(parseInt(route.query.id))

  const uniqueArr = Array.from(new Set(ids.value[0]))
  console.log(uniqueArr) // [1, 2, 3, 4]

  const result = await getPageIdsGoods({
    ids: uniqueArr.join(','),
    agreement: 0
  })
  tableDatas.value = result.list
}

//所有商品删除
const del = (e) => {
  const index = tableDatas.value.indexOf(e)
  if (index !== -1) {
    tableDatas.value.splice(index, 1)
  }
}

//继续
const jixu = () => {
  jixuFlag.value = false
  chuliFlag.value = false
}

const adresSelectionChange = (e) => {
  console.log(e[0].id)
  adresValId.value = e[0].id
}

//处理货件
const chuli = async () => {
  tableDatas.value.forEach((item) => {
    goodsIds.value.push(item.id)
  })
  if (!adresValId.value) {
    ElMessage.error('请选择仓库')
    return
  }

  const amazonInfo = localStorage.getItem('amazonInfo')
  let uid = ''
  if (amazonInfo) {
    const amazonInfoJSON = JSON.parse(amazonInfo)
    uid = amazonInfoJSON.uid
  }

  const result = await ordersCreate({
    sellerId: getSellerId(),
    uid: uid,
    goodsIds: goodsIds.value,
    originCountry: defaultAdres.value.country,
    originProvince: defaultAdres.value.province,
    originCity: defaultAdres.value.city,
    originAddress: defaultAdres.value.address,
    originAddress2: defaultAdres.value.address2,
    packType: packagingType.value,
    destinationCountry: handleAdres.value[0].country,
    destinationProvince: handleAdres.value[0].province,
    destinationCity: handleAdres.value[0].city,
    destinationAddress: handleAdres.value[0].fullAddress,
    orderPlacer: sellerVal.value.firstName + ' ' + sellerVal.value.lastName,
    warehouseId: adresValId.value
  })
  if (result) {
    chuliVisible.value = true
    setTimeout(() => {
      router.go(-1)
    }, 1000)
  }
}
</script>

<style scoped>
.delivery {
  padding: 30px 40px;
}

.delivery-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.delivery-home {
  font-weight: 600;
  cursor: pointer;
}

.delivery-home span {
  margin: 0 5px;
}

.delivery-head {
  margin: 30px 0;
  font-size: 20px;
  font-weight: 550;
}

.warehousing {
  overflow: hidden;
  border: 1px solid #d1d1d1;
  border-radius: 5px;
}

.warehousing-header {
  padding: 30px;
  font-size: 18px;
  color: #333;
  background: #f3f3f5;
  box-sizing: border-box;
}

.warehousing-content {
  position: relative;
  display: flex;
  padding: 20px 30px;
  box-sizing: border-box;
  flex-direction: row;
}

.warehousing-content .div .tit {
  font-size: 18px;
  font-weight: 550;
}

.warehousing-content .div {
  margin-right: 200px;
}

.warehousing-content .div:last-child {
  margin-right: 0;
}

::v-deep .address {
  font-size: 16px;
  color: #5797f3;
  cursor: pointer;
}

.warehousing-content .div .el-radio-group {
  display: flex;
  flex-direction: column;
}

.InventoryPlan {
  position: absolute;
  right: 20px;
  bottom: 30px;
  height: 50px;
  padding: 0 30px;
  font-size: 16px;
  line-height: 50px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
  border-radius: 100px;
}

.allProducts {
  margin-top: 30px;
}

.all-header {
  display: flex;
  justify-content: space-between;
}

.all-header .tit {
  font-size: 20px;
}

.add-disabled {
  height: 40px;
  padding: 0 50px;
  line-height: 40px;
  color: #fff;
  background: #999;
  border-radius: 20px;
}

.add-disabled:hover {
  color: #fff;
  background: #999;
}

.addCommodity {
  height: 40px;
  padding: 0 50px;
  line-height: 40px;
  color: #000;
  cursor: pointer;
  background: #febd69;
  border: none;
  border-radius: 20px;
}

.el-dialog-content .input {
  width: 200px;
}

.el-dialog-content ::v-deep .table {
  margin-top: 100px;
}

.shop-div {
  display: flex;
  align-items: center;
  justify-content: center;
}

.shop-div .imgStyle {
  margin-right: 10px;
}

.imgStyle {
  width: 100px;
}

.elPagination {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

.continue {
  display: flex;
  padding: 0 50px;
  box-sizing: border-box;
  flex-direction: row;
  justify-content: flex-end;
}

.continue div {
  width: 150px;
  height: 40px;
  margin-top: 30px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  background: #febd69;
  border-radius: 20px;
}

::v-deep .fahuo {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  font-weight: 600;
}

::v-deep .fahuo-footer {
  display: flex;
  flex-direction: row;
  justify-content: center;
}

::v-deep .fahuo-footer .el-button {
  color: #000;
  background: #febd69;
  border: 1px solid #febd69;
}
</style>
