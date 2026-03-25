<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-03-01 11:34:08
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="pro-content">
    <div class="EngName">
      <span class="EngRight"><h3>物流信息</h3></span>
    </div>
    <div class="EngName">
      <span class="EngRight">产品运费模板：</span>
      <el-select
        v-model="freightTemplateIdRef"
        class="m-2"
        placeholder="请选择"
        style="width: 320px"
      >
        <el-option
          v-for="item in templateList"
            :key="item.id"
            :label="item.name"
            :value="item.id"
        />
      </el-select>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/product'

defineOptions({ name: 'ProductAddThree' })

const freightTemplateIdRef = ref('')
let templateList: any = ref([])

/** 初始化 **/
onMounted(async () => {
    templateList.value = await AliExpressApi.getTemplateQueryFreightTemplates()
})

defineExpose({
  freightTemplateIdRef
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
