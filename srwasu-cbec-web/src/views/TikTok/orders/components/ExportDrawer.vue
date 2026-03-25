<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-05-09 12:01:28
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-09 16:38:28
 * @FilePath: ExportDrawer.vue
 * @Descripttion: 
-->
<template>
  <el-drawer v-model="drawerVisible" size="406px">
    <template #header>
      <h4 class="export-drawer">Export Orders</h4>
    </template>
    <div class="drawer-box">
      <div class="theme-m4b-notice">
        <div class="info-icon">
          <el-icon>
            <img :src="info" />
          </el-icon>
        </div>
        <div class="content-text">
          <div class="text" :class="{ hidden: !show }">
            A maximum of 200,000 orders can be exported in one go. It's recommended that you filter
            orders in the order management page first before exporting.
          </div>
          <div class="show-btn">
            <span class="btn" @click="handlerShow">
              <el-space>
                <span>{{ show ? 'Show less' : 'Show more' }}</span>
                <el-icon>
                  <ArrowUp v-if="show" />
                  <ArrowDown v-else />
                </el-icon>
              </el-space>
            </span>
          </div>
        </div>
      </div>
      <el-form label-position="top" label-width="auto" :model="formData">
        <el-form-item label="Export orders range">
          <el-radio-group v-model="formData.orderRange">
            <el-radio v-for="item in rangeList" :key="item.value" :label="item.value">
              {{ item.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="Export Format">
          <el-radio-group v-model="formData.format">
            <el-radio v-for="item in formatList" :key="item" :label="item">
              {{ item }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="">
          <div class="export-btn">
            <el-button color="#009995" @click="handlerExport">Export</el-button>
          </div>
        </el-form-item>
        <el-form-item label="">
          <template #label>
            <span class="label">Export History</span>
            <div class="sub-label"> Files exported within the last 7 days </div>
          </template>
          <div class="export-table">
            <img
              src="data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgdmlld0JveD0iMCAwIDIwMCAyMDAiIGZpbGw9Im5vbmUiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyI+CjxnIGNsaXAtcGF0aD0idXJsKCNjbGlwMF8xXzkyMikiPgo8cGF0aCBkPSJNMTU4LjgzMSA4NS44MTU2QzE1OC44MzEgOTkuMDcwNCAxNDguMDg2IDEwOS44MTYgMTM0LjgzMSAxMDkuODE2QzEyMS41NzYgMTA5LjgxNiAxMTAuODMxIDk5LjA3MDQgMTEwLjgzMSA4NS44MTU2QzExMC44MzEgNzIuNTYwOCAxMjEuNTc2IDYxLjgxNTYgMTM0LjgzMSA2MS44MTU2QzE0OC4wODYgNjEuODE1NiAxNTguODMxIDcyLjU2MDggMTU4LjgzMSA4NS44MTU2WiIgZmlsbD0iI0Q5RDlEOSIgZmlsbC1vcGFjaXR5PSIwLjIiLz4KPHBhdGggZD0iTTEzOC45MTkgMTM5LjMwM0MxMzguOTE5IDE0My43NTggMTQyLjUzMSAxNDcuMzY5IDE0Ni45ODYgMTQ3LjM2OUMxNTEuNDQxIDE0Ny4zNjkgMTU1LjA1MiAxNDMuNzU4IDE1NS4wNTIgMTM5LjMwM0MxNTUuMDUyIDEzNC44NDggMTUxLjQ0MSAxMzEuMjM2IDE0Ni45ODYgMTMxLjIzNkMxNDIuNTMxIDEzMS4yMzYgMTM4LjkxOSAxMzQuODQ4IDEzOC45MTkgMTM5LjMwM1oiIGZpbGw9IiMyNUY0RUUiLz4KPHBhdGggZD0iTTU1LjU4MTQgNDIuMjM2NUM1NS41ODE0IDQzLjk1OCA1Ni45NzcgNDUuMzUzNiA1OC42OTg2IDQ1LjM1MzZDNjAuNDIwMSA0NS4zNTM2IDYxLjgxNTcgNDMuOTU4IDYxLjgxNTcgNDIuMjM2NUM2MS44MTU3IDQwLjUxNDkgNjAuNDIwMSAzOS4xMTkzIDU4LjY5ODYgMzkuMTE5M0M1Ni45NzcgMzkuMTE5MyA1NS41ODE0IDQwLjUxNDkgNTUuNTgxNCA0Mi4yMzY1WiIgZmlsbD0iI0ZGNjY3MyIvPgo8cGF0aCBmaWxsLXJ1bGU9ImV2ZW5vZGQiIGNsaXAtcnVsZT0iZXZlbm9kZCIgZD0iTTgwLjA0MjkgNDcuNjUwM0M4MC4wNDI5IDQwLjI3NzYgODYuMDE5NyAzNC4xMTg1IDkzLjM5MjQgMzQuMTE4NUMxMDAuNzY1IDM0LjExODUgMTA2Ljc0MiA0MC4yNzc2IDEwNi43NDIgNDcuNjUwM0gxMjEuMTI2VjYxLjgxNTZINjUuNjRWNDcuNjUwM0g4MC4wNDI5Wk05My40NzMyIDQ2LjE3MThDOTYuMDg2NCA0Ni4xNzE4IDk4LjIwNDkgNDQuMDUzMyA5OC4yMDQ5IDQxLjQ0MDFDOTguMjA0OSAzOC44MjY4IDk2LjA4NjQgMzYuNzA4NCA5My40NzMyIDM2LjcwODRDOTAuODYgMzYuNzA4NCA4OC43NDE1IDM4LjgyNjggODguNzQxNSA0MS40NDAxQzg4Ljc0MTUgNDQuMDUzMyA5MC44NiA0Ni4xNzE4IDkzLjQ3MzIgNDYuMTcxOFoiIGZpbGw9IiNGRjk0OUIiLz4KPHBhdGggZD0iTTk5LjQ3MjkgOTYuNDk1NUM5OS40NzI5IDEwMS43MjIgOTUuMjM2IDEwNS45NTkgOTAuMDA5NiAxMDUuOTU5Qzg0Ljc4MzEgMTA1Ljk1OSA4MC41NDYyIDEwMS43MjIgODAuNTQ2MiA5Ni40OTU1QzgwLjU0NjIgOTEuMjY5IDg0Ljc4MzEgODcuMDMyMSA5MC4wMDk2IDg3LjAzMjFDOTUuMjM2IDg3LjAzMjEgOTkuNDcyOSA5MS4yNjkgOTkuNDcyOSA5Ni40OTU1WiIgZmlsbD0iI0ZGOTQ5QiIvPgo8cGF0aCBkPSJNMTMwLjU5IDk2LjQ5NTVDMTMwLjU5IDEwMS43MjIgMTI2LjM1MyAxMDUuOTU5IDEyMS4xMjcgMTA1Ljk1OUMxMTUuOSAxMDUuOTU5IDExMS42NjMgMTAxLjcyMiAxMTEuNjYzIDk2LjQ5NTVDMTExLjY2MyA5MS4yNjkgMTE1LjkgODcuMDMyMSAxMjEuMTI3IDg3LjAzMjFDMTI2LjM1MyA4Ny4wMzIxIDEzMC41OSA5MS4yNjkgMTMwLjU5IDk2LjQ5NTVaIiBmaWxsPSIjRkY5NDlCIi8+CjxwYXRoIGQ9Ik0xNTkuOTk2IDk2LjQ5NTVDMTU5Ljk5NiAxMDEuNzIyIDE1NS43NTkgMTA1Ljk1OSAxNTAuNTMzIDEwNS45NTlDMTQ1LjMwNyAxMDUuOTU5IDE0MS4wNyAxMDEuNzIyIDE0MS4wNyA5Ni40OTU1QzE0MS4wNyA5MS4yNjkgMTQ1LjMwNyA4Ny4wMzIxIDE1MC41MzMgODcuMDMyMUMxNTUuNzU5IDg3LjAzMjEgMTU5Ljk5NiA5MS4yNjkgMTU5Ljk5NiA5Ni40OTU1WiIgZmlsbD0iI0ZGOTQ5QiIvPgo8cGF0aCBmaWxsLXJ1bGU9ImV2ZW5vZGQiIGNsaXAtcnVsZT0iZXZlbm9kZCIgZD0iTTU5LjczOTggNjEuODgxNUw1NC4xMDcyIDE0Ny45MjVIMTIwLjI5TDEyNS45MjIgNjEuODgxNUg1OS43Mzk4Wk01NS4zMDc3IDQ3LjY4NjRDNTAuMzIxMiA0Ny42ODY0IDQ2LjE5MDMgNTEuNTU1OCA0NS44NjQ1IDU2LjUzMTZMMzkuNjEyNCAxNTIuMDM4QzM5LjI1NTEgMTU3LjQ5NiA0My41ODU5IDE2Mi4xMiA0OS4wNTU2IDE2Mi4xMkgxMjQuNzIyQzEyOS43MDggMTYyLjEyIDEzMy44MzkgMTU4LjI1IDEzNC4xNjUgMTUzLjI3NUwxNDAuNDE3IDU3Ljc2OEMxNDAuNzc0IDUyLjMwOTkgMTM2LjQ0NCA0Ny42ODY0IDEzMC45NzQgNDcuNjg2NEg1NS4zMDc3WiIgZmlsbD0iIzVDRDZEMiIvPgo8cGF0aCBmaWxsLXJ1bGU9ImV2ZW5vZGQiIGNsaXAtcnVsZT0iZXZlbm9kZCIgZD0iTTExNC43NjQgMTE5LjU5TDY1LjIzMzggMTE5LjU5Mkw2NS4yMzM2IDExNC44NjFMMTE0Ljc2NCAxMTQuODU5TDExNC43NjQgMTE5LjU5WiIgZmlsbD0iI0ZGRUZDNyIvPgo8cGF0aCBmaWxsLXJ1bGU9ImV2ZW5vZGQiIGNsaXAtcnVsZT0iZXZlbm9kZCIgZD0iTTkzLjI1NDIgMTI5LjNMNjUuMjMzOCAxMjkuMzAxTDY1LjIzMzYgMTI0LjU3TDkzLjI1NCAxMjQuNTY5TDkzLjI1NDIgMTI5LjNaIiBmaWxsPSIjRkZFRkM3Ii8+CjxwYXRoIGZpbGwtcnVsZT0iZXZlbm9kZCIgY2xpcC1ydWxlPSJldmVub2RkIiBkPSJNMTIzLjA1IDEwNS43NjJMMTI0LjI0MSA4Ny41NTk0QzEyNy45MzQgODguODQ5NSAxMzAuNTgyIDkyLjM2MzIgMTMwLjU4MiA5Ni40OTU1QzEzMC41ODIgMTAxLjA2IDEyNy4zNSAxMDQuODcgMTIzLjA1IDEwNS43NjJaIiBmaWxsPSIjMjIzRTcwIi8+CjxwYXRoIGZpbGwtcnVsZT0iZXZlbm9kZCIgY2xpcC1ydWxlPSJldmVub2RkIiBkPSJNMTE0LjExNiA0Ny42ODY0QzExOC4wNjMgNDguNTgxOSAxMjEuMDA5IDUyLjExMTQgMTIxLjAwOSA1Ni4zMjkxVjYxLjgxNDRINjUuNTIyOFY1Ni4zMzkxQzY1LjUyMjggNTIuMTE2MyA2OC40NzI5IDQ4LjU4MjUgNzIuNDI0NSA0Ny42ODY0SDExNC4xMTZaIiBmaWxsPSIjMjIzRTcwIi8+CjwvZz4KPGRlZnM+CjxjbGlwUGF0aCBpZD0iY2xpcDBfMV85MjIiPgo8cmVjdCB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgZmlsbD0id2hpdGUiLz4KPC9jbGlwUGF0aD4KPC9kZWZzPgo8L3N2Zz4K"
              alt="list_empty"
              style="width: 200px; height: 200px"
            />
            <p class="text-no">There is no export history for 7 days</p>
          </div>
        </el-form-item>
      </el-form>
    </div>
    <template #footer>
      <div class="footer">
        <el-button @click="drawerVisible = false">Close</el-button>
      </div>
    </template>
  </el-drawer>
</template>

<script setup lang="ts">
import info from '@/assets/svgs/info.svg'
import { reqOrders, exportExcel } from '@/api/tiktok/orders'
import { ArrowUp, ArrowDown } from '@element-plus/icons-vue'
import download from '@/utils/download'
const emit = defineEmits(['update:visiable', 'save'])
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  },
  status: {
    type: String,
    default: ''
  }
})
const rangeList = ref([])
const formatList = ['CVS', 'Excel']
const show = ref(false)
const formData = reactive({
  orderRange: '0',
  format: 'CVS'
})

const drawerVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => props.visiable
})

const handlerShow = () => {
  show.value = !show.value
}
// 导出
const handlerExport = async() => {
  let obj = { pageSize: 100, pageNo: 1, status: '' }
  if (formData.orderRange == '0') {
    delete obj.status
  } else if (formData.orderRange == '1') {
    obj.status = '0'
  } else if (formData.orderRange == '2') {
    if (props.status) {
      obj.status = props.status
    } else {
      delete obj.status
    }
  }
  console.log(obj,'导出')
 const data = await exportExcel(obj)
 if(formData.format == 'CVS'){
  download.excel(data, 'TikTok Order.csv')

 }else if(formData.format == 'Excel'){
  download.excel(data, 'TikTok Order.xlsx')
 }
 await ElMessage.success('导出成功')
}
onMounted(async () => {
  const all = await reqOrders({ pageNo: 1, pageSize: 1 })
  const shipment = await reqOrders({ pageNo: 1, pageSize: 1, status: '0' })

  rangeList.value = [
    {
      value: '0',
      label: `Filtered order (${all.total} orders)`
    },
    {
      value: '1',
      label: `All orders awaiting shipping (${shipment.total} order)`
    },
    {
      value: '2',
      label: 'All orders under current tab'
    }
  ]
})
</script>

