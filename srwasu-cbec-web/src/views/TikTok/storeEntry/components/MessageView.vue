<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-19 10:29:55
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-19 10:50:48
 * @FilePath: MessageView.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogVisible" title="" width="500" align-center>
    <template #title>
      <div class="dialog-title">
        <el-icon color="#E6A23C" size="24px">
          <WarnTriangleFilled />
        </el-icon>
        <span class="dialog-text"> The current information will be cleared </span>
      </div>
    </template>
    <div class="dialog-message"> The information already entered will be cleared. Continue? </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button class="confirm-ok" color="#009995" @click="handlerConfirm"> OK </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import {WarnTriangleFilled} from '@element-plus/icons-vue'
const emit = defineEmits(['update:visiable', 'submit'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const dialogVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => props.visiable
})
const handlerConfirm = () => {
  emit('submit')
}
</script>

<style lang="scss" scoped>
$color-text-1: #000000eb;
$color-text-2: #000000a6;
$color-text-3: #0000008c;
$bg-color-1: #009995;
$border-color-1: #00000024;

.dialog-message {
  position: relative;
  padding: 0 24px;
  padding-left: 56px;
  font-size: 16px;
  color: $color-text-3;
}

.dialog-title {
  display: flex;
  font-size: 20px;
  font-weight: 500;
  line-height: 36px;
  color: $color-text-1;
  align-items: center;
}

</style>
