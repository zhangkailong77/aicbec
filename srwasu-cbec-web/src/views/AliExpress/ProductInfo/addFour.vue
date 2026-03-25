<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-01 11:33:34
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <div class="EngName">
      <span class="EngRight"><h3>其他信息</h3></span>
    </div>
    <div class="EngName">
      <span class="EngRight"><span>*</span>产品发布条款：</span>
      <el-checkbox v-model="checkedRef" :label="labelRef" size="large" />
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'

defineOptions({ name: 'ProductAddFour' })

const checkedRef = ref(false)
const labelRef = ref('在提交发布此产品之前，我已阅读并同意了阿里巴巴中国用户交易服务协议。')

const verifyForm = () => {
  if (!checkedRef.value) {
    ElNotification({
      message: '请先同意产品发布条款',
      type: 'warning'
    })
    return false
  }
  return true
}

defineExpose({
  verifyForm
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
      > span {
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
