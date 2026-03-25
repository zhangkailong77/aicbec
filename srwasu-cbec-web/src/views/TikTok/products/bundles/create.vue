<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-11 14:13:08
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-25 12:13:30
 * @FilePath: OzonStepWizard.vue
 * @Descripttion: 
-->

<template>
  <div class="view-wrap">
    <div class="wrap-head">
      <div class="head-left">
        <div class="flex-box hover-pointer" @click="goBack">
          <el-icon color="#0000008c">
            <ArrowLeft />
          </el-icon>
          <span class="color-c">Product Bundles</span>
        </div>
        <div class="head-title color-b">Create product bundle</div>
        <div class="head-tips font-12">
          <span class="color-c" style="font-weight: 600">How does product bundling work?</span>
          <span class="font-b hover-pointer" style="color: #009995;"> Product bundle example </span>
        </div>
      </div>
      <!-- <div class="head-right">
        <el-button type="info" :icon="QuestionFilled" />
        <el-button type="info">Save a draft
          <el-icon class="m-l-10" color="#fff">  <DocumentAdd /> </el-icon>
        </el-button>
        <el-button color="#009995">Submit for review
          <el-icon class="m-l-10" color="#fff">  <Promotion /> </el-icon>
        </el-button> 
      </div> -->
    </div>
    <div class="wrap-main">
      <div class="color-b font-18" style="font-weight: 500">Basic information</div>
      <div class="flex-box font-b color-c font-14" style="margin: 30px 0 15px;">
        Bundle name

        <el-tooltip placement="top">
          <div style="width: max-content">
            <el-icon class="m-l-10" color="#0000008c">
              <QuestionFilled />
            </el-icon>
          </div>
          <template #content>
            <div style="width: 300px">
              This will only be used in Seller Centrefor search and management purposesand will not be displayed
              tocustomers.
            </div>
          </template>
        </el-tooltip>

      </div>

      <el-input v-model="bundleName" maxlength="50" show-word-limit />

      <div class="font-b color-c font-14" style="margin: 30px 0 15px;">Products</div>
      <el-button color="#f2f2f2" @click="openDialog">Add products</el-button>

      <template v-if="productsList.length">

        <div class="flex-box flex-jc-sb" style="margin: 40px 0 20px;">
          <div class="color-b font-b-500">
            <span class="color-g">{{ productsList.length }}</span>
            <span> / 3 Products</span>
            <span> | </span>
            <span class="color-g"> {{ selectedProducts.length }} </span>
            <span> selected</span>
          </div>
          <el-button :disabled="!selectedProducts.length" type="info" @click="batchDelete">Batch delete</el-button>
        </div>

        <div class="table-wrap">
          <el-table
:data="productsList" :header-cell-style="{ background: '#f5f5f5' }" max-height="40vh"
            @selection-change="productsChange">
            <el-table-column type="selection" width="30" />
            <el-table-column prop="product" label="Product" show-overflow-tooltip min-width="200px">
              <template #default="scope">
                <div class="flex-box">
                  <img :src="scope.row.productImages.split(',')[0] || ''" style="width: 40px;height: 40px;margin-right: 10px" />
                  <div style="flex: 1">
                    <div class="font-14 font-b color-b two-lines" style="width: 100%;">
                      {{ scope.row.productName }}
                    </div>
                    <div class="font-12 color-c ">ID: {{ scope.row.id }}</div>
                  </div>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="price" label="Price" show-overflow-tooltip>
              <template #default>
                <div>--</div>
              </template>
            </el-table-column>
            <el-table-column prop="stock" label="Stock" show-overflow-tooltip>
              <template #default>
                <div>--</div>
              </template>
            </el-table-column>
            <el-table-column label="Action" show-overflow-tooltip>
              <template #default="{ row, $index }">
                <span class="font-14 font-b color-g hover-pointer" @click="removeProduct(row, $index)">Remove</span>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </template>

      <div class="flex-box flex-jc-e" style="margin-top: 20px;">
        <el-button color="#f2f2f2" @click="goBack">Cancel</el-button>
        <el-button color="#009995" :disabled="!(bundleName && productsList.length)" @click="addProducts">{{ routeQuery
          ===
          'create' ? 'Create bundle' : 'Submit' }} </el-button>
      </div>
    </div>
  </div>


  <el-dialog v-model="dialogVisible" title="Add products">
    <div class="dialog-wrap">
      <div class="dialog-tips color-b">
        · Fixed bundles: add 2 - 3 products.
        <span class="font-b hover-pointer" style="color: #009995" @click="goWebLink">Learn More</span>
      </div>
      <div class="dialog-search">
        <el-select placeholder="All Categories" style="width: 200px;margin-right: 10px">
          <el-option label=" " value=" " />
        </el-select>
        <el-input v-model="params.productName" :suffix-icon="Search" placeholder="Search product name/ID" @keydown.enter="getProducts" />
      </div>
      <div class="table-wrap">
        <el-table
