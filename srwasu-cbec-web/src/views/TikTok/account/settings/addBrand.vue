<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-24 15:58:03
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <div class="view-wrap">
    <div class="flex-box hover-pointer" @click="goPage('/account/settings/qualification?type=Brand')">
      <el-icon color="#0000008c">
        <ArrowLeft />
      </el-icon>
      <span class="color-c">Brand qualification</span>
    </div>
    <div class="color-b font-b m-b-20" style="font-size: 28px">Add authorization</div>

    <el-card shadow="never" class="m-b-10 font-14">
      <span class="font-b color-b">Authorization type: </span>
      <span class="font-b color-c"> Proof of Purchase Seller </span>
      <span class="font-b color-g hover-pointer" @click="showBrandDialog = true"> Change</span>
    </el-card>

    <el-card shadow="never">
      <div class="font-20 color-b font-b m-b-30">
        <div class="flex-box">
          <div v-if="authorizationType === 'owner'">
            Trademark information
            <el-tooltip
              content="You can find reference trademark certificate information at https://www.gov.uk/browse/business/intellectual-property or https://www.wipo.int/portal/en/index.html"
              placement="right">
              <el-icon color="#0000008c">
                <QuestionFilled />
              </el-icon>
            </el-tooltip>
          </div>
          <div v-else-if="authorizationType === 'receipt'">Proof of Purchase Seller</div>
          <div v-else>
            Brand Information
            <el-tooltip
              content="Click policy details to learn how to submit the brand authorization: https://seller-my.tiktok.com/university/essay?knowledge_id=7753769807415042&from=policy&role=1&identity=1"
              placement="right">
              <el-icon color="#0000008c">
                <QuestionFilled />
              </el-icon>
            </el-tooltip>
          </div>
        </div>
      </div>

      <!-- 表单 -->
      <el-form ref="formRef" :model="form" :rules="rules" size="large" label-position="top" hide-required-asterisk>

        <el-row :gutter="20" justify="space-between">
          <el-col :span="12">
            <el-form-item label="Trademark owner" prop="owner">
              <template #label>
                <div class="flex-box">
                  <span class="font-14 color-b font-b">Trademark owner</span>
                </div>
              </template>
              <el-input v-model="form.owner" maxlength="100" show-word-limit placeholder="Enter the trademark owner" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="Trademark name" prop="trademarkName">
              <template #label>
                <div class="flex-box">
                  <span class="font-14 color-b font-b">Trademark name</span>
                </div>
              </template>
              <el-input
v-model="form.trademarkName" maxlength="100" show-word-limit
                placeholder="Enter the trademark name" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20" justify="space-between">
          <el-col :span="12">
            <el-form-item label="Registration number" prop="registrationNumber">
              <template #label>
                <div class="flex-box">
                  <span class="font-14 color-b font-b">Registration number</span>
                </div>
              </template>
              <el-input
v-model="form.registrationNumber" maxlength="100" show-word-limit
                placeholder="Enter the registration number" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="Brand name" prop="brandName">
              <template #label>
                <div class="flex-box">
                  <span class="font-14 color-b font-b">Brand name</span>
                  <el-tooltip
                    content="The brand name is the name of the brand that is used to identify the product or shop, which could be different from the trademark."
                    placement="top">
                    <el-icon color="#0000008c">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
              </template>
              <el-input v-model="form.brandName" maxlength="100" show-word-limit placeholder="Enter the brand name" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="Country or region" prop="region">
          <template #label>
            <div class="flex-box">
              <span class="font-14 color-b font-b">Country or region</span>
            </div>
          </template>
          <el-select v-model="form.region" disabled placeholder="Enter the country or region" style="width: 100%">
            <el-option label="Malasyla" value="Malasyla" />
          </el-select>
        </el-form-item>

        <el-row :gutter="20" justify="space-between">
          <el-col :span="12">
            <el-form-item label="Trademark registration application date" prop="trademarkStartTime">
              <template #label>
                <div class="flex-box">
                  <span class="font-14 color-b font-b">Trademark registration application date</span>
                </div>
              </template>
              <el-date-picker
