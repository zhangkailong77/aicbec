<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-19 11:57:12
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <el-card class="box-card">
      <div class="title-cls"> 账户信息 <el-button @click="dialogFormVisible = true" type="warning" link>
          <h3>编辑</h3>
        </el-button></div>
      <div class="main-content">
        <div class="main-content-line">
          <div>公司全称（中）：</div>
          <div>{{ from.companyCnhName }}</div>
        </div>
        <div class="main-content-line">
          <div>公司全称（英）：</div>
          <div>{{ from.companyEngName }}</div>
        </div>
        <div class="main-content-line">
          <div>企业法人（中）：</div>
          <div>{{ from.companyCnhLegalPerson }}</div>
        </div>
        <div class="main-content-line">
          <div>企业法人（英）：</div>
          <div>{{ from.companyEngLegalPerson }}</div>
        </div>
        <div class="main-content-line">
          <div>地址（中）：</div>
          <div>{{ from.companyCnhAddress }}</div>
        </div>
        <div class="main-content-line">
          <div>地址（英）：</div>
          <div>{{ from.companyEngAddress }}</div>
        </div>
        <div class="main-content-line">
          <div>联系方式：</div>
          <div>{{ from.telephone }}</div>
        </div>
        <div class="main-content-line">
          <div>传真：</div>
          <div>{{ from.fax }}</div>
        </div>
        <div class="main-content-line">
          <div>Email：</div>
          <div>{{ from.email }}</div>
        </div>
      </div>
    </el-card>
    <el-card class="box-card" style="margin-top: 30px">
      <div class="title-cls"> 店铺预览 </div>
      <div class="main-content main-content2">
        <!-- <el-skeleton :loading="loading" animated>
          <Echart :height="300" :options="pieOptionsData" />
          
        </el-skeleton> -->
        <div class="charts-box" style="width: 140px; height: auto">
          <el-progress type="circle" :percentage="25" :strokeWidth="18" color="#6da974" />
        </div>
        <div class="text-box">
          实时支付：<span class="do-cls">$9240.19</span> ，已超过
          <span class="do-cls">38.26％</span> 同行卖家
        </div>
      </div>
    </el-card>
  </div>


  <el-dialog v-model="dialogFormVisible" title="编辑" width="500">
    <el-form :model="from" :rules="rules" ref="ruleFormRef">
      <el-form-item label="公司全称（中）" prop="companyCnhName">
        <el-input v-model="from.companyCnhName" autocomplete="off" />
      </el-form-item>
      <el-form-item label="公司全称（英）" prop="companyEngName">
        <el-input v-model="from.companyEngName" autocomplete="off" />
      </el-form-item>
      <el-form-item label="企业法人（中）" prop="companyCnhLegalPerson">
        <el-input v-model="from.companyCnhLegalPerson" autocomplete="off" />
      </el-form-item>
      <el-form-item label="企业法人（英）" prop="companyEngLegalPerson">
        <el-input v-model="from.companyEngLegalPerson" autocomplete="off" />
      </el-form-item>
      <el-form-item label="地址（中）" prop="companyCnhAddress">
        <el-input v-model="from.companyCnhAddress" autocomplete="off" />
      </el-form-item>
      <el-form-item label="地址（英）" prop="companyEngAddress">
        <el-input v-model="from.companyEngAddress" autocomplete="off" />
      </el-form-item>
      <el-form-item label="联系方式" prop="telephone">
        <el-input v-model="from.telephone" autocomplete="off" />
      </el-form-item>
      <el-form-item label="传真" prop="fax">
        <el-input v-model="from.fax" autocomplete="off" />
      </el-form-item>
      <el-form-item label="Email" prop="email">
        <el-input v-model="from.email" autocomplete="off" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="cancel">取消</el-button>
        <el-button type="primary" @click="confirm(ruleFormRef)">
          保存
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue'
// import { set } from 'lodash-es'
// import { EChartsOption } from 'echarts'
// import { circleOption } from './echarts-data'
import { ElMessage } from 'element-plus'
import * as AliExpressApi from '@/api/aliExpress/account'

