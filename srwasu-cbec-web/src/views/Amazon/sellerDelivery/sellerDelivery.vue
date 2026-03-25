<template>
  <div class="contract">
    <div class="account-header">
      <div class="account-home" @click="back">管理FBA</div>
      <span>></span>
      <div>转为卖家配送</div>
    </div>
    <div class="contract-tit">转为卖家发货</div>
    <div class="contract-tisp">
      亚马逊物流要求每个商品上具有可扫描条码。为了满足此要求，您可以<br />
      使用商品上已有的符合要求的制造商条形码（UPC、EMA 、JAN 或 ISBN）<br />
      在您的卖家账户中打印亚马逊条形码（FNSKU）并亲自粘贴<br />
      For more information,see or watch our video in Seller University<br />
      虽然使用制造商条形码追踪的库存是网络中的无需贴标签的共享库存，我们仍会将不同卖家的库存置放在不同的位置，我们的配送系统会追踪库存的来源，出现库存问题时，可以将其考虑在内.<br />
    </div>
    <div class="table">
      <el-table :data="tableData" :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" border="1">
        <el-table-column prop="fullName" label="卖家" />
        <el-table-column prop="spuImgsList" label="商品信息">
          <template #default="scope">
            <div class="tab-div">
              <img :src="scope.row.spuImgsList?.[0]?.imgUrl" class="imgStyle" />
              <div>{{ scope.row.title }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="address" label="当前订单配送方法">

          <template #default="scope">
            <div class="tab-div">
              <span v-if="scope.row.agreement == 1">亚马逊配送</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="spuNumber" label="条码类型" />
      </el-table>
      <div class="tab-foter">
        <div @click="back">返回</div>
        <div @click="submit">转为卖家配送</div>
      </div>
    </div>

    <el-dialog v-model="dialogVisible" title="" width="20%" top="5%" :before-close="handleClose">
      <div class="fahuo">
        <span>发货成功</span>
      </div>

      <template #footer>
        <span class="fahuo-footer">
          <el-button type="primary" @click="returnFba">返回首页</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { getGoods, accountInfo, updateAgreement, getUserId } from '@/api/amazon/index.ts'

//
const route = useRoute()
const router = useRouter()
const sellerVal = ref()
const tableData = ref([])
const fullName = ref()
const dialogVisible = ref(false)

async function init() {
  try {
    const result = await getGoods({
      id: route.query.id
    })
    tableData.value.push(result)
    tableData.value[0].fullName = fullName.value
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

async function sellerInfo() {
  console.log('getUserId', getUserId())
  try {
    const result = await accountInfo({ uid: getUserId() })
    sellerVal.value = result
    fullName.value = result.firstName + result.lastName
  } catch (error) {
    console.error('Error fetching data:', error)
  }
}

onMounted(() => {
  sellerInfo()

  init()
})

const submit = async () => {
  dialogVisible.value = true
  const result = await updateAgreement({
    id: route.query.id
  })
  console.log(result)
}

const returnFba = () => {
  dialogVisible.value = true
  setTimeout(() => {
    router.go(-1)
  }, 1000)
}

const back = () => {
  router.go(-1)
}
</script>

<style scoped>
.contract {
  width: 100%;
  height: 100vh;
  padding: 20px 30px 0;
  margin: 0 auto;
  margin-top: 0.4rem;
  overflow-y: scroll;
  font-size: 15px;
  background: #fff;
  box-sizing: border-box;
}

.account-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.account-home {
  font-weight: 600;
  cursor: pointer;
}

.account-header span {
  margin: 0 5px;
}

.contract-tit {
  margin: 30px 0;
  font-size: 20px;
  font-weight: 600;
}

.contract-tisp {
  font-size: 18px;
}

.table {
  width: 100%;
  margin-top: 40px;
}

.el-table__header ::v-deep .el-table__cell {
  height: 500px;
}

.tab-div {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
}

.tab-div img {
  width: 100px;
  margin-right: 10px;
}

.tab-foter {
  display: flex;
  justify-content: space-between;
  margin: 30px 0;
}

.tab-foter div {
  width: 120px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  cursor: pointer;
  border-radius: 20px;
}

.tab-foter div:first-child {
  background: #e0e0e0;
}

.tab-foter div:last-child {
  background: #febd69;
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
