<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-04 11:40:42
 * @FilePath: basicInfor.vue
 * @Descripttion: 
-->

<template>
  <div class="basic-infor">
    <el-form
ref="ruleFormRef" :model="ruleForm" :rules="rules" label-width="160px" class="basic-infor-ruleForm"
      :size="formSize" status-icon label-suffix=":">
      <el-form-item label="公司名称" prop="companyName">
        <el-col :span="8">
          <el-input v-model="ruleForm.companyName" />
        </el-col>
      </el-form-item>
      <el-form-item label="公司注册地" prop="country">
        <el-col :span="8">
          <el-input v-model="ruleForm.country" />
        </el-col>
      </el-form-item>
      <el-form-item label="公司运营地址">
        <el-col :span="8">
          <div style="width: 100%; height: 20px"></div>
          <div style="width: 100%">
            <el-form class="asic-infor-children" label-position="top" :size="formSize" status-icon label-suffix=":">
              <el-form-item label="街道地址" prop="area">
                <el-input v-model="ruleForm.area" />
              </el-form-item>
              <el-form-item label="城市" prop="address">
                <el-input v-model="address.city" @change="changeStr('address')" />
              </el-form-item>
              <el-form-item label="省份" prop="address">
                <el-input v-model="address.province" @change="changeStr('address')" />
              </el-form-item>
              <el-form-item label="国家/地区" prop="address">
                <el-input v-model="address.country" @change="changeStr('address')" />
              </el-form-item>
            </el-form>
          </div>
        </el-col>
      </el-form-item>
      <el-form-item label="主营一级类目" prop="businessModel">
        <el-col :span="8">
          <div class="category">
            <span>{{ businessText(ruleForm.businessModel) }}</span>
            <el-button @click="selectCategory">重选类目</el-button>
            <span></span>
            <el-tooltip class="box-item" effect="dark" content="" placement="top-start">
              <template #content>
                <div style="width: 276px">
                  请慎重选择，主营一级类目一经选定，《阿里巴巴国
                  际站中国商家会员服务合同》合同服务期每一年内仅 允许更改两次。
                </div>
              </template>
              <el-icon :size="24">
                <QuestionFilled />
              </el-icon>
            </el-tooltip>
          </div>
        </el-col>
        <div class="tips-title">大促与行业活动申报以“主营一级类目”为准，星等级以“主营一级类目”下发品量最多的二级类目进行评定；主营类目修改成功后，My
          Alibaba后台生效时间为48小时，请您耐心等待。</div>
      </el-form-item>
      <el-form-item label="主营业务" prop="mainBusiness">
        <el-row :gutter="10">
          <el-col :span="4" v-for="(item, index) in mainBusinessList" :key="index">
            <el-input v-model="mainBusinessList[index]" @change="changeStr('mainBusiness')" />
          </el-col>
        </el-row>
        <el-col :span="24">
          <div class="tips-title">请填写销售的主要产品，每项产品填入一个空格中</div>
        </el-col>
      </el-form-item>
      <el-form-item label="更多的经营产品" prop="businessProduct">
        <el-row :gutter="10">
          <template v-for="(item, index) in cbusinessProductList">
            <el-col :span="4" :key="index" v-if="index <= 4">
              <el-input v-model="cbusinessProductList[index]" @change="changeStr('businessProduct')" />
            </el-col>
          </template>
        </el-row>
        <el-row :gutter="10">
          <template v-for="(item, index) in cbusinessProductList">
            <el-col :span="4" v-if="index >= 5" :key="index">
              <el-input v-model="cbusinessProductList[index]" @change="changeStr('businessProduct')" />
            </el-col>
          </template>
        </el-row>
      </el-form-item>
      <el-form-item label="公司注册年份" prop="companyRegYear">
        <el-col :span="8">
          <el-input v-model="ruleForm.companyRegYear" />
        </el-col>
      </el-form-item>
      <el-form-item label="公司员工总数" prop="staffNum">
        <el-col :span="8">
          <el-select v-model="ruleForm.staffNum" class="m-2" placeholder="请选择公司员工总数">
            <el-option v-for="item in staffNumList" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-col>
      </el-form-item>

      <el-form-item label="公司网址" prop="companyWebsite">
        <div style="width: 100%">
          <el-row :span="24" v-for="(item, index) in companyWebsiteList" :key="index" class="input-box">
            <el-col :span="8">
              <el-input v-model="companyWebsiteList[index]" @change="changeStr('companyWebsite')" />
            </el-col>
            <el-col :span="8">
              <span style="padding-left: 10px">
                <el-icon>
                  <Plus @click="handlerAdd" />
                </el-icon>
              </span>
              <span style="padding-left: 10px" v-if="companyWebsiteList.length > 1">
                <el-icon>
                  <Minus @click="handlerRemove(index)" />
                </el-icon>
              </span>
            </el-col>
          </el-row>
          <el-col :span="24"/>
        </div>
      </el-form-item>
      <el-form-item label="公司法人代表/企业主" prop="englishName">
        <el-col :span="8">
          <el-input v-model="ruleForm.englishName" />
        </el-col>
      </el-form-item>
      <el-form-item label="办公面积" prop="officeSpace">
        <el-col :span="8">
          <el-select v-model="ruleForm.officeSpace" class="m-2" placeholder="请选择办公面积">
            <el-option v-for="item in officeSpaceList" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-col>
      </el-form-item>
      <el-form-item label="公司核心优势描述" prop="advantages">
        <el-col :span="8">
          <el-input type="textarea" v-model="ruleForm.advantages" maxlength="240" />
          <div class="tips-title">剩余： <span style="color: red">{{ 240 - ruleForm.advantages?.length }}</span> ;</div>
          <div class="tips-title">请简要描述您公司的核心优势，如：我们有20年的设计研发经验</div>
        </el-col>
      </el-form-item>
    </el-form>
  </div>
  <categoryDialog v-if="visible" :list="list" v-model:visible="visible" v-model:selected="ruleForm.businessModel" />
