<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-29 17:20:15
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-08 11:03:02
 * @FilePath: index.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-29 17:20:15
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-29 17:27:27
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="goods-info">
    <header class="breadcrumb">
      <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/' }" v-for="item in breadcrumb" :key="item.value">{{
          item.label
        }}</el-breadcrumb-item>
      </el-breadcrumb>
    </header>
    <h3 class="title">{{ step == 0 ? '商家信息' : '验证银行信息以获得付款！' }}</h3>
    <div class="main-card" v-if="step == 0">
      <el-icon color="#E6A23C" size="16px">
        <WarnTriangleFilled />
      </el-icon>
      <span>对于新卖家，请在以下页面提交信息：</span>
      <el-link :underline="false" type="primary" @click="handlerValiter">
        主页新卖家任务卡
      </el-link>
    </div>
    <section class="card-item" v-if="step == 0">
      <el-form
        ref="ruleFormRef"
        style="max-width: 600px"
        :model="formData"
        :rules="rules"
        label-position="top"
        label-width="auto"
        class="demo-ruleForm"
      >
        <el-form-item label="Seller Type" prop="sellerType">
          <el-select v-model="formData.sellerType" v-if="formReadonly" :disabled="true">
            <el-option
              v-for="item in businessTypeList"
              :value="item.value"
              :label="item.label"
              :key="item.value"
            />
          </el-select>

          <span v-else>{{ formData.sellerType == 0 ? 'Individual' : 'Corporate' }}</span>
        </el-form-item>
        <el-form-item label="依法登记的名称/公司名称" prop="companyName">
          <el-input v-model="formData.companyName" v-if="formReadonly" />
          <span v-else>{{ formData.companyName }}</span>
        </el-form-item>
        <el-form-item label="Person in Charge" prop="businessOwnerName">
          <el-input v-model="formData.businessOwnerName" v-if="formReadonly" />
          <span v-else>{{ formData.businessOwnerName }}</span>
        </el-form-item>
        <el-form-item label="身份证号码或护照号码" prop="cardNumber">
          <el-input v-model="formData.cardNumber" v-if="formReadonly" />
          <span v-else>{{ formData.cardNumber }}</span>
        </el-form-item>
        <el-form-item label="上传身份证—正面" prop="cardUrl">
          <div class="card-url">
            <el-space>
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                style="width: 500px"
                :limit="1"
                :auto-upload="false"
                list-type="picture"
                @change="handlerUpload"
              >
                <el-button :icon="Upload">上传</el-button>
              </el-upload>
            </el-space>
          </div>
        </el-form-item>
        <el-form-item label="企业增值税" prop="addedTax">
          <el-radio-group v-model="formData.addedTax" v-if="formReadonly">
            <el-radio
              :label="item.value"
              size="large"
              :key="item.value"
              v-for="item in addedTaxList"
              >{{ item.label }}</el-radio
            >
          </el-radio-group>
          <span v-else>{{
            formData.addedTax == 0 ? 'No' : formData.addedTax == 1 ? 'Yes' : 'N/A'
          }}</span>
        </el-form-item>
        <el-form-item label="国家/地区" prop="countryAddress">
          <el-select v-model="formData.countryAddress" v-if="formReadonly">
            <el-option
              v-for="item in countryAddressList"
              :value="item.value"
              :label="item.label"
              :key="item.value"
            />
          </el-select>
          <span v-else>{{ formData.countryAddress }}</span>
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-cascader
            placeholder="Try searchingL Guide"
            :options="provincesData()"
            :disabled="!formReadonly"
            filterable
            v-model:model-value="formData.address"
          />
        </el-form-item>
        <el-form-item label="详细地址" prop="detailAddress">
          <el-input type="textarea" v-model="formData.detailAddress" v-if="formReadonly" />
          <span v-else>{{ formData.detailAddress }}</span>
        </el-form-item>
      </el-form>
    </section>
    <section class="card-item" v-else>
      <el-form
        ref="formBankRef"
        style="max-width: 600px"
        :model="formBank"
        :rules="formBankRules"
        label-position="top"
        label-width="auto"
        class="demo-ruleForm"
      >
        <el-form-item label="账户名" prop="accountName">
          <el-input v-model="formBank.accountName" v-if="formReadonly" />
          <span v-else>{{ formBank.accountName }}</span>
        </el-form-item>
        <el-form-item label="账号" prop="account">
          <el-input v-model="formBank.account" v-if="formReadonly" />
          <span v-else>{{ formBank.account }}</span>
        </el-form-item>
        <el-form-item label="Bank" prop="bank">
          <el-select v-model="formBank.bank" v-if="formReadonly" style="width: 100%;" >
            <el-option
              v-for="item in bankList"
              :value="item"
              :label="item"
              :key="item"
            />
          </el-select>

          <span v-else>{{ formBank.bank }}</span>
        </el-form-item>
        <el-form-item label="银行信息文件" prop="bankFile">
          <div class="card-url">
            <el-space>
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                style="width: 500px"
                :limit="1"
                :auto-upload="false"
                list-type="picture"
                @change="handlerUpload"
              >
                <el-button :icon="Upload">上传</el-button>
              </el-upload>
            </el-space>
          </div>
        </el-form-item>
      </el-form>
    </section>
    <section class="card-item card-btn" v-if="step == 1">
      <el-button class="back" @click="handlerSumit('back')">返回</el-button>
      <el-button @click="handlerSumit('submit')">提交</el-button>
    </section>
    <section class="card-item card-btn" v-if="step == 0">
      <el-button class="back" @click="handlerCancel" v-if="formReadonly && cacale">取消</el-button>
      <el-button @click="handlerSumit('submit')" v-if="formReadonly">提交</el-button>
      <el-button @click="handlerUpdate" v-else>修改</el-button>
    </section>
  </div>
