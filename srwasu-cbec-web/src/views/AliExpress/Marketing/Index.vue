<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-19 14:15:11
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-01-26 15:37:42
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\Marketing\detail.vue
 * @Description: 营销活动
-->
<template>
  <div>
    <div class="box-card table-cls" style="min-height: 300px">
      <div class="ctl-btns">
        <span>{{ pageTitle }}</span>
      </div>
      <!-- 列表 -->
      <el-row>
        <div class="searchOption">
          <el-date-picker
            v-model="activeTime"
            type="datetimerange"
            start-placeholder="开始日期与时间"
            end-placeholder="结束日期与时间"
            format="YYYY-MM-DD HH:mm:ss"
            value-format="YYYY-MM-DD HH:mm:ss"
            size="large"
            style="margin-right: 10px; width: 300px"
          />
          <el-input
            v-model="queryParams.name"
            placeholder="请输入活动名称"
            size="large"
            style="margin-right: 150px; width: 300px"
          >
            <template #append>
              <el-button :icon="Search" @click="getList" />
            </template>
          </el-input>
          <el-button v-show="type <= 3" type="primary" size="large" @click="handleCreated"
            >创建活动</el-button
          >
          <el-button v-show="type > 3" type="primary" size="large" @click="handleCreated"
            >添加优惠券</el-button
          >
          <!-- <el-button
            v-show="type > 2"
            type="danger"
            size="large"
            @click="handleDelete(1)"
            >批量删除</el-button
          > -->
        </div>
      </el-row>
      <div class="custom-table">
        <div class="productHead">
<!--          <el-checkbox>&nbsp;</el-checkbox>-->
          <div></div>
          <div class="table-col-1">活动名称</div>
          <div class="table-col-2">活动开始时间</div>
          <div class="table-col-3">活动结束时间</div>
          <div class="table-col-4">当前状态</div>
          <div class="table-col-5">操作</div>
        </div>
        <el-empty description="暂无数据" v-if="list?.length == 0" />
        <div class="table-body-cls" v-else>
          <div v-for="(item, index) in list" :key="index" class="table-row-cls">
            <div class="tr-column">
              <div>&nbsp;&nbsp;&nbsp;</div>
              <div class="table-col-1">{{ item.name }}</div>
              <div class="table-col-2">{{ item.activeBeginTime }}</div>
              <div class="table-col-3">{{ item.activeEndTime }}</div>
              <div class="table-col-4 detail-cls" v-show="item.status == 0"> 未开始 </div>
              <div class="table-col-4 detail-cls" v-show="item.status == 1"> 进行中 </div>
              <div class="table-col-4 detail-cls" v-show="item.status == 2"> 已结束 </div>
              <div class="table-col-5"> 
               <el-button link type="primary" size="small" @click="handleDetail(item)">查看详情</el-button>
               <el-button link type="primary" size="small" @click="deleteByid(item.id)">删除</el-button>
              </div>
            </div>
          </div>
        </div>
      </div>
      <!-- 列表 -->
      <div class="f-cls">
        <Pagination
          :total="total"
          v-model:page="queryParams.pageNo"
          v-model:limit="queryParams.pageSize"
          layout="prev, pager, next, jumper, ->, total"
          @pagination="getList"
        />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/marketing'
import { Search } from '@element-plus/icons-vue'

const { push, currentRoute } = useRouter()
const pageStr = ref([
  '限时限量打折',
  '全店铺打折',
  '店铺满立减',
  '领取型优惠券活动',
  '定向发放型优惠券活动',
  '秒抢优惠券活动',
  '聚人气优惠券活动'
])

