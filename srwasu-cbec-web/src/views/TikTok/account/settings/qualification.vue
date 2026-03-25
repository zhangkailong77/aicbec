<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-17 16:48:27
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-26 09:30:14
 * @FilePath: qualification.vue
 * @Descripttion: 
-->

<template>
  <div class="view-wrap">
    <div class="flex-box hover-pointer" @click="goPage('/account/settings')">
      <el-icon color="#0000008c">
        <ArrowLeft />
      </el-icon>
      <span class="color-c">Account Settings</span>
    </div>
    <div class="color-b font-b m-b-20" style="font-size: 28px">Qualification Center</div>

    <el-tabs v-model="activeTab" @tab-change="tabChange">
      <el-tab-pane label="Seller Qualification" name="Seller">
        <el-card shadow="never">
          <div class="flex-box flex-jc-sb m-b-20">
            <div class="font-20 color-b font-b">Company information</div>
            <el-button color="#009995" @click="goPage('/account/settings/qualification/edit')">{{ companyInfo.id ?
              'Edit' : 'Add' }}</el-button>
          </div>

          <div class="color-c font-b m-b-10">Company registration documents</div>
          <div class="flex-box m-b-30">
            <div class="pdf-file m-r-20" v-for="(item, index) in imglist" :key="index">
              <img :src="item" style="width: 100%;height: 100%" />
              <div class="flex-box pdf-icon" v-if="companyInfo.id">
                <el-icon color="#fff" class="hover-pointer" @click="lookImg(item)">
                  <View />
                </el-icon>
              </div>
              <el-dialog v-model="dialogVisible">
                <img w-full :src="dialogImageUrl" alt="Preview Image" style="width: 100%;height: auto" />
              </el-dialog>
            </div>
          </div>

          <div class="flex-box">
            <div class="" style="width: 50%;">
              <div class="color-c font-b m-b-5">Company name</div>
              <div class="color-b font-b-500 m-b-20">{{ companyInfo.companyName || '--' }}</div>

              <div class="color-c font-b m-b-5">Expiration date</div>
              <div class="color-b font-b-500 m-b-20">{{ companyInfo.endTime || '--' }}</div>
            </div>

            <div class="" style="width: 50%;">
              <div class="color-c font-b m-b-5">Company registration number</div>
              <div class="color-b font-b-500 m-b-20">{{ companyInfo.number || '--' }}</div>

              <div class="color-c font-b m-b-5">Business type</div>
              <div class="color-b font-b-500 m-b-20">{{ companyInfo.type || '--' }}</div>
            </div>

          </div>
        </el-card>
      </el-tab-pane>

      <el-tab-pane label="Brand Qualification" name="Brand">
        <el-card shadow="never">
          <div class="flex-box flex-jc-sb m-b-20">
            <div class="font-20 color-b font-b">Brand</div>
            <el-button color="#009995" @click="showBrandDialog = true">Add Brand Authorization</el-button>
          </div>
          <div class="flex-box m-b-10">
            <el-input v-model="paramsBrand.brandName" style="width: 25%" placeholder="Search brand name" suffix-icon="Search" @keydown.enter="getBrand" />
            <el-select placeholder="Search brand status" style="width: 25%;margin-left: 10px">
              <el-option label="Pending" value="Pending" />
              <el-option label="Approved" value="Approved" />
              <el-option label="Not approved" value="NotApproved" />
              <el-option label="Expired" value="Expired" />
              <el-option label="Returacted" value="Returacted" />
            </el-select>
          </div>

          <div class="table-wrap">
            <el-table :data="brandList" :header-cell-style="{ background: '#f5f5f5' }" max-height="50vh">
              <el-table-column prop="brandName" label="Brand Name" show-overflow-tooltip>
                <template #default="scope">
                  <div class="font-b color-g hover-pointer">{{ scope.row.brandName }}</div>
                </template>
              </el-table-column>
              <el-table-column prop="Relationship" label="Relationship" show-overflow-tooltip>
                <template #default>
                  <div>Trademark owner</div>
                </template>
              </el-table-column>
              <el-table-column prop="category" label="Main Category" width="300">
                <template #default="scope">
                  <el-tooltip placement="left">
                    <template #content>
                      <div style="width: 350px">
                        <div v-for="(item, index) in scope.row.category.split('-')" :key="index">
                          <div class="m-b-5">{{ item}}</div>
                        </div>
                      </div>
                    </template>
                    <div  style="white-space: nowrap" class="m-b-5" v-for="(item, index) in scope.row.category.split('-')" :key="index">
                      {{ item }}
                    </div>
                  </el-tooltip>
                </template>
              </el-table-column>
              <el-table-column prop="trademarkEndTime" label="Expiry Date" show-overflow-tooltip>
                <template #default="scope">
                  <div>{{ scope.row.trademarkEndTime.split(' ')[0] }}</div>
                </template>
              </el-table-column>
              <el-table-column prop="Status" label="Status" show-overflow-tooltip>
                <template #default>
                  <el-tag type="success">Approved</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="Actions" show-overflow-tooltip>
                <template #default>
                  <div class="font-b color-g">--</div>
                  <!-- <div class="font-b color-c" @click="deleteBrands(scope.row.id)">test DEL</div> -->
                </template>
              </el-table-column>
            </el-table>
          </div>

          <el-pagination