v-model="form.trademarkStartTime" style="width: 100%" type="date"
                placeholder="Select the trademark registration application date" :editable="false" format="YYYY/MM/DD"
                value-format="YYYY-MM-DD hh:mm:ss" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="Expiry date" prop="expiryDate">
              <template #label>
                <div class="flex-box">
                  <span class="font-14 color-b font-b">Expiry date</span>
                </div>
              </template>
              <el-date-picker
v-model="form.trademarkEndTime" style="width: 100%" type="date"
                placeholder="Select the expiry date" :editable="false" format="YYYY/MM/DD"
                value-format="YYYY-MM-DD hh:mm:ss" :disabled="!form.trademarkStartTime" :disabled-date="disabledDate" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="Category" prop="category">
          <template #label>
            <div class="flex-box">
              <span class="font-14 color-b font-b">Category</span>
              <el-tooltip
content="The trademark classes define the types of goods to which this trademark applies."
                placement="top">
                <el-icon color="#0000008c">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
          </template>
          <div style="width: 100%">
            <div class="font-12 color-c font-b-500">The classes of goods you can sell under this trademark
            </div>

            <el-cascader
style="width: 100%" v-model="categoryData" :options="categoryList" :props="props" clearable
              filterable placeholder="Select the category" @change="categoryChange">
              <template #default="scope">
                <div class="" style="max-width: 800px;">
                  <span>{{ scope.data.label }} = </span>
                  <span>{{ scope.data.value }}</span>
                </div>
              </template>
            </el-cascader>
          </div>
        </el-form-item>

        <el-form-item label="Upload trademark certificate" prop="trademarkCertificate">
          <template #label>
            <div class="flex-box">
              <span class="font-14 color-b font-b">Upload trademark certificate</span>
            </div>
          </template>
          <div class="bg-box-c" style="width: 100%">
            <div class="font-14 color-c font-b-500 m-b-20">
              Upload 1 to 4 pictures. PDF, PNG, JPG and JPEG files under 5 MB are supported. The image must be
              greater than
              600*600 px.
              <span class="font-14 color-g font-b">View sample</span>
            </div>
            <div class="flex-box">
              <el-upload
v-model:file-list="fileList" multiple :limit="4" accept=".JPG, .PNG, .JPEG, .PDF"
                action="http://192.168.10.166:48080/admin-api/infra/file/upload" list-type="picture-card"
                :on-preview="lookImg" :on-success="uploadSuccess">
                <div class="flex-box flex-jc-c" style="flex-direction: column;">
                  <el-icon color="#0000008c" class="m-b-10">
                    <Picture />
                  </el-icon>
                  <div class="font-12 color-b font-b-500">Upload files</div>
                  <div class="font-12 color-b font-b-500">({{ fileList.length }}/4)</div>
                </div>
              </el-upload>
              <el-dialog v-model="dialogVisible">
                <img w-full :src="dialogImageUrl" alt="Preview Image" style="width: 100%" />
              </el-dialog>
            </div>
          </div>
        </el-form-item>
      </el-form>
    </el-card>

    <el-affix position="bottom" :offset="0">
      <div class="flex-box flex-jc-e" style="padding: 20px 0;background-color: #f5f7f9;">
        <el-button color="#ddd" @click="goPage('/account/settings/qualification?type=Brand')">Cancel</el-button>
        <el-button color="#009995" @click="formCheck(formRef)">OK</el-button>
      </div>
    </el-affix>
  </div>

  <!-- 选择授权类型弹窗 -->
  <authorizationDialog v-model="showBrandDialog" />
</template>

<script lang="ts" setup>
import authorizationDialog from './components/Authorization.vue'
import { ref, reactive, onMounted } from 'vue'
import { addBrand } from '@/api/tiktok/account'
import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()
const authorizationType = $route.query.type

let showBrandDialog = ref(false)

onMounted(() => {

})

const formRef = ref()
let form = reactive<any>({
  type: 0,
  owner: '',
  trademarkName: '',
  registrationNumber: '',
  brandName: '',
  region: 'Malaysla',
  trademarkStartTime: '',
  trademarkEndTime: '',
  category: '',
  trademarkCertificate: '',
})
const rules = {
  owner: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  trademarkName: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  registrationNumber: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  brandName: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  region: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  trademarkStartTime: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  trademarkEndTime: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  category: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  trademarkCertificate: [{ required: true, message: 'This field is required', trigger: 'change' }],
}

