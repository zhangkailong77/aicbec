<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-23 10:08:02
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-11 18:41:41
 * @FilePath: index.vue
 * @Descripttion: 
-->
<!--
 * @Author: liangkai 971484265@qq.com
 * @Date: 2024-04-17 14:24:56
 * @LastEditors: liangkai 971484265@qq.com
 * @LastEditTime: 2024-04-17 16:57:24
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="page-view-container">
    <div class="flex">
      <h2>退回订单</h2>
      <div style="margin-top: 25px; margin-left: 20px">
        <span>退回商家</span>
        <span style="margin-right: 16px; margin-left: 16px">退回Lazada质检仓</span>
        <span>仅退款</span>
      </div>
    </div>
    <el-tabs v-model="activeName" class="demo-tabs">
      <el-tab-pane
        :label="item.label"
        :name="item.value"
        :key="index"
        v-for="(item, index) in tablist"
      />
    </el-tabs>

    <div class="box">
      <div class="flex">
        <el-button>今天</el-button>
        <el-button>昨天</el-button>
        <el-button>过去7天</el-button>
        <el-button>过去30天</el-button>
        <el-button>自定义</el-button>
        <div style="width: 400px">
          <el-date-picker
            v-model="value1"
            type="datetimerange"
            range-separator="-"
            start-placeholder="起始日期"
            end-placeholder="结束日期"
            style="margin-left: 10px"
          />
        </div>
      </div>
    </div>
    <div class="box flex">
      <div>
        <el-input
          v-model="input3"
          style="max-width: 600px"
          placeholder=""
          class="input-with-select"
        >
          <template #prepend>
            <el-select v-model="select" placeholder="订单ID" style="width: 115px">
              <el-option label="订单ID" value="1" />
              <el-option label="退货订单ID" value="2" />
              <el-option label="运单号" value="3" />
              <el-option label="产品名称" value="4" />
            </el-select>
          </template>
          <template #append>
            <el-button :icon="Search" @click="handlerSearch" />
          </template>
        </el-input>
      </div>
      <div style="margin-left: 20px">
        <el-input
          v-model="input8"
          style="max-width: 600px"
          placeholder=""
          class="input-with-select"
        >
          <template #prepend>
            <el-select v-model="select2" placeholder="客户电话" style="width: 115px">
              <el-option label="客户电话" value="1" />
              <el-option label="客户邮件" value="2" />
            </el-select>
          </template>
          <template #append>
            <el-button :icon="Search" />
          </template>
        </el-input>
      </div>
      <div style="margin-left: 20px">
        <el-select v-model="value3" placeholder="原因" style="width: 300px">
          <el-option
            v-for="item in options"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </div>
      <div style="margin-left: 20px">
        <el-select v-model="value4" placeholder="物流状态" style="width: 300px">
          <el-option
            v-for="item in options"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </div>
    </div>
    <div class="box" style="margin-top: 20px">
      <div class="rightButton">
        <el-button
          ><el-icon class="el-icon--left"><Download /></el-icon>导出</el-button
        >
        <el-button>历史记录</el-button>
      </div>
    </div>
    <div class="box" style="margin-top: 20px" v-loading="loading" v-if="data.length > 0">
      <div class="box-item" v-for="(item, index) in data" :key="index">
        <el-descriptions>
          <el-descriptions-item label="订单ID">
            <el-link :underline="false" type="primary">
              {{ item.orderNumber }}
            </el-link>
          </el-descriptions-item>
          <el-descriptions-item label="订单日期">{{ item.createTime }}</el-descriptions-item>
          <el-descriptions-item label="账号">张无忌</el-descriptions-item>
          <el-descriptions-item label="退货订单ID">{{ item.orderNumber }}1</el-descriptions-item>
          <el-descriptions-item label="退货订单日期">{{ item.orderNumber }}</el-descriptions-item>
        </el-descriptions>
        <el-divider />
        <el-row :gutter="20" class="flex flex-nowrap! mr-0!">
          <el-col :span="1" class="imgbg flex">
            <img style="flex-shrink: 0" :src="item.productImg" alt="" />
          </el-col>
          <el-col :span="21">
            <el-descriptions :title="item.title">
              <el-descriptions-item label="卖家skuid:" style="width: 300px"
                >YZ3CQJ38WH+YZ3CSO64SD</el-descriptions-item
              >
              <el-descriptions-item label="退款金额:">{{ item.refundAmount }}</el-descriptions-item>
              <el-descriptions-item label="退货商品ID:"
                >{{ item.orderNumber }}1</el-descriptions-item
              >
              <el-descriptions-item label="我的支付:">{{ item.refundAmount }}</el-descriptions-item>
              <el-descriptions-item label="订购商品ID:">{{
                item.orderNumber
              }}</el-descriptions-item>
              <el-descriptions-item label="退货原因:">{{ item.reason }}</el-descriptions-item>
              <el-descriptions-item label="状态:">
                <el-link :underline="false" type="primary">{{
                  item.status == '-3'
                    ? '有争议'
                    : item.status == '-2'
                      ? '已退款'
                      : item.status == '-5'
                        ? '申请退款中'
                        : item.status == '200'
                          ? '退回仓库'
                          : item.status == '400'
                            ? '退款中'
                            : item.status == '600'
                              ? '已拒绝'
                              : '关闭退款'
                }}</el-link>
              </el-descriptions-item>
            </el-descriptions>
          </el-col>
          <el-col :span="2">
            <el-space direction="vertical" alignment="normal" v-if="item.status == '-5'">
              <el-button
                v-for="(itec, index) in returnBtn"
                :key="index"
                @click="handlerAction(itec, item)"
                >{{ itec.label }}</el-button
              >
            </el-space>
          </el-col>
        </el-row>
        <el-divider />
        <div class="rightButton">
          <el-button>物流状态</el-button>
        </div>
      </div>
    </div>
    <div class="box" v-else>
      <el-empty description="description" />
    </div>
    <div class="f-cls">
      <!-- 分页 -->
      <el-pagination
        :total="total"
        v-model:current-page="formData.pageNo"
        v-model:page-size="formData.pageSize"
        layout="prev, pager, next, ->"
        @current-change="loadData"
      />
    </div>
  </div>
