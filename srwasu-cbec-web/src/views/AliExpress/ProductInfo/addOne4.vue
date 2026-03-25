<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-01 11:46:38
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <div class="EngName" style="align-items: flex-start">
      <span class="EngRight">产品详情描述：</span>
      <div class="msDescribe">
        <div class="Mswords">
          详细描述一般包含产品功能属性、支付物流、售后服务、公司实力等内容.
        </div>
      </div>
    </div>
    <div class="EngName">
      <span class="EngRight"></span>
      <div class="" style="width: 60%">
        <Editor v-model:modelValue="descriptionRef" height="300px" />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'

defineOptions({ name: 'ProductAddOneSubFour' })

const descriptionRef = ref('')


defineExpose({
  descriptionRef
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
    .EngRight {
      font-size: 13px;
      width: 150px;
      min-width: 150px;
      text-align: right;
      > span {
        color: red;
      }
    }
    .tips {
      color: #000;
      opacity: 0.7;
      font-size: 12px;
      margin-left: 10px;
    }
    .msDescribe {
      width: 60%;
      padding-left: 10px;
      font-size: 12px;
    }
  }
}

.mg-l-20 {
  margin-left: 20px;
}
</style>