const formCheck = async (formRef) => {
  if (!formRef) return
  await formRef.validate(async (valid, fields) => {
    if (valid) {
      await addBrand(form)
      goPage('/account/settings/qualification?type=Brand')
    }
  })
}

// 商品分类
const categoryList = [
  {
    label: 'CL01',
    value: 'Home Improvement, Computers & Office Equipment',
  },
  {
    label: 'CL02',
    value: 'Home Improvement, Toys & Hobbies, Computers & Office Equipment',
  },
  {
    label: 'CL03',
    value: 'Home Supplies, Beauty & Personal Care, Pet Supplies, Baby & Maternity, Shoes, Automotive & Motorcycle',
  },
  {
    label: 'CL04',
    value: 'Home Supplies, Automotive & Motorcycle, Home Improvement, Shoes',
  },
  {
    label: 'CL05',
    value: 'Pet Supplies, Baby & Maternity, Health, Beauty & Personal Care, Home Supplies, Automotive & Motorcycle',
  },
  {
    label: 'CL06',
    value: 'Home Improvement, Tools & Hardware, Collectibles',
  },
  {
    label: 'CL07',
    value: 'Textiles & Soft Furnishings, Household Appliances, Tools & Hardware, Shoes',
  },

  {
    label: 'CL08',
    value: 'Kitchenware, Pet Supplies, Home Improvement, Tools & Hardware, Beauty & Personal Care',
  },
  {
    label: 'CL09',
    value: `Kids' Fashion, Fashion Accessories, Sports & Outdoor, Household Appliances, Computers & Office Equipment, Phones & Electronics, Automotive & Motorcycle, Home Improvement, Tools & Hardware, Collectibles, Shoes, PPE Auto Test Category L1, Beauty & Personal Care`,
  },
  {
    label: 'CL10',
    value: 'Baby & Maternity, Health, Shoes, Beauty & Personal Care',
  },
]
const categoryData = ref([])
const props = { multiple: true }
const categoryChange = (val) => {
  const categoryList = val.map(item => { return item[0] })
  form.category = categoryList.join('-')
}
// ----------------------------------------------------------------

// 上传
const fileList = ref([])
const uploadSuccess = (res) => {
  form.trademarkCertificate = form.trademarkCertificate.concat(`${res.data},`)
}
const dialogImageUrl = ref('')
const dialogVisible = ref(false)
const lookImg = (file) => {
  dialogImageUrl.value = file.url!
  dialogVisible.value = true
}
// ----------------------------------------------------------------

//时间选择器禁用
const disabledDate = (datetime) => {
  const date = +new Date(datetime)
  const newDate = +new Date(form.trademarkStartTime).setHours(0, 0, 0, 0)
  if (date <= newDate) {
    return true
  } else {
    return false
  }
}

const goPage = (path) => {
  $router.push(path)
}
</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.bg-box-c {
  padding: 10px;
  background-color: #f5f5f5;
  border-radius: 5px;
}

.bg-box-b {
  padding: 10px;
  background-color: #e1ecfe;
  border-radius: 5px;
}

.upload-box {
  width: 130px;
  height: 130px;
  margin-right: 20px;
  cursor: pointer;
  background-color: #fff;
  border: 1px dashed #f5f5f5;
  border-radius: 5px;
  flex-direction: column;

  &:hover {
    border-color: #009995;
  }
}

.pdf-file {
  position: relative;
  display: flex;
  width: 130px;
  height: 130px;
  margin-right: 20px;
  overflow: hidden;
  background-color: #fff;
  border: 1px solid #ccc;
  border-radius: 5px;
  align-items: center;
  justify-content: center;

  &:hover {
    &::after {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background-color: #1f223190;
      content: '';
    }
  }

  .pdf-icon {
    position: absolute;
    top: 50%;
    left: 50%;
    z-index: 2;
    display: flex;
    width: 100%;
    transform: translate(-50%, -50%);
    justify-content: space-around;
  }

  img {
    width: 38px;
    height: 50px;
  }
}
</style>
