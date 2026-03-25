<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-08 11:46:17
 * @FilePath: offerDialog.vue
 * @Descripttion: 
-->
<template>
  <el-dialog
    v-model="dialogTableVisible"
    width="20%"
    :close-on-click-modal="false"
    title="批量出价"
  >
    <div class="offer-box">
      <el-radio-group v-model="checkedRadio">
        <div class="radio-item">
          <el-space direction="horizontal" :size="20">
            <div class="radio-its">
              <el-radio label="0">将价格在原来基础上</el-radio>
            </div>

            <div class="radios">
              <el-space direction="horizontal" :size="0">
                <el-select v-model="basePrice" :disabled="checkedRadio != '0'">
                  <el-option label="降低" value="-" />
                  <el-option label="提高" value="+" />
                </el-select>
                <el-input value="10" :disabled="checkedRadio != '0'">
                  <template #suffix> % </template>
                </el-input>
              </el-space>
            </div>
          </el-space>
        </div>
        <div class="radio-item">
          <el-space direction="horizontal" :size="20">
            <div class="radio-its">
              <el-radio label="1">将价格在原来基础上</el-radio>
            </div>
            <div class="radios">
              <el-space direction="horizontal" :size="0">
                <el-select v-model="basePrice" :disabled="checkedRadio != '1'">
                  <el-option label="降低" value="-" />
                  <el-option label="提高" value="+" />
                </el-select>
                <el-input value="10" :disabled="checkedRadio != '1'">
                  <template #prefix> ￥ </template>
                </el-input>
              </el-space>
            </div>
          </el-space>
        </div>
        <div class="radio-item">
          <el-space direction="horizontal" :size="20">
            <div class="radio-its">
              <el-radio label="2">修改价格</el-radio>
            </div>
            <div class="radios">
              <el-input value="10" :disabled="checkedRadio != '2'">
                <template #prefix> ￥</template>
              </el-input>
            </div>
          </el-space>
        </div>
      </el-radio-group>
    </div>
    <template #footer>
      <span class="dialog-footer">
        <el-button type="primary" @click="handlerOk" round>确认</el-button>
        <el-button round @click="handlerCancel"> 取消 </el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
const emits = defineEmits(['update:visiable'])
const props = defineProps({
  title: {
    type: String,
    default: ''
  },
  visiable: {
    type: Boolean,
    default: false
  }
})
const basePrice = ref('')
const dialogTableVisible = computed({
  set: (val) => {
    emits('update:visiable', val)
  },
  get: () => props.visiable
})

const checkedRadio = ref<string>()

const handlerOk = () => {
  emits('update:visiable', false)
}
const handlerCancel = () => {
  emits('update:visiable', false)
}
</script>

<style lang="less">
div {
  box-sizing: border-box;
}
.offer-box {
  .radio-item {
    .radio-its {
      width: 150px;
    }
    .radios {
    }
  }
}
.el-dialog__body {
  padding-top: 0;
}
.dialog-footer {
  width: 100%;
  display: flex;
  justify-content: flex-start;
}
</style>