</template>

<script setup lang="ts">
import { uploadImgs } from '@/api/lazada/goods/index'
import { businessTypeList, nav1, nav2, addedTaxList, countryAddressList,bankList } from './common'
import { ArrowRight, Upload } from '@element-plus/icons-vue'
import provinces from '@/assets/json/provinces.json'
import districts from '@/assets/json/districts.json'

const step = ref(0) // 0 填写商业信息 1 验证银行信息
const breadcrumb = ref([])
const ruleFormRef = ref()
const formData = reactive({
  addedTax: '',
  countryAddress: '',
  sellerType: 0,
  companyName: '',
  businessOwnerName: '',
  cardNumber: '',
  cardUrl: '',
  address: '',
  detailAddress: ''
})
const formBank = reactive({
  accountName: '',
  account: '',
  bank: '',
  bankFile: ''
})
const formBankRules = reactive({
  accountName: [{ required: true, trigger: 'change', message: '账户名不能为空' }],
  account: [{ required: true, trigger: 'change', message: '账号不能为空' }],
  bank: [{ required: true, trigger: 'change', message: 'Bank不能为空' }],
  bankFile: [{ required: true, trigger: 'change', message: '银行信息文件不能为空' }]
})
const formBankRef = ref()
const formReadonly = ref(true)

const cacale = ref(false)
const rules = ref({
  addedTax: [{ required: true, trigger: 'change', message: '企业增值税不能为空' }],
  countryAddress: [{ required: true, trigger: 'change', message: '国家/地区不能为空' }],
  companyName: [{ required: true, trigger: 'change', message: '依法登记的名称/公司名称不能为空' }],
  businessOwnerName: [{ required: true, trigger: 'change', message: 'Person in Charge 不能为空' }],
  cardNumber: [{ required: true, trigger: 'change', message: '身份证号码或护照号码 不能为空' }],
  cardUrl: [{ required: true, trigger: 'change', message: '上传身份证不能为空' }],
  address: [{ required: true, trigger: 'change', message: '地址不能为空' }],
  detailAddress: [{ required: true, trigger: 'change', message: '详细地址不能为空' }]
})
const fileList = ref([])

