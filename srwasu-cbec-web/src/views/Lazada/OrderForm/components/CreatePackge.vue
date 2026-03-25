<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-05-10 11:43:09
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-10 14:19:23
 * @FilePath: CreatePackge.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogFormVisible" title="创建包裹" width="35%" class="create-package">
    <div class="create-package-box">
      <div class="tips">
        <el-space>
          <el-icon color="#2cb360">
            <SuccessFilled />
          </el-icon>
          <span>成功创建包裹</span>
        </el-space>
      </div>
      <p class="label-text">选择打印</p>
      <div class="print-check">
        <el-checkbox-group v-model="printSelect" size="large">
          <el-checkbox-button
            v-for="city in list"
            :key="city.value"
            :value="city.value"
            :label="city.value"
          >
            {{ city.label }}
          </el-checkbox-button>
        </el-checkbox-group>
      </div>
      <p class="label-text"><span>总包数：1</span><span>总项目：2</span> </p>
      <div class="table-box">
        <el-table :data="tableData" border>
          <el-table-column prop="orderNumber" label="订单号" />
          <el-table-column prop="num" label="商品" />
          <el-table-column  label="物流服务提供商" >
            LEX TH
            </el-table-column>
          <el-table-column label="发票编号" >
            <template #default>
              <el-input v-model="bhNum" placeholder="发票编号"/>
            </template>
            </el-table-column>
          <el-table-column prop="bank" label="追踪号码" />

          <el-table-column prop="chanel" label="仓库" />

        </el-table>
      </div>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="handlerSubmit(0)">重新打包</el-button>

        <el-button type="primary" plain @click="handlerSubmit(1)">发货和打印</el-button>

        <el-button type="primary" @click="handlerSubmit(2)">仅打印</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { SuccessFilled } from '@element-plus/icons-vue'
const emit = defineEmits(['update:visiable','update:data','submit'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  },
  data:{
    type:Array,
    default: () => []
  }
})
const list = [
  {
    label: 'AWB',
    value: '0'
  },
  {
    label: '发票',
    value: '1'
  },
  {
    label: '拣货单',
    value: '2'
  },
  {
    label: '清单',
    value: '3'
  }
]
const printSelect = ref(['0'])
const bhNum = ref('')
const dialogFormVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => props.visiable
})
const tableData = computed({
  set: (val) => {
    emit('update:data', val)
  },
  get: () => props.data
})

const handlerSubmit = (val) => {
  dialogFormVisible.value = false
  emit('submit',val)
}
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  margin: 0;
}

.create-package-box {
  .tips {
    padding: 12px;
    color: #4f5669;
    background-color: #d8f3de;
    border-color: #d8f3de;
    border-style: solid;
    border-width: 1px;
    border-radius: 8px;
    box-shadow: none;
  }

  .label-text {
    font-size: 16px;
    line-height: 48px;
    color: #4f5669;
  }

  .print-check {
    :deep(.el-checkbox-group) {
      display: flex;
      gap: 8px;
    }

    :deep(.el-checkbox-button) {
       overflow: hidden;
    }

    :deep(.el-checkbox-button__inner) {
      display: inline-block;
      max-width: 100%;
      min-width: 40px;
      font-size: 16px;
      color: #4f5669;
      white-space: nowrap;
      vertical-align: middle;
      background-color: transparent;
      border-color: #c4c6cf;
      border-style: solid;
      border-width: 1px;
      border-radius: 8px;
      outline: 0;
      box-shadow: none;
      transition: all 0.1s linear;
    }

    :deep(.is-checked .el-checkbox-button__inner) {
      position: relative;
      color: #1a71ff;
      background-color: transparent;
      border-color: #1a71ff;
    }

    :deep(.is-checked::before) {
      position: absolute;
      right: -14px;
      bottom: -14px;
      width: 28px;
      height: 28px;
      -webkit-font-smoothing: antialiased;
      background-color: #1a71ff;
      content: '';
      transform: rotate(45deg);
    }

    :deep(.is-checked::after) {
      position: absolute;
      right: 0;
      bottom: 0;
      width: 12px;
      height: 12px;
      font-family: NextIcon;
      font-size: 12px;
      -webkit-font-smoothing: antialiased;
      line-height: 12px;
      content: url('@/assets/svgs/dui.svg');
      transform: scale(0.6);

    }
  }

  .table-box{

  }
}
</style>
