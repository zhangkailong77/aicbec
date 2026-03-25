<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-02 11:46:16
 * @FilePath: categoryDialog.vue
 * @Descripttion: 
-->
<template>
  <el-dialog
    v-model="centerDialogVisible"
    title="选择主营一级类目"
    width="700px"
    align-center
    modal-class="dialog-body"
    :before-close="handleClose"
  >
    <div class="dialog-box">
      <p class="title-1"
        >当前默认主营一级类目是办公文教用品（发品量最多的一级类目）选定后，大促与行业活动时将以该主营一级类目申报进入行业垂直会场；星等级将以该主营一级类目下发品量最多的二级类目进行评定。</p
      >
      <p class="title-2"
        >请慎重选择，主营一级类目一经选定，合同年内仅允许更改两次，历史修改记录2021-06-27
        <el-button type="text">了解更多</el-button></p
      >
      <div>
        <el-select v-model="category" class="select-category" placeholder="请选择公司主营类目">
          <el-option
            v-for="item in list"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </div>
      <div class="list-box">
        <div class="list-title">
          <span>一级类目选择参考</span>
          <span></span>
          <span>二级类目</span>
          <span> 预测星等级</span>
        </div>
        <div class="list-content">
          <span>商品数第一多 </span>
          <span>体育与娱乐</span>
          <span>其他体育和娱乐产品</span>
          <span>0 星</span>
        </div>
      </div>
    </div>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="centerDialogVisible = false" round>取消</el-button>
        <el-button color="#1047f5" @click="handlerSelected" round> 确定 </el-button>
      </span>
    </template>
  </el-dialog>
</template>
<script lang="ts" setup>
import { ElMessageBox } from 'element-plus'
 
const props = withDefaults(
  defineProps<{
    list: { label: string; value: string }[],
    visible: boolean
  }>(),
  {
    list: () => [],
    visible:() => false
  }
)
const emits = defineEmits(['update:visible', 'update:selected'])
const centerDialogVisible = computed({
  set: (val) => emits('update:visible', val),
  get: () => props.visible
})

// data
const category = ref<string>('')
// function
const handleClose = (done) => {
  ElMessageBox.confirm('确认关闭？')
    .then(() => {
      done()
    })
    .catch(() => {})
}
const handlerSelected = () => {
  centerDialogVisible.value = false
  emits('update:selected', category.value)
}

</script>
<style lang="less" scoped>
.dialog-footer button:first-child {
  margin-right: 10px;
}
.dialog-box {
  width: 100%;
  height: 100%;
  .title-1 {
    font-size: 16px;
    color: #666;
    margin-bottom: 12px;
    line-height: 1.6;
  }
  .title-2 {
    font-size: 14px;
    color: #666;
    margin-bottom: 12px;
    line-height: 1.6;
  }
  .select-category {
    width: 300px;
  }
  .list-box {
    width: 100%;

    .list-title,
    .list-content {
      width: 100%;
      display: flex;
      font-size: 16px;

      span {
        flex: 3;
        &:nth-of-type(n + 2) {
          padding-left: 30px;
        }
        &:nth-of-type(2) {
          flex: 2;

          padding-left: 20px;
        }
      }
    }
    .list-title {
      height: 25px;
      line-height: 25px;
      color: #333;
    }
    .list-content {
      height: 21px;
      line-height: 21px;

      color: #666;
    }
  }
}
.dialog-body .el-dialog__body {
  padding: 10px 20px 30px !important;
}
</style>