:data="productTable" :header-cell-style="{ background: '#f5f5f5' }" max-height="40vh"
          @selection-change="selectionChange">
          <el-table-column type="selection" width="30" />
          <el-table-column prop="productName" label="Product" show-overflow-tooltip min-width="200px">
            <template #default="scope">
              <div class="flex-box">
                <img
:src="scope.row.productImages.split(',')[0] || ''"
                  style="width: 40px;height: 40px;margin-right: 10px" />
                <div style="flex: 1">
                  <el-tooltip effect="dark" :content="scope.row.productName" placement="top">
                    <div class="font-14 font-b color-b two-lines" style="width: 100%;">
                      {{ scope.row.productName }}
                    </div>
                  </el-tooltip>
                  <div class="font-12 color-c ">ID: {{ scope.row.id }}</div>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="price" label="Price" show-overflow-tooltip>
            <template #default>
              <div>RM--</div>
            </template>
          </el-table-column>
          <el-table-column prop="stock" label="Stock" show-overflow-tooltip>
            <template #default>
              <div>--</div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <el-pagination
style="justify-content: flex-end" small v-model:current-page="params.pageNo"
        v-model:page-size="params.pageSize" :total="total" :page-sizes="[10, 20, 50]"
        layout="prev, pager, next, sizes" />

    </div>
    <template #footer>
      <div class="dialog-footer">
        <div class="btn-left color-c font-14 font-b">
          <span :style="{ color: selectList.length > 3 ? 'red' : '' }">{{ selectList.length }}</span> / 3 products
          selected
        </div>
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button color="#009995" :disabled="!(selectList.length > 1 && selectList.length < 4)" @click="submitDialog">
          Submit
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { Search } from '@element-plus/icons-vue'
import { ref, reactive, onMounted } from 'vue'
import { reqBundle, addBundles, updateBundles } from '@/api/tiktok/bundles'
import { queryProdectPage } from '@/api/tiktok/product'
import { useRouter, useRoute } from 'vue-router';
const router = useRouter()
const route = useRoute()
const routeQuery = route.query.from || ''
const bundleId = route.query.id || ''

onMounted(()=> {
  if (bundleId) getBundle(bundleId)
})

const getBundle = async (bundleId) => {
  const res = await reqBundle(bundleId)
  bundleName.value = res.title
  productsList.value = res.tikTokProductDOList || []
}

let bundleName = ref('')
let productsList = ref([])
let dialogVisible = ref(false)
const openDialog = () => {
  productsList.value = []
  selectList.value = []
  Object.assign(params, {
    pageNo: 1,
    pageSize: 10,
    productName: ''
  })
  getProducts()
  dialogVisible.value = true
}

const params = reactive({
  pageNo: 1,
  pageSize: 10,
  productName: ''
})
let total = ref(0)
const productTable = ref([])
const getProducts = async () => {
  const res = await queryProdectPage(params)
  productTable.value = res.list || []
  total.value = res.total || 0
}

let selectList = ref([])
const selectionChange = (val) => {
  selectList.value = val
}

const submitDialog = () => {
  dialogVisible.value = false
  productsList.value = selectList.value
}

let selectedProducts = ref<any>([])
const productsChange = (val) => {
  selectedProducts.value = val.map(item => { return item.id })
}

const removeProduct = (row, index) => {
  productsList.value.splice(index, 1)
}

const batchDelete = () => {
  productsList.value = productsList.value.filter((item: any) => !selectedProducts.value.includes(item.id))
}

const addProducts = async () => {
  const ids = productsList.value.map((item: any) => { return item.id })
  const data: any = {
    title: bundleName.value,
    productIds: ids.join(','),
    status: 1
  }
  if (routeQuery === 'create') {
    await addBundles(data)
  } else {
    data.id = bundleId
    await updateBundles(data)
  }
  ElMessage.success('Success')
  goBack()
}

const goWebLink = () => {
  // tiktok 官方说明
  window.open('https://seller-my.tiktok.com/university/essay?knowledge_id=1719032131225346&role=1&course_type=1&identity=1', '_blank')
}

const goBack = () => {
  router.push('/products/bundles')
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.wrap-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  margin-bottom: 20px;
  background-color: #f5f7f9;

  .head-left {
    width: max-content;

    .head-title {
      font-size: 28px;
      font-weight: 500;
    }
  }

  .head-right {
    display: flex;
    align-items: center
  }
}

.wrap-main {
  padding: 20px;
  background-color: #fff;
  border-radius: 10px;
}

.dialog-footer {
  position: relative;

  .btn-left {
    position: absolute;
    bottom: 0;
    left: 0;
  }

}

.dialog-wrap {
  position: relative;

  .dialog-tips {
    padding: 10px 15px;
    background-color: #e1ecfe;
    border-radius: 8px;
  }

  .dialog-search {
    display: flex;
    margin: 20px 0;
  }

  .table-wrap {
    margin: 20px 0;
    border: 1px solid #f5f5f5;
  }

}
</style>