const provincesData = computed(() => {
  return () => {
    let dataJson = provinces.map((itc) => {
      let obj = {
        label: `${itc.provinceNameTh}/${itc.provinceNameEn}`,
        value: itc.provinceCode,
        children: []
      }

      let arr = districts.filter((itc) => itc.provinceCode == itc.provinceCode)
      arr.map((itv) => {
        obj.children.push({
          label: `${itv.districtNameTh}/${itv.districtNameEn}`,
          value: itv.districtCode
        })
      })
      return obj
    })
    return dataJson
  }
})

const initBreadcrumb = () => {
  if (step.value == 0) {
    breadcrumb.value = nav1
  } else if (step.value == 1) {
    breadcrumb.value = nav2
  }
}
const initData = () => {
  initBreadcrumb()
}
const handlerValiter = () => {
  step.value = 1
  initBreadcrumb()
}
const handlerUpload = async (file) => {
  const res = await uploadImgs({ file: file.raw, name: 'idCard' })
  formData.cardUrl = res.data
}
const handlerUpdate = () => {
  if (step.value == 0) {
    formReadonly.value = !formReadonly.value
    cacale.value = true
  }
}
const handlerCancel = () => {
  if (step.value == 0) {
    formReadonly.value = !formReadonly.value
    cacale.value = false
    // 调接口查询数据重新复制
  }
}
const handlerSumit = (type) => {
  if (type == 'back') {
    step.value = 0
  } else if (type == 'submit') {
    if (step.value == 0) {
      // 商家信息提交
      if (!ruleFormRef.value) return
      ruleFormRef.value.validate((valid, fields) => {
        if (valid) {
          console.log('校验通过', formData)
          formReadonly.value = false
        } else {
          console.log('error submit!', fields)
        }
      })
    } else if (step.value == 1) {
      // 银行卡信息提交
    }
  }
}
onMounted(() => {
  initData()
})
</script>

<style lang="scss" scoped>
$ct1: rgb(0 0 0 / 65%);

* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.goods-info {
  width: 100%;
  height: 100%;
  padding: 12px 24px;
  margin: 0 auto;

  .breadcrumb {
    margin-bottom: 16px;
  }

  .main-card {
    display: flex;
    padding: 8px 16px;
    gap: 5px;
    margin-bottom: 16px;
    font-size: 14px;
    color: #4f5669;
    background-color: rgb(225 159 11 / 15%);
    border-radius: 8px;
    align-items: center;
  }

  > .title {
    position: relative;
    display: flex;
    margin-right: 4px;
    font-size: 24px;
    font-weight: 600;
    color: $ct1;
    align-items: center;
  }

  .card-item {
    min-width: 100px;
    padding: 12px 20px 16px;
    margin-bottom: 16px;
    overflow: hidden;
    background: #fff;
    border: 0 solid transparent;
    border-radius: 18px;
    box-shadow: 0 1px 12px 1px rgb(132 152 208 / 7%);

    :deep(.el-input) {
      height: 32px;
      border-radius: 8px;
    }

    :deep(.el-form-item__label) {
      font-size: 14px;
      color: #4f5669;
    }

    > .title {
      margin-bottom: 20px;

      .text {
        font-size: 20px;
        font-style: normal;
        font-weight: 700;
        line-height: 23px;
        color: #2e3346;
      }

      .sub-title {
        margin-top: 8px;
        margin-bottom: 16px;
        font-family: Roboto;
        font-size: 14px;
        font-style: normal;
        font-weight: 400;
        line-height: 16px;
        color: #595f6d;
      }
    }
  }

  .card-btn {
    display: flex;
    justify-content: flex-end;

    :deep(.back.el-button) {
      color: rgb(0 0 0 / 65%);
      background: #fff;
      border-color: #c4c6cf;
      border-style: solid;
    }

    :deep(.el-button) {
      height: 32px;
      padding: 0 12px;
      font-size: 14px;
      color: #fff;
      background: #1a71ff;
      border-color: transparent;
      border-style: solid;
      border-width: 1px;
      border-radius: 8px;
    }
  }
}
</style>
