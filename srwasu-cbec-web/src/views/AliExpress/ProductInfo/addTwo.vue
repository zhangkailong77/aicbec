<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-21 15:56:43
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <div class="EngName">
      <span class="EngRight">
        <h3>包装信息</h3>
      </span>
    </div>
    <div class="EngName">
      &nbsp;&nbsp;&nbsp;&nbsp;
      &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
      <span class="EngRight"><span>*</span>产品包装后的重量：</span>
      包装重量填写,必须填写数字。
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <el-input-number v-model="from.weightRef" style="width: 320px" :precision="2" :step="0.1" :min="0.01" :controls="false" />
      <span class="tips">KG/件</span>
    </div>
    <div class="EngName">
      &nbsp;&nbsp;&nbsp;&nbsp;
      &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
      <span class="EngRight"><span>*</span>产品包装后尺寸：</span>
      包大小填写，必须填写数字。
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <el-input-number v-model="from.lRef" style="width: 120px" :controls="false" placeholder="长" />
      <el-input-number v-model="from.wRef" style="width: 120px" :controls="false" placeholder="宽" class="mg-l-20" />
      <el-input-number v-model="from.hRef" style="width: 120px" :controls="false" placeholder="高" class="mg-l-20" />
      <span class="tips">单位：厘米</span>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { reactive } from 'vue'

defineOptions({ name: 'ProductAddTwo' })

const from: any = reactive({
  weightRef: null,
  lRef: null,
  wRef: null,
  hRef: null
})

const verifyForm = () => {
  if (!from.weightRef) {
    ElNotification({
      message: '包装重量不能为空',
      type: 'warning'
    })
    return false
  }

  if (!from.lRef || !from.wRef || !from.hRef) {
    ElNotification({
      message: '包装后尺寸不能为空',
      type: 'warning'
    })
    return false
  }
  return true
}

defineExpose({
  verifyForm,
  from
})
</script>

<style scoped lang="less">
.pro-content {
  padding: 20px;

  .EngName {
    display: flex;
    align-items: center;
    margin-bottom: 20px;
    font-size: 13px;

    .tips {
      color: #000;
      opacity: 0.7;
      font-size: 12px;
      margin-left: 10px;
    }

    .EngRight {
      font-size: 13px;
      width: 150px;
      min-width: 150px;
      text-align: right;

      >span {
        color: red;
      }
    }
  }
}

.mg-l-20 {
  margin-left: 20px;
}

:deep(.el-checkbox) {
  margin-right: 15px;
}

:deep(.el-input-number .el-input__inner) {
  text-align: left;
}
</style>
