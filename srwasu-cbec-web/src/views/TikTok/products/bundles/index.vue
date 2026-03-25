<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-10 11:07:09
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-29 11:23:49
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="title-wrap">
    <div class="title-text">Product Bundles</div>
    <el-button color="#198884" @click="createBundle">Create Bundles</el-button>
  </div>
  <div class="banner-wrap">
    <img src="@/assets/imgs/tiktok/34335842.png" style="width: 100%;height: 100%;" />
    <div class="banner-info">
      <div class="info-title">
        Boost your revenue with product bundling
      </div>
      <div class="info-tips">
        Group products together so customers can buy them with one click
      </div>
    </div>
  </div>
  <el-card shadow="never">
    <div class="flex-box flex-jc-sb m-b-20">
      <el-input
v-model="params.title" style="width: 44%" placeholder="Please Input" suffix-icon="Search"
        @keydown.enter="getBundles" />
      <el-select placeholder="Bundle status" style="width: 48%">
        <el-option label="Active" value="Active" />
        <el-option label="Inactive" value="Inactive" />
      </el-select>
      <el-button color="#f2f2f2" @click="reset">Reset</el-button>
    </div>
    <div class="table-wrap">
      <el-table :data="bundleList" :header-cell-style="{ background: '#f5f5f5' }">
        <el-table-column prop="title" label="Bundle name">
          <template #default="scope">
            <div class="font-14 font-b">{{ scope.row.title }}</div>
            <div class="font-12">ID: {{ scope.row.id }}
              <span class="hover-pointer">
                <el-icon color="#009995">
                  <CopyDocument />
                </el-icon>
              </span>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="tikTokProductDOList" label="Products">
          <template #default="scope">
            <div class="flex-box">
              <template v-for="img in scope.row.tikTokProductDOList" :key="img">
                <el-tooltip effect="dark" placement="top">
                  <template #content>
                    <div style="width: 300px">
                      <div class="">{{ img.productName }}</div>
                      <div class="">{{ img.productCategory }}</div>
                      <div class="font-14">ID: {{ img.id }}</div>
                    </div>
                  </template>
                  <img
:src="img.productImages.split(',')[0] || ''"
                    style="width: 42px;height: 42px;margin-right: 10px" />
                </el-tooltip>
              </template>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="promotion" label="promotion">
          <template #default="scope">
            <div
class="font-b hover-pointer color-g"
              v-if="scope.row.tikTokProductDOList.length > 1 && scope.row.status == 1" @click="setPromotion(scope.row)">Set
              promotion
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="Bundle status">
          <template #default="scope">
            <el-tag
v-if="scope.row.tikTokProductDOList.length > 1 && scope.row.status == 1"
              type="success">Live</el-tag>
            <template v-else-if="scope.row.tikTokProductDOList.length > 1 && scope.row.status == 0">
              <el-tag type="danger">Deactivated</el-tag>
              <el-tooltip effect="dark" placement="top">
                <el-icon size="16px" color="#999" style="margin-left: 10px;">
                  <QuestionFilled />
                </el-icon>
                <template #content>
                  <div style="width: 200px">
                    Bundle deactivated as less than 2 products are available.
                  </div>
                </template>
              </el-tooltip>
            </template>
            <template v-else-if="scope.row.tikTokProductDOList.length < 2">
              <el-tag type="danger">Inactive</el-tag>
              <el-tooltip effect="dark" placement="top">
                <el-icon size="16px" color="#999" style="margin-left: 10px;">
                  <QuestionFilled />
                </el-icon>
                <template #content>
                  <div style="width: 200px">
                    The bundle cannot be activated when less than 2 products are available. Edit the bundle first.
                  </div>
                </template>
              </el-tooltip>
            </template>
          </template>
        </el-table-column>
        <el-table-column label="Action">
          <template #default="scope">
            <div class="font-b hover-pointer color-g">
              <div @click="editBundle(scope.row)">Edit</div>
              <template v-if="scope.row.tikTokProductDOList.length > 1 && scope.row.status == 1">
                <div @click="deactivateHandler(scope.row)">Deactivate</div>
              </template>
              <template v-if="scope.row.tikTokProductDOList.length > 1 && scope.row.status == 0">
                <div @click="activateBundle(scope.row)">Activate</div>
              </template>
              <template v-else-if="scope.row.tikTokProductDOList.length < 2">
                <el-tooltip effect="dark" placement="top">
                  <div style="width: max-content" class="color-g-dis">Activate</div>
                  <template #content>
                    <div style="width: 200px">
                      The bundle cannot be activated whenless than 2 products are available.Edit the bundle first.
                    </div>
                  </template>
                </el-tooltip>
              </template>

              <el-tooltip effect="light" placement="bottom">
                <div style="width: max-content">...</div>
                <template #content>
                  <div style="min-width: 100px">
                    <div
