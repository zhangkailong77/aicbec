<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-17 16:48:27
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-23 14:46:39
 * @FilePath: index.vue
 * @Descripttion: 
-->

<template>
  <div class="view-wrap">
    <div class="color-b font-b" style="font-size: 28px">Seller Profile</div>

    <div class="" style="margin-top: 20px">
      <el-tabs v-model="activeTab">
        <el-tab-pane label="Seller information" name="Seller">
          <el-card shadow="never">
            <div class="m-b-20 font-20 color-b font-b">Seller information</div>
            <div class="flex-box">
              <div class="" style="width: 200px">
                <div class="font-12 color-c font-b">Shop Logo</div>
                <div class="m-l-20">
                  <img
                    src="https://n.sinaimg.cn/sinacn20115/328/w564h564/20190130/ab12-hshmsti3198708.jpg"
                    style="width: 60px; height: 60px; margin: 20px 0"
                  />
                </div>
                <el-upload
                  v-model:file-list="fileList"
                  class="upload-demo"
                  method="POST"
                  :limit="1"
                  :show-file-list="false"
                  accept=""
                  :on-change="uploadChange"
                >
                  <el-button class="m-l-10" color="#eee">Upload</el-button>
                </el-upload>
              </div>

              <div class="" style="width: 50%">
                <div class="font-12 color-c font-b m-b-5">Shop Code</div>
                <div class="font-14 color-b font-b-500 m-b-20">{{ userInfo.code || '--' }}</div>

                <div class="font-12 color-c font-b m-b-5">Shop Name</div>
                <div class="font-14 color-b font-b-500 m-b-20">
                  {{ userInfo.shopName || '--' }}
                  <span class="m-l-5 font-b-500 color-g hover-pointer" @click="openShopNameDialog"
                    >Change</span
                  >
                </div>

                <div class="flex-box m-b-5">
                  <div class="font-12 color-c font-b">Emall</div>
                  <el-tooltip
                    placement="right"
                    content="TikTok will use this email address to send official communications."
                  >
                    <el-icon class="m-l-5">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
                <div class="font-14 color-b font-b-500">{{ userInfo.shopEmail || '--' }}</div>
              </div>

              <div class="" style="width: 50%">
                <div class="font-12 color-c font-b m-b-5">Business Type</div>
                <div class="font-14 color-b font-b-500 m-b-20">{{ userInfo.type || 'Corporation' }}</div>

                <div class="font-12 color-c font-b m-b-5">Seller Type</div>
                <div class="font-14 color-b font-b-500 m-b-20">{{ userInfo.sellerType == 1 ? 'Enterprise': 'Personal' }}</div>

                <div class="flex-box m-b-5">
                  <div class="font-12 color-c font-b">Phone number</div>
                  <el-tooltip
                    placement="right"
                    content="TikTok will use this phone number to send official communications."
                  >
                    <el-icon class="m-l-5">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
                <div class="font-14 color-b font-b-500">{{ userInfo.phone || '--' }}</div>
              </div>
            </div>
          </el-card>
        </el-tab-pane>
        <el-tab-pane label="Business information" name="Business">
          <el-card shadow="never">
            <div class="m-b-20 font-20 color-b font-b">Business information</div>
            <div class="flex-box flex-al-s">
              <div class="" style="width: 50%">
                <div class="font-12 color-c font-b m-b-5">Company Name</div>
                <div class="font-14 color-b font-b-500 m-b-20">{{ userInfo.companyName || '--' }}</div>

                <div class="font-12 color-c font-b m-b-5">Place of business</div>
                <div class="font-14 color-b font-b-500 m-b-20">{{ userInfo.address || '--' }}</div>
              </div>
              <div class="">
                <div class="font-12 color-c font-b m-b-5">Company Registration Number</div>
                <div class="font-14 color-b font-b-500">{{ userInfo.number || '--' }}</div>
              </div>
            </div>
          </el-card>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>

  <el-dialog v-model="shopNameDialog" align-center title="Shop Name">
    <div>
      <el-input v-model="shopName" style="margin-bottom: 20px" placeholder="Enter the shop name" />
      <div class="flex-box">
        <el-icon class="m-r-5" color="#e19f0b">
          <WarnTriangleFilled />
        </el-icon>
        <div class="font-12 color-c font-b-500"
          >Your shop name can be changed 1 time(s) in 1 month(s).</div
        >
      </div>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button color="#eee" @click="shopNameDialog = false">Cancel</el-button>
        <el-button color="#009995" @click="shopNameChange">Save</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { reqUserInfo, updateUserInfo } from '@/api/tiktok/account'

let activeTab = ref('Seller')

onMounted(()=> {
  getUserInfo()
})

let userInfo = ref<any>({})
const getUserInfo = async () => {
  const res = await reqUserInfo()
  userInfo.value = res
}

let shopName = ref('')
let shopNameDialog = ref(false)
const openShopNameDialog = () => {
  shopNameDialog.value = true
}

const shopNameChange = async () => {
  if (!shopName.value) {
    ElMessage.error('Please enter the shop name')
    return
  }
  shopNameDialog.value = false
  userInfo.value.shopName = shopName.value
  await updateUserInfo(userInfo.value)
  ElMessage.success('Success')
  getUserInfo()
}

const fileList = ref([])
const uploadChange = (event) => {
  console.log(event)
}
</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');
</style>
