<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-07 10:52:42
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-18 12:29:38
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <div class="customer-chat-assistant">
    <div class="chat-assistant">
      <section class="top-tips" v-if="close">
        <el-icon color="#ffb700" :size="16" class="m-r-8px">
          <WarningFilled />
        </el-icon>
        <div class="text-wrapper">
          <p class="text1">1.预设自动回复仅会在每隔24小时为每位买家触发一次。</p>
          <p class="text1">2.离线自动回复仅会在每天为每位买家触发一次。</p>
        </div>
        <span class="close">
          <el-icon :size="16" color="#999" @click="close = false">
            <Close />
          </el-icon>
        </span>
      </section>
      <section class="box-item">
        <header class="header-top">
          <div class="title">预设自动回复</div>
          <p class="subtitle">开启后，当买家开始聊天时将发送此自动回复。</p>
        </header>

        <mian class="content">
          <header class="header">
            <span class="label">商店设置</span>
            <el-space :size="10">
              <el-link :icon="Edit" :underline="false" @click="handlerEditer('default')">
                编辑
              </el-link>
              <el-switch
                v-model="formData.openFlag"
                :active-value="0"
                :inactive-value="1"
                @change="handlerChange"
              />
            </el-space>
          </header>
          <el-input
            :autosize="{ minRows: 6 }"
            resize="none"
            type="textarea"
            readonly
            v-model="formData.preperyMessage"
            :disabled="formData.openFlag == 1"
          />
        </mian>
      </section>
      <section class="box-item">
        <header class="header-top">
          <div class="title">离线自动回复</div>
          <p class="subtitle">开启此选择后，当买家在您离线后开始聊天时将发送此自动回复。</p>
        </header>

        <mian class="content">
          <header class="header">
            <span class="label">商店设置</span>
            <el-space :size="10">
              <el-link :icon="Edit" :underline="false" @click="handlerEditer('time')">
                编辑
              </el-link>
              <el-switch
                v-model="formData.flag"
                :active-value="0"
                :inactive-value="1"
                @change="handlerChange"
              />
            </el-space>
          </header>
          <el-input
            :autosize="{ minRows: 2 }"
            resize="none"
            type="textarea"
            readonly
            v-model="formData.offlineMessage"
            :disabled="formData.flag == 1"
          />
        </mian>
      </section>
    </div>
  </div>
</template>

<script setup lang="ts">
import { Close, WarningFilled, Edit } from '@element-plus/icons-vue'
import { messagePage, messageUpdate, messageCreate } from '@/api/shopee/chatAssistant/index'

const router = useRouter()

const formData = ref({
  offlineMessage: '',
  openFlag: 0,
  flag: 0,
  preperyMessage: ''
})
const close = ref(true)
const handlerEditer = (type) => {
  let str = formData.value?.id ? `type=${type}&&id=${formData.value?.id}` : `type=${type}`
  if (type == 'default') {
    router.push(`/shopee/customer/chatAssistant/editerDefault?${str}`)
  } else if (type == 'time') {
    router.push(`/shopee/customer/chatAssistant/editerTime?${str}`)
  }
}
const handlerChange = async () => {
  await messageUpdate(formData.value)
  await ElMessage.success('修改成功')
}
const createLoadData =async () => {
  const form = {
      id: '',
      preperyMessage: ``,
      offlineMessage: ``,
      selectDay: '',
      hour: '',
      openFlag: 0,
      flag: 0
    }
   await messageCreate(form)
  const res = await messagePage({ pageNo: 1, pageSize: 1 })
  formData.value = res.list[0]
}
onMounted(async () => {
  const res = await messagePage({ pageNo: 1, pageSize: 1 })
  if (res.list[0]) {
    formData.value = res.list[0]
  } else {
   await createLoadData()
  }
})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.customer-chat-assistant {
  width: 100%;
  min-width: 1280px;

  .chat-assistant {
    position: relative;
    display: flex;
    width: 100%;
    max-width: 1640px;
    min-width: 1026px;
    min-height: calc(100vh - 75px - 72px);
    margin: 0 auto;
    flex-direction: column;

    .top-tips {
      position: relative;
      display: flex;
      height: 64px;
      padding: 12px 12px 12px 16px;
      margin-bottom: 16px;
      font-size: 14px;
      background: #fff6e1;
      border: 1px solid #ffce3d;
      border-radius: 6px;

      .text-wrapper {
        font-size: 14px;
        line-height: 20px;
        color: #666;
      }

      .close {
        position: absolute;
        top: 12px;
        right: 12px;
        width: 16px;
        height: 16px;
        color: #999;
        cursor: pointer;
      }
    }

    .box-item {
      padding: 24px;
      margin-bottom: 16px;
      background-color: #fff;
      border-top: 1px solid #e5e5e5;
      border-radius: 6px;
      box-shadow: 0 1px 4px 0 rgb(0 0 0 / 12%);

      .header-top {
        padding-bottom: 24px;

        > .title {
          font-size: 20px;
          font-weight: 500;
          line-height: 28px;
          color: #333;
        }

        > .subtitle {
          margin-top: 4px;
          font-size: 14px;
          line-height: 20px;
          color: #999;
        }
      }

      .content {
        :deep(.el-textarea.is-disabled .el-textarea__inner) {
          background-color: var(--el-input-bg-color, var(--el-fill-color-blank));
        }

        :deep(.el-textarea__inner:hover) {
          box-shadow: 0 0 0 1px var(--el-input-border-color, var(--el-border-color)) inset;
        }

        :deep(.el-textarea__inner:focus) {
          box-shadow: 0 0 0 1px var(--el-input-border-color, var(--el-border-color)) inset;
        }

        .header {
          display: flex;
          padding: 16px 24px 16px 16px;
          background-color: #f6f6f6;
          border: 1px solid #e5e5e5;
          border-radius: 4px 4px 0 0;
          justify-content: space-between;
          align-items: center;

          .label {
            font-size: 16px;
            font-weight: 500;
            line-height: 24px;
            color: #333;
          }
        }

        .conetnt-text {
          padding: 24px 16px;
          font-size: 14px;
          line-height: 20px;
          word-break: break-all;
          white-space: pre-line;
          border: 1px solid #e5e5e5;
          border-top: none;
          border-radius: 0 0 4px 4px;

          p {
            line-height: 20px;
          }
        }

        .active {
          color: #999;
        }
      }
    }
  }
}
</style>
