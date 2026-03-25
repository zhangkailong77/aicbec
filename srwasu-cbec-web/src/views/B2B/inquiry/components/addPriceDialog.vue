<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-05 11:45:31
 * @FilePath: \srwasu-cbec-web\src\views\B2B\inquiry\components\addPriceDialog.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="centerDialogVisible" title="添加垃圾询价" width="30%">
    <div class="content">
      <p class="tip">执行该操作后，该会话下的所有信息都会出现在垃圾询价内！</p>
      <div class="title">您认为该询价属于哪种垃圾信息：</div>

      <el-radio-group v-model="radio" class="ml-4">
        <el-radio :label="item.value" size="large" v-for="(item, index) in list" :key="index">{{
          item.label
        }}</el-radio>
      </el-radio-group>
      <el-divider />
      <el-checkbox v-model="isAdd">是否将发件人添加到黑名单？ </el-checkbox>
    </div>
    <template #footer>
      <span class="dialog-footer">
        <el-button type="primary" @click="addSuccess"> 确认 </el-button>
        <el-button @click="centerDialogVisible = false">取消</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  }
})
const emits = defineEmits(['update:visiable'])

const centerDialogVisible = computed({
  get: () => props.visiable,
  set: (val) => emits('update:visiable', val)
})
const list = ref<Array<{ label: string; value: string }>>([
  {
    label: '广告信',
    value: '0'
  },
  {
    label: '钓鱼',
    value: '1'
  },
  {
    label: '疑是欺诈',
    value: '2'
  },
  {
    label: '其他',
    value: '3'
  }
])
const isAdd = ref<boolean>(false)
const radio = ref<string>()

const addSuccess = () => {
  // 提示成功!
  ElNotification({
    title: '成功',
    message: '修改成功',
    type: 'success'
  })
  centerDialogVisible.value = false
}
</script>

<style lang="less">
.content {
  .el-radio-group {
    .el-radio.el-radio--large {
      &:nth-of-type(2n) {
        padding-right: 24%;
      }
    }
  }

  font-size: 12px;
  color: #333;

  .title {
    font-size: 14px;
  }

  .tip {
    margin-bottom: 20px;
    margin-top: 0px;
  }

  .el-divider--horizontal {
    margin: 10px 0;
  }

  .el-checkbox__label {
    font-size: 12px;
    color: #333;
  }
}
</style>
