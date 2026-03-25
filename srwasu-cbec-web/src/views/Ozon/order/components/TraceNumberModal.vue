<template>
  <div class="modal-overlay" v-if="visible">
    <div class="modal-content">
      <h2>追踪号码</h2>
      <el-tooltip
        class="item"
        effect="dark"
        :content="selectedOrder?.shipmentId"
        placement="top"
        :disabled="!isTextOverflowed"
      >
        <p ref="titleRef" class="modal-title">
          <el-icon :style="{fontSize:'25px',paddingRight:'5px'}"><TakeawayBox /></el-icon>
          <span class="text">{{ selectedOrder?.shipmentId }}</span>
        </p>
      </el-tooltip>
      <OzonInput
        v-model="traceNumber"
        placeholder="请输入追踪号码"
        :is-show-float-label="false"
        :style="{ height: '50px' }"
      />
      <div class="modal-actions">
        <button @click="handleCancel" class="button-white" :style="{ padding: '10px' }">取消</button>
        <button @click="handleConfirm" class="button-blue" :style="{ padding: '10px' }">确定</button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, watch, nextTick } from 'vue'
import { OzonInput } from "@/views/Ozon/components"
import { OzonOrderVO } from "@/api/ozon/warehouse"
import {TakeawayBox} from '@element-plus/icons-vue'

const props = defineProps({
  visible: {
    type: Boolean,
    required: true
  },
  selectedOrder: {
    type: Object as () => OzonOrderVO,
    required: true,
  }
})

const emit = defineEmits(['confirm', 'cancel'])

const traceNumber = ref('')
const titleRef = ref<HTMLElement | null>(null)
const isTextOverflowed = ref(false)

const handleConfirm = () => {
  emit('confirm', traceNumber.value)
}

const handleCancel = () => {
  emit('cancel')
}

const checkTextOverflow = () => {
  if (titleRef.value) {
    const textSpan = titleRef.value.querySelector('.text')
    if (textSpan) {
      isTextOverflowed.value = textSpan.scrollWidth > textSpan.clientWidth
    }
  }
}

onMounted(() => {
  checkTextOverflow()
})

watch(() => props.selectedOrder?.shipmentId, () => {
  nextTick(() => {
    checkTextOverflow()
  })
})
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 3;
}

.modal-content {
  background-color: white;
  padding: 20px;
  border-radius: 8px;
  width: 300px;
}

.modal-title {
  display: flex;
  align-items: center;
  max-width: 100%;
  white-space: nowrap;
  overflow: hidden;
}

.modal-title .text {
  flex: 1;
  font-size: 12px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.modal-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.modal-actions button {
  margin-left: 10px;
}


</style>
