<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-18 17:05:17
 * @FilePath: updateModel.vue
 * @Descripttion: 
-->

<template>
  <div class="update-model-box">
    <div class="update-model">
      <header class="title">管理公司信息</header>
      <section class="update-model-conetnt">
        <el-form-item
          label="经营模式"
          label-width="150px"
          required
          :error="(setValue.length == 0 && '经营模式最多选择3项') || ''"
        >
          <el-checkbox-group v-model="setValue" :min="1" :max="3">
            <el-checkbox v-for="city in list" :key="city.id" :label="city.id">{{
              city.text
            }}</el-checkbox>
          </el-checkbox-group>
          <p class="tip">最多选择3项经营模式</p>
        </el-form-item>
      </section>
      <el-divider />
      <el-button @click="handlerNext">下一步</el-button>
    </div>
  </div>
</template>

<script lang="ts" setup name="updateModel">
const props = withDefaults(
  defineProps<{
    list: { id: string; text: string }[]
    value:string[]
  }>(),
  {
    list: () => [],
    value:()=> []
  }
)

const emits = defineEmits(['update:view', 'update:value'])
const  setValue = computed({
  set:(val)=>{
    emits('update:value', val)
  },
  get:()=> {
   let str:string[] = props.value
   return str
  }
})

const handlerNext = () => {
  emits('update:view', 'companyManageEditer')
  
}
</script>

<style scoped lang="less">
.update-model-box {
  width: 100%;
  box-sizing: border-box;

  padding: 0 40px;
  .update-model {
    width: 60%;
    box-sizing: border-box;
    padding: 25px 30px;
    .title {
      color: #333;
      font-size: 24px;
    }
    .tip {
      width: 100%;
      font-size: 12px;
      color: #999;
      margin: 0;
      padding: 0;
    }
    .update-model-conetnt {
      :deep(.el-checkbox) {
        width: 100%;
      }
    }
  }
}
</style>
