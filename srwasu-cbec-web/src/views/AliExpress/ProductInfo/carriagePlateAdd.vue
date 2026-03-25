<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-21 10:36:26
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <div class="product-title">
      <span>创建运费模板</span>
    </div>
    <div class="searchBox">
      <el-input
        v-model="maNameRef"
        placeholder="请输入运费模板名称"
        class="input-with-select"
        style="width: 280px"
      />
      <el-button type="primary" @click="back">返回</el-button>
    </div>
    <!-- 列表 -->
    <ContentWrap style="margin-top: 20px">
      <el-table v-loading="loading" :data="msList">
        <el-table-column label="选择物流" align="left" prop="name">
          <template #default="scope">
            <!-- <div class="first-col-cls">{{ scope.row.expressEngName }}</div> -->
            <div class="first-col-cls">{{ scope.row.expressCnhName }}</div>
          </template>
        </el-table-column>
        <el-table-column label="运费设置" align="left" prop="freightTemplateType" width="400px">
          <template #default="scope">
            <div class="ms-settings">
              <el-radio-group
                v-model="scope.row.freightTemplateType"
                class="ml-4"
                @change="changeMs(scope.row)"
              >
                <el-radio :label="1" size="large" v-show="scope.row.expressEngName != 'YunDa'">标准运费</el-radio>
                <el-radio :label="2" size="large" v-show="scope.row.expressEngName != 'YunDa'">卖家承担运费</el-radio>
                <div class="radio-cls" v-show="scope.row.expressEngName == 'YunDa'">
                  <el-radio :label="3" size="large">自定义运费</el-radio>
                  <el-input-number
                    v-model="scope.row.freightPrice"
                    class="mx-4"
                    :min="0"
                    :max="10000"
                    size="small"
                    style="width: 90px"
                    controls-position="right"
                  />
                  <span style="width: 100px;height: 100%;font-size: 12px;">元/kg</span>
                </div>
              </el-radio-group>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="到达时间设置" align="left" prop="packageId" width="400px">
          <template #default="scope">
            <div class="ms-settings">
              <el-radio-group
                v-model="scope.row.arrivalTimeType"
                class="ml-4"
                @change="changeArraval(scope.row)"
              >
                <div class="radio-cls">
                  <el-radio :label="1" size="large">承诺运达时间</el-radio>
                  <div v-show="scope.row.arrivalTimeType == 1" class="arrivalT-cls">
                    <el-input-number
                      v-model="scope.row.arrivalDay"
                      class="mx-2"
                      :min="0"
                      :max="10000"
                      size="small"
                      style="width: 80px"
                      controls-position="right"
                    />
                    <span style="font-size: 12px">天</span>
                  </div>
                </div>
                <div class="radio-cls" style="position: relative">
                  <el-radio :label="2" size="large">自定义运达时间</el-radio>
                  <div v-show="scope.row.arrivalTimeType == 2">
                    <el-date-picker
                      v-model="scope.row.arrivalTime"
                      type="datetime"
                      placeholder="请选择日期时间"
                      value-format="YYYY-MM-DD HH:mm:ss"
                    />
                  </div>
                </div>
              </el-radio-group>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="left" min-width="70" fixed="right">
          <template #default="scope">
            <el-button type="danger" @click="handleAdd(scope.row)"> 保存 </el-button>
          </template>
        </el-table-column>
      </el-table>
    </ContentWrap>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/product'

import { ElMessage, ElNotification } from 'element-plus'

const { replace } = useRouter()
const { query } = useRoute() // 查询参数

const maNameRef = ref('')

const loading = ref(false) // 列表的加载中

const msList = ref([
  {
    expressCnhName: '官方物流',
    expressEngName: 'SF',
    freightTemplateType: 1, // 运费设置
    freightPrice: null, // 运费为自定义时需输入，其他类型为null
    arrivalTimeType: 1,
    arrivalDay: null,
    arrivalTime: null
  },
  {
    expressCnhName: '自定义物流',
    expressEngName: 'YunDa',
    freightTemplateType: 1, // 运费设置
    freightPrice: null, // 运费为自定义时需输入，其他类型为null
    arrivalTimeType: 1,
    arrivalDay: null,
    arrivalTime: null
  }
])

/** 初始化 **/
onMounted(async () => {
  if (query.id) {
    let data = await AliExpressApi.templateGet(query.id)
    console.log(data, data.freightTemplateType, data.expressCnhName == '官方物流')
    if (data.expressCnhName == '官方物流') {
      msList.value[0] = data
    } else {
      msList.value[1] = data
    }
    maNameRef.value = data.name
  }
})

const changeMs = (record: any) => {
  if (['1', '2'].includes(record.freightTemplateType)) {
    record.freightPrice = null
  }
}

const changeArraval = (record: any) => {
  if (['1'].includes(record.arrivalTimeType)) {
    record.arrivalTime = null
  }
  if (['2'].includes(record.arrivalTimeType)) {
    record.arrivalDay = null
  }
}

const handleAdd = async (record: any) => {
  console.log(record)
  if (!maNameRef.value) {
    ElMessage.error('名称不能为空')
    return
  }
  if (record?.freightTemplateType == 3 && !record?.freightPrice) {
    ElMessage.error('请填写自定义运费')
    return
  }
  if (record?.arrivalTimeType == 1 && !record?.arrivalDay) {
    ElMessage.error('请填写承诺运达时间')
    return
  }
  if (record?.arrivalTimeType == 2 && !record?.arrivalTime) {
    ElMessage.error('请选择自定义运达时间')
    return
  }
  const params = {
    ...record,
    name: maNameRef.value
  }

  if (query.id) {
    params.id = query.id;
    await AliExpressApi.freightTemplateUpdate(params);
  } else {
    await AliExpressApi.freightTemplateCreate(params)
  }
  console.log('params', params)
  ElNotification({
    title: '成功',
    message: '执行成功',
    type: 'success'
  })
  replace({
    path: '/smtMasMg/index'
  })
}

const back = () => {
  replace({
    path: '/smtMasMg/index'
  })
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
  // margin: 12px 0;
  > span {
    font-weight: bold;
    font-size: 22px;
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.add-cls {
  padding: 6px 10px;
  padding-bottom: 9px;
  font-size: 12px;
  margin-left: 100px;
  background: #2d80dd;
  border-radius: 5px;
  color: #fff;
  cursor: pointer;
}

:deep(.el-card__body) {
  padding: 0;
}
:deep(.el-table th.el-table__cell) {
  color: #000;
}
:deep(.el-table tr) {
  color: #000;
}
:deep(.el-card) {
  border: none;
  background: rgba(255, 255, 255, 0);
}

.searchBox {
  padding: 20px 60px 10px 0;
  display: flex;
  justify-content: space-between;
}

.f-cls {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
.ms-settings {
  :deep(.el-radio-group) {
    display: inline-flex;
    flex-direction: column;
    align-items: flex-start;
    flex-wrap: wrap;
    font-size: 0;
  }
}
.radio-cls {
  display: flex;
  align-items: center;
  > label {
    margin-right: 10px;
  }
  :deep(.el-input-group__append) {
    padding: 0 6px;
    color: var(--el-color-primary);
  }
}
.arrivalT-cls {
  > span {
    font-size: 12px;
    color: var(--el-color-primary);
  }
}
.first-col-cls {
  font-weight: bold;
}
</style>
