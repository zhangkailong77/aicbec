<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-24 17:22:36
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <div class="view-wrap">
    <div class="flex-box hover-pointer" @click="goPage('/account/settings/qualification?type=Category')">
      <el-icon color="#0000008c">
        <ArrowLeft />
      </el-icon>
      <span class="color-c">Category qualification</span>
    </div>
    <div class="color-b font-b m-b-20" style="font-size: 28px">Add Category Authorization</div>

    <el-card shadow="never" class="m-b-20">
      <div class="font-20 color-b font-b m-b-30">Category information</div>
      <div class="font-14 color-b font-b m-b-10">Categories</div>
      <el-cascader
style="width: 100%" v-model="cascaderData" :options="optionData" :props="props" clearable filterable
        @change="cascaderChange" />
    </el-card>

    <div class="data-wrap">
      <template v-if="cascaderData.length">
        <template v-for="(item, index) in dataList" :key="index">
          <el-card shadow="never" class="m-b-20">
            <div class="font-20 color-b font-b m-b-30">Qualification Information for {{ item.for }}</div>
            <div class="flex-box m-b-20">
              <div class="font-14 color-b font-b">Available categories</div>
              <el-tooltip
                content="Fill in details to validate the applicable categories that you're qualified to apply for."
                placement="top">
                <el-icon color="#0000008c">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
            <div class="m-b-20">
              <div class="font-14 color-b font-b-500" v-for="detail in item.details" :key="detail">{{ detail }}</div>
            </div>

            <div class="bg-box-c m-b-20" style="padding-bottom: 20px;" v-for="(type, t) in item.types" :key="t">
              <div class="font-14 color-c font-b">{{ type.fullName }}</div>
              <div style="height: 1px;margin: 20px 0;background-color: #dcdcdc;"></div>
              <div class="font-14 color-c font-b-500">{{ type.describe }}</div>

              <div class="flex-box" style="margin: 10px 0 20px">
                <el-upload
v-model:file-list="type.fileList" multiple :limit="5" accept=".JPG, .PNG, .JPEG, .PDF"
                  action="http://192.168.10.166:48080/admin-api/infra/file/upload" list-type="picture-card"
                  :on-preview="lookImg" :on-success="uploadSuccess">
                  <div class="flex-box flex-jc-c" style="flex-direction: column;">
                    <el-icon color="#0000008c" class="m-b-10">
                      <Picture />
                    </el-icon>
                    <div class="font-12 color-b font-b-500">Upload files</div>
                    <div class="font-12 color-b font-b-500">({{ type.fileList.length }}/5)</div>
                  </div>
                </el-upload>
              </div>

              <template v-if="type.expiryDate !== undefined">
                <div class="font-14 color-b font-b-500 m-b-10">Expiry date</div>
                <el-date-picker
style="flex: 1" v-model="type.expiryDate" type="date" placeholder="Enter expiry date"
                  :editable="false" clearable :disabled="type.alwaysValid" :disabled-date="disabledDate"
                  format="DD/MM/YYYY" value-format="YYYY-MM-DD hh:mm:ss" />
                <el-checkbox class="m-l-10" v-model="type.alwaysValid" label="Always valid" />
              </template>

            </div>
          </el-card>
        </template>
      </template>
    </div>

    <el-affix position="bottom" :offset="0">
      <div class="flex-box flex-jc-e" style="padding: 20px 0;background-color: #f5f7f9;">
        <el-button color="#ddd" @click="goPage('/account/settings/qualification?type=Category')">Cancel</el-button>
        <el-button color="#009995" :disabled="isDisabled" @click="submit"> Submit </el-button>
      </div>
    </el-affix>
  </div>

  <el-dialog v-model="dialogVisible">
    <img w-full :src="dialogImageUrl" alt="Preview Image" style="width: 100%" />
  </el-dialog>
</template>

<script lang="ts" setup>
import categoryData from '@/assets/map/json/mock.json'
import { ref, reactive, watch } from 'vue'
import { addCategory } from '@/api/tiktok/account'
import { useRouter, useRoute } from 'vue-router';
import { any } from 'vue-types';
const $router = useRouter()
const $route = useRoute()

// 商品分类
let optionData = ref<any>([])
const getAllProductType = async () => {
  categoryData.forEach((element) => {
    let { '一级类目': firstCategory, '二级类目': secondCategory, '三级类目': thirdCategory } = element;

    if (firstCategory) {
      let d1 = { value: firstCategory, label: firstCategory, children: [] };
      optionData.value.push(d1);

      let d2 = { value: secondCategory, label: secondCategory, children: [] };
      d1.children.push(d2);

      let d3 = { value: thirdCategory, label: thirdCategory };
      d2.children.push(d3);
    } else if (secondCategory && thirdCategory) {
      let d2 = { value: secondCategory, label: secondCategory, children: [] };
      let lastFirstCategory = optionData.value[optionData.value.length - 1];
      lastFirstCategory.children.push(d2);

      let d3 = { value: thirdCategory, label: thirdCategory };
      d2.children.push(d3);
    } else if (thirdCategory) {
      let d3 = { value: thirdCategory, label: thirdCategory, children: [] };
      let lastSecondCategory = optionData.value[optionData.value.length - 1].children;
      lastSecondCategory[lastSecondCategory.length - 1].children.push(d3);
    }
  })
}
const props = { multiple: true }
getAllProductType()
const cascaderData = ref([])
// ----------------------------------------------------------------