<style lang="scss" scoped>
$color-text-1: #000000eb;
$color-text-2: #000000a6;
$color-text-3: #0000008c;
$bg-color-1: #009995;
$border-color-1: #00000024;

* {
  box-sizing: border-box;
}

p {
  margin: 0;
}

:deep(.el-drawer__header) {
  margin-bottom: 0;
}

.export-drawer {
  display: -webkit-box;
  width: 100%;
  padding-right: 28px;
  margin: 0;
  overflow: hidden;
  font-size: 20px;
  font-weight: 500;
  line-height: 36px;
  color: $color-text-1;
  text-overflow: ellipsis;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
}

.footer {
  display: flex;
  justify-content: flex-end;
  align-items: center;

  :deep(.el-button) {
    position: relative;
    display: inline-flex;
    display: inline-block;
    height: 44px;
    margin-left: 12px;
    font-size: 14px;
    font-weight: 500;
    line-height: 1.5715;
    color: rgb(0 0 0 / 92%);
    white-space: nowrap;
    vertical-align: middle;
    cursor: pointer;
    background-color: rgb(0 0 0 / 5%);
    border: 1px solid transparent;
    border-radius: 4px;
    outline: none;
    box-sizing: border-box;
    transition: all 0.1s linear;
    user-select: none;
    align-items: center;
    justify-content: center;
    outline-color: rgb(0 0 0 / 65%);
  }
}

