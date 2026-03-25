<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-08 17:15:49
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-15 10:32:18
 * @FilePath: editer.vue
 * @Descripttion: 
-->

<template>
  <div class="customer-chat-editer">
    <div class="content">
      <header class="header">
        {{ route.query.type == 'default' ? '编辑商店默认自动回复' : '编辑商店下班时间自动回复' }}
      </header>
      <el-form :model="form" label-width="160px">
        <el-form-item label="自动回复讯息">
          <el-input
            v-model="form[labelCom()]"
            maxlength="50"
            placeholder="您可以输入您希望让买家知道的讯息，如：问候语、商店政策、促销活动或任何其他信息，字数限制不超过50个字。"
            show-word-limit
            type="textarea"
            :autosize="{ minRows: 5 }"
          />
        </el-form-item>
        <el-form-item label="工作时间" v-if="route.query.type == 'time'">
          <time-picker v-model:select-data="form.selectDay" v-model:checkbox-data="timeVal" />
        </el-form-item>
      </el-form>
    </div>
    <el-affix position="bottom" :offset="0" @change="changeAffix">
      <footer :class="['submit-btn', affix ? 'sunmit-shadow' : '']">
        <span>
          <el-button @click="router.go(-1)">取消</el-button>
          <el-button color="#ee4d2d" @click="handlerSubmit" :disabled="!form[labelCom()]"
            >存储</el-button
          >
        </span>
      </footer>
    </el-affix>
  </div>
</template>

<script setup lang="ts">
import { messageGet, messageCreate, messageUpdate } from '@/api/shopee/chatAssistant/index'
import timePicker from '../components/timePicker.vue'
const router = useRouter()
const route = useRoute()
const affix = ref(false)
const timeVal = ref([])
const form = reactive({
  id: '',
  preperyMessage: '',
  offlineMessage: '',
  selectDay: '',
  hour: '',
  openFlag: 0,
  flag: 0
})
// computed

const labelCom = computed(() => {
  return () => {
    return route.query.type == 'default' ? 'preperyMessage' : 'offlineMessage'
  }
})

const handlerSubmit = async () => {
  form.hour = JSON.stringify(timeVal.value)
  // 修改
  if (route.query?.id) {
    await messageUpdate(form)
    await ElMessage.success('修改成功')
  } else {
    // 创建
    await messageCreate(form)
    await ElMessage.success('创建成功')
  }
  router.go(-1)
}
const changeAffix = (flag) => {
  affix.value = flag
}
onMounted(async () => {
  // 修改
  if (route.query?.id) {
    let res = await messageGet({ id: route.query?.id })
    for (let key in form) {
      if (key == 'hour') {
        timeVal.value = res[key] ? JSON.parse(res[key]) : []
      }
      form[key] = res[key]
    }
  }
})
</script>

<style lang="scss" scoped>
.customer-chat-editer {
  display: flex;
  width: 1264px;
  min-height: calc(100vh - 75px - 72px);
  margin: 0 auto;
  flex-direction: column;

  .content {
    padding: 24px;
    margin-bottom: 16px;
    background: #fff;
    border-radius: 6px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 12%);

    .header {
      margin-bottom: 24px;
      font-size: 20px;
      font-weight: 500;
      line-height: 28px;
      color: #333;
    }
  }

  .submit-btn {
    display: flex;
    justify-content: flex-end;
    padding: 16px 0;
    align-items: center;
  }

  .sunmit-shadow {
    background-color: #fff;
    box-shadow:
      0 0 16px 0 rgb(0 0 0 / 10%),
      0 2px 4px 0 rgb(0 0 0 / 10%);
  }
}
</style>
