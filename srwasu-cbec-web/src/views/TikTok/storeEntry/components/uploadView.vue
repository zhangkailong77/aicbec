<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-19 11:53:09
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-22 18:37:07
 * @FilePath: uploadView.vue
 * @Descripttion: 
-->
<template>
  <div class="upload-box" :class="{ 'upload-add': fileList.length > limit - 1 }">
    <el-upload
      v-model:file-list="fileData"
      list-type="picture-card"
      :limit="limit"
      action="#"
      :auto-upload="false"
      ref="upload"
      @change="handlerChange"
    >
      
      <template #trigger>
       <div @click="handlerUpload">
        <slot>
          <el-icon><Plus /></el-icon>
        </slot>
       </div>
      </template>
      <template #file="{ file }">
        <div>
          <el-image class="el-upload-list__item-thumbnail" :src="file.data" />
          <span class="el-upload-list__item-actions">
            <span class="el-upload-list__item-preview" @click="handlePictureCardPreview(file)">
              <el-icon><zoom-in /></el-icon>
            </span>

            <span class="el-upload-list__item-delete" @click="handleRemove(file)">
              <el-icon><Delete /></el-icon>
            </span>
          </span>
        </div>
      </template>
    </el-upload>
    <el-dialog v-model="previewData.dialogVisible">
      <el-image w-full :src="previewData.dialogImageUrl" alt="Preview Image" />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { uploadImgs } from '@/api/tiktok/sellers'
import { Delete, Plus, ZoomIn } from '@element-plus/icons-vue'
const emit = defineEmits(['update:value'])
const props = defineProps({
  value: {
    type: Array,
    default: () => []
  },
  limit: {
    type: Number,
    default: 1
  }
})
const upload = ref()

const fileData = ref([])
const fileList = computed({
  set: (val) => {
    emit('update:value', val)
  },
  get: () => {
    return props.value
  }
})
const previewData = reactive({
  dialogVisible: false,
  dialogImageUrl: ''
})
const handlerChange = async (options) => {
  console.log(options)

  if (fileList.value.length < props.limit) {
    const res = await uploadImgs({ file: options.raw })
    fileList.value.push(res)
    fileData.value = fileList.value
  }
}
const httpRequest = (options) => {
  console.log(options,'提换')
}
const handlePictureCardPreview = (record) => {
  previewData.dialogImageUrl = record.data
  previewData.dialogVisible = true
}
const handleRemove = (file) => {
  console.log(fileList.value,'fileList.value--')
  console.log(file)
  let index = fileList.value.findIndex((itc) => itc?.uid == file.uid)
  if (index != -1) {
    fileList.value.splice(index,1)
    fileData.value = fileList.value
  }
}
</script>

<style lang="scss" scoped>
.upload-box {
}

.upload-add {
  :deep(.el-upload--picture-card) {
    display: none;
  }
}
</style>