const pageTitle = ref<string>('')
pageTitle.value = currentRoute.value?.meta.title as string
const type = pageStr.value.indexOf(pageTitle.value) + 1
const message = useMessage()
const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list: any = ref([]) // 列表的数据
const activeTime = ref([]);
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  type: type,
  name: '',
  activeBeginTime: null,
  activeEndTime: null
})

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    let data: any = null
    queryParams.activeBeginTime = activeTime.value.length > 0 ? activeTime.value[0] : null
    queryParams.activeEndTime = activeTime.value.length > 0 ? activeTime.value[0] : null
    if (type < 4) {
      data = await AliExpressApi.activityPage(queryParams)
    } else {
      let queryParamsPlus = Object.assign({}, queryParams)
      queryParamsPlus.type = queryParamsPlus.type - 3
      data = await AliExpressApi.couponPage(queryParamsPlus)
    }
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 初始化 **/
onMounted(async () => {
  await getList()
})
const deleteByid = (record: any) => {
  console.log(pageTitle.value)
  if (pageTitle.value=="领取型优惠券活动" || pageTitle.value=="定向发放型优惠券活动" ||pageTitle.value=="秒抢优惠券活动" || pageTitle.value=="聚人气优惠券活动") {
    const res=AliExpressApi.couponDelete(record)
   console.log(res)
   
      ElMessage.success('操作成功')
      getList(); 
    
  }else if((pageTitle.value=="限时限量打折"||pageTitle.value=="全店铺打折"||pageTitle.value=="店铺满立减")){
    const res=AliExpressApi.activityDelete(record)
   console.log(res)
    if (res) {
      ElMessage.success('操作成功')
      window.location.reload();
    }
  }
  
}

const handleDetail = (record: any) => {
  // console.log(record)
  push({
    path: '/marketingDetail',
    query: { pageTitle: pageTitle.value, id: record.id }
  })
}

const handleCreated = () => {
  push({
    path: '/marketingCreated',
    query: { type: type, pageTitle: pageTitle.value }
  })
}

// const handleDelete = (type: any) => {
//   alert('删除成功')
// }
</script>

<style scoped lang="less">
.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.box-card {
  background: #fff;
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

.table-cls {
  padding: 10px 20px 20px;
}

.ctl-btns {
  display: flex;
  justify-content: space-between;
  padding: 14px 0;
  > span {
    color: #000;
    font-weight: bold;
  }
  > div {
    span {
      display: inline-block;
      font-size: 14px;
      text-align: center;
      margin-right: 18px;
      width: 88px;
      height: 32px;
      line-height: 32px;
      background: #ff5a59;
      border-radius: 5px;
      color: #fff;
      text-align: center;
      cursor: pointer;
    }
  }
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
}

.head_cp {
  width: 400px;
  margin-left: 10px;
  display: flex;
  img {
    width: 90px;
    margin-left: 20px;
  }
  .cp_describe {
    font-size: 12px;
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;
    > span {
      color: #666;
    }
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

// 自定义表格
.custom-table {
  .productHead {
    font-weight: bold;
    overflow: hidden;
    font-size: 14px;
    display: flex;
    padding: 12px;
    background: #f6f8fa;
    margin-top: 12px;
    justify-content: space-between;
    > div {
      flex-shrink: 0;
      display: flex;
      align-items: center;
    }
  }
  .table-body-cls {
    .table-row-cls {
      border-bottom: 1px solid #f2f2f2;
      padding: 10px 0 15px;
    }
    .tr-column {
      display: flex;
      justify-content: space-between;
      font-size: 14px;
      > div {
        flex-shrink: 0;
        display: flex;
        align-items: center;
      }
    }
    .tr-info {
      display: flex;
      align-items: center;
      margin: 10px 0 10px;
      font-size: 14px;
      > div {
        margin-left: 30px;
        color: #666;
      }
    }
  }
  .table-col-1 {
    width: 20%;
  }
  .table-col-2,
  .table-col-3 {
    width: 20%;
  }
  .table-col-4 {
    width: 20%;
  }
  .table-col-5 {
    width: 10%;
  }
  .detail-cls {
    > span {
      cursor: pointer;
      color: var(--el-color-primary);
    }
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: flex-start !important;
  }
}
.operationText {
  color: #2d80dd;
  cursor: pointer;
}
.searchOption {
  display: flex;
  width: 100%;
}
</style>
