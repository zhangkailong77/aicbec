<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-11 11:17:09
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-11 14:14:28
 * @FilePath: mxUpload.vue
 * @Descripttion: 
-->
<template>
  <div class="suolv-box" v-if="list?.length > 0">
    <Transition v-for="(item, index) in list" :key="index">
      <div class="suolv no-border" v-if="item">
        <el-image :src="item" style="width: 100%; height: 100%;" />
        <div class="action">
          <el-icon color="#fff" @click="handlerAction(item, 'download')">
            <Download />
          </el-icon>
          <el-icon color="#fff" @click="handlerAction(item, 'del')">
            <Delete />
          </el-icon>
        </div>
      </div>
    </Transition>
  </div>
  <el-upload
ref="uploadRef" :limit="6" :auto-upload="false" accept="jpg,jpeg,png,gif" :show-file-list="false" v-if="list?.length < 6"
    @change="handlerUpload">
    <template #trigger>
      <div class="suolv">
        <el-icon size="28px" color="var(--el-text-color-secondary)">
          <UploadFilled />
        </el-icon>
      </div>
    </template>
  </el-upload>


</template>

<script setup lang='ts'>
import { UploadFilled, Download, Delete } from '@element-plus/icons-vue'
import { uploadImgs } from '@/api/B2B/attestation/index'
const emits = defineEmits(['update:list'])
const props = defineProps({
  list: {
    type: Array,
    default: () => []
  }
})
const uploadRef = ref()

const handlerUpload = async (UploadFile) => {
  console.log('上传数据', UploadFile)
  const res = await uploadImgs({ file: UploadFile.raw })
  console.log(res,'数据----')
  emits('update:list', [...props.list, res.data])
}
const handlerAction = (url, type) => {

  if (type == 'del') {
    let lists = props.list.filter(itc => itc != url)
    emits('update:list', lists)
  } else {
    location.href = url
  }
}
</script>


<style lang='less' scoped>
.suolv {
  background-color: var(--el-fill-color-lighter);
  border: 1px dashed var(--el-border-color-darker);
  overflow: hidden;
  border-radius: 6px;
  box-sizing: border-box;
  cursor: pointer;
  width: 97px;
  height: 97px;
  display: inline-flex;
  justify-content: center;
  align-items: center;
  margin: 0 8px 8px 0;
}

.suolv-box {
  display: flex;
  align-items: center;
  flex-wrap: wrap;

  .suolv {
    position: relative;
    cursor: auto;

    .action {
      font-size: 20px;
      position: absolute;
      top: 0;
      bottom: 0;
      left: 0;
      right: 0;
      display: inline-flex;
      justify-content: center;
      align-items: center;
      background-color: rgba(0, 0, 0, 0.5);
      transition: opacity .3s;
      opacity: 0;

      .el-icon {
        cursor: pointer;
        padding: 0 5px;
      }

    }

    &:hover {
      .action {
        opacity: 1;

      }
    }

  }

  .no-border {
    border: 0;
  }
}

.v-enter-active,
.v-leave-active {
  transition: opacity 0.5s ease;
}

.v-enter-from,
.v-leave-to {
  opacity: 0;
}
</style>