<template>
  <el-dialog
    v-model="dialogVisible"
    :title="null"
    width="360px"
    height="300px"
    style=" padding-bottom: 30px; padding-left: 30px; margin-top: 18%; border-radius: 20px;"
    @closed="handleClose"
    :modal-append-to-body="false"
    :append-to-body="true"
    custom-class="custom-dialog"
  >
    <div class="dialog-header">
      <span>关闭页面？</span>
    </div>
    <div class="dialog-message">
      广告活动设置和选定的商品将不会被保存。
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button class="confirm-button" type="primary" @click="handleConfirm">
          {{ confirmButtonText }}
        </el-button>
        <el-button class="cancel-button" @click="handleCancel">
          {{ cancelButtonText }}
        </el-button>
        
      </div>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, nextTick } from 'vue'

const props = defineProps({
  title: {
    type: String,
    default: '提示'
  },
  message: {
    type: String,
    default: '此操作将永久删除该文件，是否继续？'
  },
  cancelButtonText: {
    type: String,
    default: '留下'
  },
  confirmButtonText: {
    type: String,
    default: '关闭'
  },
  
})

const emit = defineEmits(['confirm-close', 'cancel-close'])

const dialogVisible = ref(false)

const showConfirm = () => {
  dialogVisible.value = false
  nextTick(() => {
    dialogVisible.value = true
  })
}

const handleConfirm = () => {
  dialogVisible.value = false
  emit('confirm-close')
}

const handleCancel = () => {
  dialogVisible.value = false
  emit('cancel-close')
}

const handleClose = () => {
  dialogVisible.value = false
  emit('cancel-close')
}

defineExpose({
  showConfirm
})
</script>

<style scoped>
.custom-dialog {
  padding: 16px;
  border-radius: 10px !important;
}

.dialog-header {
  display: flex;
  margin-bottom: 20px;
  font-size: 25px;
  font-weight: bold; 
  color: black;
  justify-content: space-between;
  align-items: center;
}

.dialog-message {
  margin-bottom: 20px;
  font-size: 16px;
  color: black;
}

.dialog-footer {
  display: flex;
  justify-content: flex-start;
  gap: 8px;
}

.cancel-button {
  height: 45px;
  font-size: 16px;
  font-weight: bold;
  color: #255af6;
  background-color: #f0f2f5;
  border-color: #f0f2f5;
  border-radius: 10px;
  
}

.cancel-button:hover {
  background-color: #e7ebf0;
}

.confirm-button {
  height: 45px;
  font-size: 16px;
  font-weight: bold;
  color: white;
  background-color: #e63a23;
  border-color: #d64835;
  border-radius: 10px;
}

.confirm-button:hover {
  background-color: #833538;
  border-color: #833538;
}

</style>