.drawer-box {
  :deep(.el-radio__input.is-checked .el-radio__inner) {
    background: $bg-color-1;
    border-color: $bg-color-1;
  }

  :deep(.el-radio__input.is-checked + .el-radio__label) {
    color: $color-text-1;
  }

  :deep(.el-form-item__label) {
    font-size: 14px;
    font-weight: 500;
    color: $color-text-1;

    .sub-label {
      font-size: 12px;
      line-height: 18px;
      color: $color-text-3;
    }
  }

  .export-btn {
    display: flex;
    width: 100%;
    justify-content: flex-end;
  }

  .theme-m4b-notice {
    position: relative;
    display: flex;
    padding: 8px 20px;
    margin-bottom: 16px;
    background: #fff;
    border-radius: 8px;
    box-shadow: 0 4px 12px rgb(0 0 0 / 12%);

    &::before {
      position: absolute;
      top: 0;
      left: 0;
      display: block;
      width: 4px;
      height: 100%;
      background: #595959;
      border-radius: 10px 0 0 10px;
      content: '';
    }

    .content-text {
      .text {
        font-size: 14px;
        color: $color-text-1;
      }

      .hidden {
        display: -webkit-box;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: normal;
        -webkit-box-orient: vertical;
        -webkit-line-clamp: 3;
      }

      .show-btn {
        display: flex;
        margin-top: 10px;
        font-size: 12px;
        font-weight: 500;
        color: $color-text-2;
        align-items: center;
        justify-content: center;

        .btn {
          display: flex;
          height: 24px;
          padding: 0 7px;
          white-space: nowrap;
          cursor: pointer;
          border-radius: 4px;
          transition: all 0.1s linear;
          user-select: none;
          align-items: center;

          &:hover {
            color: rgb(0 0 0 / 55%);
            background-color: rgb(0 0 0 / 8%);
            border-color: transparent;
          }
        }
      }
    }
  }

  .export-table {
    display: flex;
    width: 100%;
    flex-direction: column;
    align-items: center;

    .text-no {
      margin-top: 8px;
      font-size: 14px;
      color: $color-text-3;
    }
  }
}
</style>