</template>
<script lang="ts" setup>
import { tablist, returnBtn } from './common'
import { lazadaorderpage, lazadaorderUpdte } from '@/api/lazada/commodity'
import { Search, Download } from '@element-plus/icons-vue'
const activeName = ref('-3,-2,-5,200,400,600')
const data = ref()
const loading = ref(false)
const total = ref(0)
const value1 = ref('')
const select = ref('')
const input3 = ref('')
const select2 = ref('')
const value3 = ref('')
const value4 = ref('')
const input8 = ref('')
const options = []
const formData = ref({
  pageNo: 1,
  pageSize: 10,
  status: '-3,-2,-5,200,400,600',
  orderNumber: '',
  title: ''
})

const loadData = async () => {
  loading.value = true
  const res = await lazadaorderpage(formData.value)
  data.value = res.list || []
  total.value = res.total
  loading.value = false
}
const handlerSearch = async () => {
  if (select.value == '4') {
    formData.value.title = input3.value
  } else {
    formData.value.orderNumber = input3.value
  }
  await loadData()
}
const handlerAction = async (btnAction, record) => {
  switch (btnAction.value) {
    case '0':
      // 仅退款
      record.status = '400'
      await lazadaorderUpdte(record)
      break
    case '1':
      // 退货和退款
      record.status = '-5'
      await lazadaorderUpdte(record)
      break
    case '2':
      // 转发给代理
      record.status = '-3'
      await lazadaorderUpdte(record)
      break
    case '3':
      // 拒绝
      record.status = '600'
      await lazadaorderUpdte(record)
      break
  }
  await ElMessage.success('操作成功')
  await loadData()
}
watch(
  activeName,
  () => {
    formData.value.status = activeName.value
    loadData()
  },
  { deep: true, immediate: true }
)
</script>
<style scoped lang="less">
* {
  box-sizing: border-box;
}
.page-view-container {
  height: 100%;
  padding: 12px 0;
  margin: 0 24px;
}
.box {
  width: 100%;
  height: auto;
  background: #fff;
  border-radius: 8px;
  padding: 10px;
}
span {
  font-size: 12px;
}
.searchText {
  line-height: 30px;
  font-size: 14px;
  margin-right: 10px;
}
.imgbg {
  margin-right: 20px;
  width: 50px;
  height: 50px;
}
.imgbg img {
  width: 100%;
  height: 100%;
}
.el-descriptions__body .el-descriptions__table:not(.is-bordered) .el-descriptions__cell {
  padding-bottom: 0;
}
.rightButton {
  display: flex;
  justify-content: right;
  margin-right: 30px;
}
.f-cls {
  display: flex;
  align-items: center;
  margin-top: 10px;
}
</style>