</template>

<script lang="ts" setup>
import { ref, reactive } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { Plus, Minus, QuestionFilled } from '@element-plus/icons-vue'
import categoryDialog from './categoryDialog.vue'
import { FormFace } from '@/api/B2B/company/baseinfo'
defineExpose({ initData, submit })
//
const props = withDefaults(
  defineProps<{
    list: { label: string; value: string }[],
  }>(),
  {
    list: () => [],
  }
)
// computed
const businessText = computed(() => {
  return (val) => {
    return props.list.find(itc => itc.value == val)?.label
  }
})
// data
const ruleFormRef = ref<FormInstance>()
const formSize = 'default'
const companyWebsiteList = ref<Array<string>>(['http://'])
const cbusinessProductList = ref<Array<string>>(['', '', '', '', '', '', '', '', '', ''])
const mainBusinessList = ref<Array<string>>(['', '', '', '', ''])
const visible = ref<boolean>(false)
const address = reactive({
  city: '城市',
  province: '省份',
  country: '国家'
})
const rules = reactive<FormRules<FormFace>>({
  businessModel: [
    {
      required: true,
      message: '请选择主营一级类目',
      trigger: 'change'
    }
  ],
  mainBusiness: [
    {
      required: true,
      message: '请填写主营业务',
      trigger: 'change'
    }
  ]
})
const ruleForm = ref<FormFace>({
  companyName: '',
  country: '',
  address: '',
  area: '',
  businessModel: '',
  mainBusiness: '',
  businessProduct: '',
  companyRegYear: '',
  staffNum: '',
  companyWebsite: '',
  englishName: '',
  officeSpace: '',
  advantages: '',
  status: 0,
  teamFactoryId: '',
  customerCase: '',
  overseasBranch: '',
  companyLogo: '',
  companyDetails: '',
  companyDisplayImage: '',
  companyExhibition: '',
  managementModel: ''
})
const officeSpaceList = ref<Array<{ label: string; value: string }>>([
  {
    value: 'above 2000 square meters',
    label: 'above 2000 square meters'
  },
  {
    value: '1001 -2000 square meters',
    label: '1001 -2000 square meters'
  },
  {
    value: '501 - 1000 square meters',
    label: '501 - 1000 square meters'
  },
  {
    value: '101 - 500 square meters',
    label: '101 - 500 square meters'
  },
  {
    value: 'below 100 square meters',
    label: 'below 100 square meters'
  }
])
const staffNumList = ref<Array<{ label: string; value: string }>>([
  {
    value: 'Above 1000 People',
    label: 'Above 1000 People'
  },
  {
    value: '501 - 1000 People',
    label: '501 - 1000 People'
  },
  {
    value: '401 - 1000 People',
    label: '401 - 1000 People'
  },
  {
    value: '301 - 1000 People',
    label: '301 - 1000 People'
  },
  {
    value: '201 - 1000 People',
    label: '201 - 1000 People'
  }
])