// 数据模板
let dataList = ref<any>([])
let isDisabled = ref(true)
watch(
  () => dataList,
  () => {
    dataList.value.forEach((item) => {
      for (const type of item.types) {
        if ((type.expiryDate !== undefined && !type.expiryDate) || !type.fileList.length) {
          isDisabled.value = true
          break
        }
        isDisabled.value = false
      }
    })
  },
  { deep: true }
)

const submit = async () => {
  let list: any = []
  dataList.value.forEach((item) => {
    const data = {
      title: item.for,
      categoryName: item.details.join(','),
      ssm: extractUrl(item.types[0].fileList),
      ssmEndTime: item.types[0].expiryDate,
      powerAttorney: extractUrl(item.types[1].fileList),// 授权委托书url
      pendTime: item.types[1].expiryDate,// 授权委托书到期日
      invoice: extractUrl(item.types[2].fileList),// 发票url
      certification: extractUrl(item.types[3].fileList),// 产品注册号或合格证url
    }
    list.push(data)
  })
  await addCategory(list)
  goPage('/account/settings/qualification?type=Category')
}

const extractUrl = (fileList) => {
  const list = fileList.map((file: any) => {
    return file.response ? file.response.data : file.url
  })
  return list.join(',')
}

const createDataTemplate = (item) => {
  return {
    key: item[0],
    for: item[0],
    details: [`${item[0]} - ${item[1]} - ${item[2]}`],
    types: [
      {
        fullName: 'Business Registration Certificate (SSM)',
        describe: 'Kindly upload a copy of your business registration certificate and ensure that (1) The Company Name displayed on the documentation matches the registered legal entity name on TikTok Shop, and (2) The business registration certificate remains valid.Upload 1-5 pictures. PDF, PNG, JPG and JPEG files under 5 MB are supported. Image must be greater than 600*600 px.',
        fileList: [],
        expiryDate: '',
        alwaysValid: false,
      },
      {
        fullName: 'Letter of Authorization',
        describe: 'Kindly provide letter authorization from brand owner/distributor and ensure that (1) The authorized company displayed on the documentation matches the registered legal entity name on TikTok Shop, and (2) The authorization letter remains valid.Upload 1-5 pictures. PDF, PNG, JPG and JPEG files under 5 MB are supported. Image must be greater than 600*600 px.',
        fileList: [],
        expiryDate: '',
        alwaysValid: false,
      },
      {
        fullName: 'Proof of purchases (Invoices)(Optional)',
        describe: `Please submit a copy of the proof of purchase and ensure that the customer's name matches the legal entity name of the seller.Upload 1-5 pictures. PDF, PNG, JPG and JPEG files under 5 MB are supported. Image must be greater than 600*600 px.`,
        fileList: [],
      },
      {
        fullName: 'Product registration number or certification',
        describe: 'Please submit either of the following: (1) MAL code, either photo of the product with the meditag or search result in Quest3, (2) NPRA letter of product classification (3) Food safety certification for the product, such as MeSTI, HAACP, GMP, or ISO 22000.Upload 1-5 pictures. PDF, PNG, JPG and JPEG files under 5 MB are supported. Image must be greater than 600*600 px.',
        fileList: [],
      },
    ],
  };
}
const cascaderChange = (value) => {
  dataList.value = []
  if (value && value.length) {
    for (const item of value) {
      let dataFound = true
      for (const data of dataList.value) {
        if (data.key === item[0]) {
          const detali = `${item[0]} - ${item[1]} - ${item[2]}`
          if (!data.details.includes(detali)) data.details.push(detali)
          dataFound = false
          break
        }
      }
      if (dataFound) {
        const dataTemplate = createDataTemplate(item)
        dataList.value.push(dataTemplate)
      }
    }
  }
}
// ----------------------------------------------------------------

// 上传
const uploadSuccess = (res) => {
  console.log(res)
}
const dialogImageUrl = ref('')
const dialogVisible = ref(false)
const lookImg = (file) => {
  dialogImageUrl.value = file.url!
  dialogVisible.value = true
}
// ----------------------------------------------------------------

//时间选择器
const disabledDate = (datetime) => {
  const date = +new Date(datetime)
  const newDate = +new Date()
  if (date < newDate) {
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

.data-wrap {
  height: 80vh;
  overflow-y: auto;
  scrollbar-width: none;

  /* 隐藏滚动条（适用于Firefox） */

  &::-webkit-scrollbar {
    display: none;

    /* 隐藏滚动条（适用于Chrome和Safari） */
  }
}

.bg-box-c {
  padding: 20px 10px;
  background-color: #f5f5f5;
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
