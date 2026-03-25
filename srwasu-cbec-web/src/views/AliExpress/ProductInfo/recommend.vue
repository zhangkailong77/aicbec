<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-03 13:05:40
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <div class="product-title">
      <span>橱窗推荐商品</span>
    </div>
    <section class="product-tab">
      <ul class="option">
        <li :class="[{ isActiveMenu: activeMenu == 1 }]"> 橱窗推荐 </li>
        <li>
          正在使用橱窗: <span class="star-cls">{{ total }}</span></li
        >
        <li>
          还剩可用橱窗: <span class="star-cls">{{ 100 - total }}</span></li
        >
      </ul>
    </section>

    <div class="box-card table-cls" style="min-height: 300px">
      <div class="searchBox">
        <el-select
          v-model="queryParams.inventory"
          class="m-2"
          placeholder="库存"
          style="width: 160px"
        >
          <el-option
            v-for="item in options1"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
        <el-select
          v-model="queryParams.freightTemplateId"
          class="m-2"
          placeholder="运费模板"
          style="width: 160px"
        >
          <el-option
            v-for="item in templateList"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
        <el-input
          v-model="queryParams.title"
          placeholder="请输入商品标题"
          class="input-with-select"
          style="width: 240px"
        >
          <template #append>
            <el-button :icon="Search" @click="getList" />
          </template>
        </el-input>
        <span @click="resetSearch" class="reset-cls">清空筛选条件</span>
      </div>
      <!-- 列表 -->
      <ContentWrap>
        <el-table v-loading="loading" :data="list">
          <el-table-column label="产品信息" align="left" prop="packageId" width="400px">
            <template #default="scope">
              <div class="head_cp">
                <div>
                  <img :src="scope.row.firstImg" />
                </div>
                <div class="cp_describe"
                  ><span>商品名称：{{ scope.row.title }}</span>
                  <span>销售方式：按件出售{{ scope.row.saleType }}</span>
                  <span>库存扣减：{{ scope.row.inventoryReduceType }}</span></div
                >
              </div>
            </template>
          </el-table-column>
          <!-- <el-table-column label="产品信息" align="center" prop="name" /> -->
          <el-table-column label="售价(USD)" align="center" prop="retailPrice" />
          <el-table-column label="库存" align="center" prop="inventory" />
          <el-table-column label="运营模版" align="center" prop="freightTemplateId">
            <template #default="scope">
              {{ freightTemplateFormat(scope.row.freightTemplateId) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" min-width="70" fixed="right">
            <template #default="scope">
              <div class="ope-cls">
                <div>
                  <el-button link type="primary" @click="productWindowRecommend(scope.row.id, 0)">
                    取消推荐
                  </el-button>
                </div>
              </div>
            </template>
          </el-table-column>
        </el-table>
        <!-- 分页 -->
        <div class="f-cls">
          <Pagination
            :total="total"
            v-model:page="queryParams.pageNo"
            v-model:limit="queryParams.pageSize"
            layout="prev, pager, next, jumper, ->, total"
            @pagination="getList"
          />
        </div>
      </ContentWrap>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/product'
import { Search } from '@element-plus/icons-vue'

const activeMenu = ref(1)

const options1 = ref([
  {
    value: '1',
    label: '小于100'
  },
  {
    value: '2',
    label: '100-1000'
  },
  {
    value: '3',
    label: '大于1000'
  }
])

const resetSearch = () => {
  queryParams.title = ''
  queryParams.inventory = ''
  queryParams.freightTemplateId = ''
}

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref([]) // 列表的数据
let templateList: any = ref([])
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: null,
  freightTemplateId: '',
  inventory: '',
  title: '',
  putAway: 0,
  recommend: '1'
})

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    templateList.value = await AliExpressApi.getTemplateQueryFreightTemplates()
    // console.log(templateList.value)
    const data = await AliExpressApi.getGoodsPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

const freightTemplateFormat = (val) => {
  for (var i = 0; i < templateList.value.length; i++) {
    if (val == templateList.value[i].id) {
      return templateList.value[i].name
    }
  }
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})

const productWindowRecommend = async (id, state) => {
  await AliExpressApi.productWindowRecommend(id, state)
  ElNotification({
    title: '成功',
    message: '执行成功',
    type: 'success'
  })
  await getList()
}
</script>

<style scoped lang="less">
.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.product-title {
  display: flex;
  align-items: center;
  > span {
    font-weight: bold;
    font-size: 22px;
  }
}

.box-card {
  background: #fff;
}
.isActiveMenu {
  background-color: #fff !important;
}

.pro-title {
  font-size: 18px;
  font-weight: 600;
  padding: 14px 20px;
  border-bottom: 1px solid #e6e6e6;
  > span {
    font-size: 14px;
    font-weight: 400;
    margin-left: 12px;
    > span {
      color: red;
    }
  }
}

.product-tab {
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
  ul {
    list-style: none;
    margin: 0;
    padding: 0;
    > li:first-child {
      margin-left: 0;
    }
    > li {
      font-size: 14px;
      list-style: none;
      float: left;
      padding: 14px 20px;
      // background: #ececed;
      margin-left: 10px;
      border-top-left-radius: 5px;
      border-top-right-radius: 5px;
      cursor: pointer;
    }
  }
  .proBtn {
    > li {
      font-size: 14px;
      list-style: none;
      float: left;
      padding: 7px 16px;
      background-color: #ff5a59;
      border-radius: 5px;
      color: #fff;
      margin-left: 10px;
      cursor: pointer;
    }
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.head_cp {
  width: 400px;
  margin-left: 10px;
  display: flex;
  img {
    width: 100px;
  }
  .cp_describe {
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;
    > span:first-child {
      color: #000;
      font-weight: 500;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      word-wrap: break-word;
    }
  }
}

.reset-cls {
  color: rgb(64, 158, 255);
  font-size: 14px;
  cursor: pointer;
  line-height: 32px;
  margin-left: 12px;
}

:deep(.el-card__body) {
  padding: 0;
}
:deep(.el-table__header) {
  background: #f6f8fa;
}
:deep(.el-table th.el-table__cell) {
  background-color: #f6f8fa;
  color: #000;
}
:deep(.el-table tr) {
  color: #000;
}
:deep(.el-card) {
  border: none;
}
.star-cls {
  color: red;
  display: inline-block;
  margin: 0 4px;
}
.f-cls {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