// function
const handlerAdd = () => {
  if (companyWebsiteList.value.length < 3) {
    companyWebsiteList.value.push('http://')
  }
}
const handlerRemove = (index) => {
  if (companyWebsiteList.value?.length > 1) {
    companyWebsiteList.value.splice(index, 1)
  }
}
const selectCategory = () => {
  visible.value = true
}

const changeStr = (str) => {
  switch (str) {
    case 'mainBusiness':
      ruleForm.value.mainBusiness = mainBusinessList.value.join(',')
      break;
    case 'address':
      let arr: string[] = [address.city, address.province, address.country]
      ruleForm.value.address = arr.join(',')
      break;
    case 'businessProduct':
      ruleForm.value.businessProduct = cbusinessProductList.value.join(',')
      break;
    case 'companyWebsite':
      ruleForm.value.companyWebsite = companyWebsiteList.value.join(',')
      break;
  }

}
const defaultData = (str, value) => {
  switch (str) {
    case 'mainBusiness':
      if (value) {
        value.split(',').map((itc, index) => {
          mainBusinessList.value[index] = itc
        })
      }
      break;
    case 'address':
      if (value) {
        address.city = value.split(',')[0]
        address.country = value.split(',')[1]
        address.province = value.split(',')[2]
      }
      break;
    case 'businessProduct':
      if (value) {
        value.split(',').map((itc, index) => {
          cbusinessProductList.value[index] = itc
        })
      }
      break;
    case 'companyWebsite':
      companyWebsiteList.value = value.split(',') || ['']
      break;
  }
}
function initData(data) {
  try {
    if (data) {
      ruleForm.value = data
      let arr: string[] = ['mainBusiness', 'address', 'businessProduct', 'companyWebsite'];
      arr.map(itc => {
        defaultData(itc, ruleForm.value[itc])
      })
    }

  } finally {

  }

}
function submit() {
  return { basicInfoForm: ruleForm.value }
}

</script>

<style scoped lang="less">
.basic-infor {
  background: #fff;

  .basic-infor-ruleForm {
    :deep(.el-form-item__label) {
      font-weight: 700;
      color: #666;
      font-size: 12px;
    }

    :deep(.el-input, .el-textarea) {
      font-size: 12px;
    }

    .asic-infor-children {
      :deep(.el-form-item__label) {
        font-size: 12px;

        font-weight: 400;
        color: #666;
      }
    }

    .tips-title {
      color: #999;
      font-size: 12px;
      line-height: 1.8;
    }

    .input-box {
      &:nth-of-type(n + 1) {
        padding-top: 10px;
      }
    }

    .category {
      display: flex;
      align-items: center;

      >span {
        padding: 0 5px;
        font-size: 12px;

        font-weight: 400;
        color: #666;
      }
    }
  }
}
</style>