defineOptions({ name: 'AccountInfo' })

const ruleFormRef = ref()
const dialogFormVisible = ref(false)
// const pieOptionsData = reactive<EChartsOption>(circleOption) as EChartsOption

const from = ref({
  id: "",
  companyCnhName: "",
  companyEngName: "",
  companyCnhLegalPerson: "",
  companyEngLegalPerson: "",
  companyCnhAddress: "",
  companyEngAddress: "",
  telephone: "",
  fax: "",
  email: "",

  "storeLogoUrl": "",
  "storeIntroduce": "",
  "storeBuyKeyword": "",
  "storeBuyKeywords": [],
  "storeSellKeyword": "",
  "storeSellKeywords": [],
  "storeBannerUrl": "",
  "storeBannerOpenType": false,
  "createName": "",
  "storeStyle": "",
  "storeColorMatching": ""
  
})

const rules = reactive({
  companyCnhName: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  companyEngName: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  companyCnhLegalPerson: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  companyEngLegalPerson: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  companyCnhAddress: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  companyEngAddress: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  telephone: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  fax: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
  email: [
    { required: true, message: '不能为空', trigger: 'blur' },
  ],
})

/** 查询账户信息 */
const getAccount = async () => {
  const data = await AliExpressApi.getStoreInfo()
  console.log(data)
  if (data) {
    from.value = data;
  }
  // from.value.companyCnhName = data.companyCnhName;
  // from.value.companyEngName = data.companyEngName;
  // from.value.companyCnhLegalPerson = data.companyCnhLegalPerson;
  // from.value.companyEngLegalPerson = data.companyEngLegalPerson;
  // from.value.companyCnhAddress = data.companyCnhAddress;
  // from.value.companyEngAddress = data.companyEngAddress;
  // from.value.telephone = data.telephone;
  // from.value.fax = data.fax;
  // from.value.email = data.email;
  // from.value.id = data.id;
}

const cancel = () => {
  dialogFormVisible.value = false
  getAccount();
}

const confirm = async (formEl) => {
  if (!formEl) return
  let data = await formEl.validate();
  // console.log(data)
  if (data) {
    // alert(data.id)
    if (data.id) {
      await AliExpressApi.updateStoreInfo(from.value);
    }
    else {
      await AliExpressApi.createStoreInfo(from.value);
    }
    ElMessage({
      message: '保存成功',
      type: 'success',
    })
    dialogFormVisible.value = false
  }
}

/** 初始化 **/
onMounted(async () => {
  await getAccount()
})

// 用户来源
// const getUserAccessSource = async () => {
//   const data = [
//     { value: 335, name: 'analysis.directAccess' },
//     { value: 310, name: 'analysis.mailMarketing' },
//     { value: 234, name: 'analysis.allianceAdvertising' },
//     { value: 135, name: 'analysis.videoAdvertising' },
//     { value: 1548, name: 'analysis.searchEngines' }
//   ]
//   set(
//     pieOptionsData,
//     'legend.data',
//     data.map((v) => t(v.name))
//   )
//   set(pieOptionsData, 'series.data', data)
// }
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}

.main-content {
  padding-left: 60px;
  padding-bottom: 20px;
  font-size: 14px;
  color: #363636;

  .main-content-line {
    margin-bottom: 20px;
    font-weight: 700;
    font-size: 14px;
    display: flex;

    >div:nth-child(1) {
      width: 120px;
      text-align: right;
      min-width: 96px;
    }
  }
}

.title-cls {
  color: #000;
  font-weight: bold;
  margin-bottom: 20px;
  padding: 20px 10px;
}

.main-content2 {
  display: flex;
  align-items: center;
  justify-content: center;
}

.text-box {
  margin-left: 15px;
  font-size: 22px;
  font-weight: 700;
  color: #333;
}

.do-cls {
  color: #4297b2;
  font-size: 28px;
}
</style>