class="flex-jc-e" small :total="total" :page-sizes="[10, 20, 50]"
            layout="prev, pager, next, sizes" />

        </el-card>
      </el-tab-pane>

      <el-tab-pane label="Category Qualification" name="Category">
        <el-card shadow="never">
          <div class="flex-box flex-jc-sb m-b-20">
            <div class="font-20 color-b font-b">Category qualification</div>
            <el-button color="#009995" @click="goPage('/account/settings/qualification/addCategory')">Add Category
              Authorization</el-button>
          </div>
          <div class="flex-box m-b-10">
            <el-select placeholder="Search brand status" style="width: 25%;margin-left: 10px">
              <el-option label="Pending" value="Pending" />
              <el-option label="Approved" value="Approved" />
              <el-option label="Expired" value="Expired" />
              <el-option label="Returacted" value="Returacted" />
            </el-select>
          </div>

          <div class="table-wrap">
            <el-table :data="categoryList" :header-cell-style="{ background: '#f5f5f5' }" max-height="50vh">
              <el-table-column prop="categoryName" label="Categories" width="350px">
                <template #default="scope">
                  <el-tooltip placement="top">
                    <template #content>
                      <div v-for="(text, j) in scope.row.categoryApplicationDetailDOList" :key="j">
                        <template v-for="(tex, t) in text.categoryName.split(',')" :key="t">
                          <div class="m-b-5"> {{ tex }}</div>
                        </template>
                      </div>
                    </template>
                    <div style="word-break: break-all;">
                      <template v-for="(item, index) in scope.row.categoryApplicationDetailDOList" :key="index">
                        <template v-for="(itemtext, ii) in item.categoryName.split(',')" :key="ii">
                          <div class="font-b color-g hover-pointer copy-text m-b-5"> {{ itemtext }}</div>
                        </template>
                      </template>
                    </div>
                  </el-tooltip>
                </template>
              </el-table-column>
              <el-table-column prop="QualificationName" label="Qualification Name" width="320px">
                <template #default>
                  <div class="m-b-5">Business Registration Certificate (SSM)</div>
                  <div class="m-b-5">Letter of Authorization</div>
                  <div class="m-b-5">Proof of purchases (Invoices)</div>
                  <div class="m-b-5">Product registration number or certification</div>
                </template>
              </el-table-column>
              <el-table-column prop="ssmEndTime" label="Expiry Date" show-overflow-tooltip>
                <template #default="scope">
                  <div class="m-b-5" v-for="(item, index) in scope.row.categoryApplicationDetailDOList" :key="index">
                    {{ item.ssmEndTime.split(' ')[0] }}
                  </div>
                </template>
              </el-table-column>
              <el-table-column prop="Status" label="Status" show-overflow-tooltip>
                <template #default>
                  <el-tag type="success">Approved</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="Actions" show-overflow-tooltip>
                <template #default>
                  <div class="font-b color-g">--</div>
                </template>
              </el-table-column>
            </el-table>
          </div>

          <el-pagination
class="flex-jc-e" small :total="total" :page-sizes="[10, 20, 50]"
            layout="prev, pager, next, sizes" />

        </el-card>
      </el-tab-pane>
    </el-tabs>

  </div>

  <!-- 选择授权类型弹窗 -->
  <authorizationDialog v-model="showBrandDialog" />

</template>

<script lang="ts" setup>
import authorizationDialog from './components/Authorization.vue'
import { reqSellerPage, reqBrandPage, deleteBrand, reqCategoryPage, deleteCategory } from '@/api/tiktok/account'
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()
const authorizationType = $route.query.type

let activeTab = ref(authorizationType)

onMounted(() => {
  tabChange(activeTab.value)
})

const tabChange = (tabName) => {
  if (tabName === 'Seller') {
    getSeller()
  } else if (tabName === 'Brand') {
    getBrand()
  } else if (tabName === 'Category') {
    getCategory()
  }
}

let total = ref(0)

// 卖方资格 公司信息----------------
let companyInfo = ref<any>({})
let imglist = ref([])
const getSeller = async () => {
  const data = {
    pageNo: 1,
    pageSize: 10,
  }
  const res = await reqSellerPage(data)
  total.value = res.total || 0
  companyInfo.value = res.list && res.list.length ? res.list[0] : []
  imglist.value = res.list && res.list.length ? res.list[0].imgs.split(',') : []
}

let showBrandDialog = ref(false)
const dialogImageUrl = ref('')
const dialogVisible = ref(false)
const lookImg = (img) => {
  dialogImageUrl.value = img
  dialogVisible.value = true
}
//---------------------------------

// 品牌资格 -----------------------
let brandList = ref([])
const paramsBrand = reactive({
  pageNo: 1,
  pageSize: 10,
  brandName: ''
})
const getBrand = async () => {
  const res = await reqBrandPage(paramsBrand)
  brandList.value = res.list && res.list.length ? res.list : []
  total.value = res.total || 0
}
const deleteBrands = async (id) => {
  await deleteBrand(id)
  getBrand()
}
//--------------------------------

// 类别资格 ----------------------
let categoryList = ref([])
const getCategory = async () => {
  const data = {
    pageNo: 1,
    pageSize: 10,
  }
  const res = await reqCategoryPage(data)
  categoryList.value = res.list && res.list.length ? res.list : []
  total.value = res.total || 0
}
const deletesCategory = async (id) => {
  await deleteCategory(id)
  getBrand()
}
//--------------------------------

const goPage = (path) => {
  $router.push(path)
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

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

    .pdf-icon {
      z-index: 2;
    }
  }

  .pdf-icon {
    position: absolute;
    top: 50%;
    left: 50%;
    z-index: -1;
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