v-if="scope.row.tikTokProductDOList.length > 1 && scope.row.status == 1"
                      class="font-b font-14 hover-pointer color-g m-b-10" @click="setPromotion(scope.row)">
                      Set promotion
                    </div>
                    <div class="font-b font-14 hover-pointer color-g" @click="delBundles(scope.row)">Delete</div>
                  </div>
                </template>
              </el-tooltip>

            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-pagination
style="justify-content: flex-end" small v-model:current-page="params.pageNo"
      v-model:page-size="params.pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="prev, pager, next, sizes" />

  </el-card>

  <el-dialog v-model="isDialogShow" width="500" align-center :show-close="false">
    <div style="color: #999">
      {{ isDialogType === 'delete' ? 'Delete this bundle?' : 'Deactivate this bundle?' }}
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="isDialogShow = false">Cancel</el-button>
        <el-button color="#009995" @click="dialogEnter"> OK </el-button>
      </div>
    </template>
  </el-dialog>

</template>

<script lang="ts" setup>
import { reqBundlePage, updateBundles, deleteBundles } from '@/api/tiktok/bundles'
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()

onMounted(() => {
  getBundles()
})

const params = reactive({
  pageNo: 1,
  pageSize: 10,
  title: ''
})
let total = ref(0)
let bundleList = ref([])
const getBundles = async () => {
  const res = await reqBundlePage(params)
  bundleList.value = res.list || []
  total.value = res.total || 0
}

const reset = () => {
  params.pageNo = 1
  params.title = ''
  getBundles()
}

const activateBundle = async (row) => {
  row.status = 1
  await updateBundles(row)
  ElMessage.success('Activate Success')
  getBundles()
}

let currentBundle = ref<any>({})

const deactivateHandler = (row) => {
  currentBundle.value = row
  isDialogType.value = 'deactivate'
  isDialogShow.value = true
}

const delBundles = async (row) => {
  currentBundle.value = row
  isDialogType.value = 'delete'
  isDialogShow.value = true
}

let isDialogShow = ref(false)
let isDialogType = ref('')
const dialogEnter = async () => {
  if (isDialogType.value === 'delete') {
    await deleteBundles(currentBundle.value.id)
  } else {
    currentBundle.value.status = 0
    await updateBundles(currentBundle.value)
  }
  isDialogShow.value = false
  ElMessage.success('Success')
  getBundles()
}

const createBundle = () => {
  const url = $router.resolve({
    name: 'bundlesCreate',
    query: {
      from: 'create'
    }
  })
  window.open(url.href, '_blank')
}

const setPromotion = (row) => {
  const url = $router.resolve({
    name: 'bundlesSetPromotion',
    query: {
      from: 'bundle',
      id: row.id,
    }
  })
  window.open(url.href, '_blank')
}

const editBundle = (row) => {
  const url = $router.resolve({
    name: 'bundlesCreate',
    query: {
      from: 'edit',
      id: row.id
    }
  })
  window.open(url.href, '_blank')
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.title-wrap {
  display: flex;
  align-items: center;
  justify-content: space-between;

  .title-text {
    font-size: 22px;
    font-weight: bold;
  }
}

.banner-wrap {
  position: relative;
  height: 84px;
  margin-top: 32px;
  margin-bottom: 16px;
  cursor: pointer;
  border-radius: 4px;

  .banner-info {
    position: absolute;
    top: 18px;
    left: 24px;

    .info-title {
      font-weight: 500;
      color: black;
    }

    .info-tips {
      margin-top: 10px;
      font-size: 14px;
      color: #686868;
    }
  }
}
</style>
