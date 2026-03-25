<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-01 17:50:42
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <LayoutHeader :maxHeight="false">
    <div class="chat-detail">
      <div class="chat-detail-left">
        <div class="header">
          <div class="header-left">
            <el-button :icon="ArrowLeft" @click="handlerBack" />
            <span class="flag">
              <el-dropdown>
                <span class="el-dropdown-link">
                  <img
                    style="width: 10px; height: 14px"
                    src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAAWklEQVQImV3LsQ2DUBQDwAPBBsyD+BNkDipmSZUpWICCD6kyRvageBQBKXCSC0t2seY58MLQdmmD0k+P6b3kBopjefriUbqqkaqjfPDE2HZps+Y5IsJ/7newAy+hISWOUCa1AAAAAElFTkSuQmCC"
                  />
                </span>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item>
                      <img
                        style="width: 10px; height: 14px"
                        src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAAWklEQVQImV3LsQ2DUBQDwAPBBsyD+BNkDipmSZUpWICCD6kyRvageBQBKXCSC0t2seY58MLQdmmD0k+P6b3kBopjefriUbqqkaqjfPDE2HZps+Y5IsJ/7newAy+hISWOUCa1AAAAAElFTkSuQmCC"
                      />
                    </el-dropdown-item>
                    <el-dropdown-item>
                      <img
                        style="width: 10px; height: 14px"
                        src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAATElEQVQImU3KsQ1AQACF4Y+wgTn0OjqrqMyiMsXVEhNIjHTFKTi51/1fXuWQsGNFhNq7BSe6EmHEjb5EaDE1X1zYEBAzDuU9ozSnHx/FqgwBXAR5IwAAAABJRU5ErkJggg=="
                      />
                    </el-dropdown-item>
                    <el-dropdown-item>
                      <img
                        style="width: 10px; height: 14px"
                        src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAAWUlEQVQImV3MsQ2DQBQE0XcId0AxpK6AOhw5P2IKIKIKN0ADd2XQh4PvACwBI22w0uwmuQQWvGPqv9DYeWFNY+0gHeafDUPjygPP9igVMz77by4REc65z8EPUpgfK+wMxeMAAAAASUVORK5CYII="
                      />
                    </el-dropdown-item>
                    <el-dropdown-item>
                      <img
                        style="width: 10px; height: 14px"
                        src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAHCAYAAADAp4fuAAAAUElEQVQImV3NMRGDUBRFwf0MOMALdRSgI3LS4AIDKHi4iA+KS5FkMrDdqY4ixVIMSSTR+Xhi21sboRXx98bcuRrw6L9ReGGdkkOR3+A+ujgB+E8iJ6jGLT0AAAAASUVORK5CYII="
                      />
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </span>
            <el-icon size="20px" color="rgb(29 140 208)">
              <Edit />
            </el-icon>
            <span class="title"> I want to buy the product you are selling on Alibaba.com.</span>
          </div>
          <div class="header-right">
            <el-button-group>
              <el-button :icon="ArrowLeft" @click="handlerDelete">删除</el-button>
              <el-button @click="handlerAddLaji">
                添加垃圾询盘
                <el-icon class="el-icon--right"><ArrowRight /></el-icon>
              </el-button>
            </el-button-group>
            <el-select placeholder="分配给" style="width: 95px">
              <el-option label="德古拉" value="1">德古拉</el-option>
            </el-select>
            <el-select placeholder="移动到" style="width: 95px">
              <el-option label="Ungroup" value="1">Ungroup</el-option>
            </el-select>
            <el-button>
              更多
              <el-icon class="el-icon--right"><ArrowDown /></el-icon>
            </el-button>
            <el-button-group>
              <el-button :icon="ArrowDown"  @click="scrollView('bottom')"/>
              <el-button :icon="ArrowUp" @click="scrollView('top')" />
            </el-button-group>
          </div>
        </div>
        <div class="message">
          <div class="content" ref="contentRef" >
            <div ref="contentBoxRef">
              <div
              class="content-item"
              v-for="(item, index) in messageList"
              :key="index"
              :class="{ 'content-right': item.user == 'mine' }"
            >
              <header class="time">{{ item.time }}</header>
              <div class="acater" v-if="item.user == 'other'">
                <div class="accter-img">
              
                </div>
                <div class="accter-right">
                  <span class="text">{{ item.text }}</span>
                  <p class="read">已读</p>
                </div>
              </div>
              <div class="acater" v-else>
                <div class="accter-right">
                  <span class="text">{{ item.text }}</span>
                  <p class="read">已读</p>
                </div>
                <div class="accter-img">
                
                </div>
              </div>
            </div>
            </div>
          </div>
          <div class="inputtext">
            <el-button @click="handlerSend">发送</el-button>
            <el-input
              v-model="message"
              type="textarea"
              :autosize="{ minRows: 6, maxRows: 6 }"
              :rows="6"
            />
          </div>
        </div>
      </div>
      <div class="chat-detail-right">
        <div class="tabs">
          <el-tabs v-model="activeName" class="demo-tabs">
            <el-tab-pane :label="item.text" :name="item.id" v-for="item in tabList" :key="item.id">
              <div class="tab-box">
                <chat-list  :customer="customer"/>
              </div>
            </el-tab-pane>
          </el-tabs>
        </div>
      </div>
    </div>
    <add-price-dialog v-model:visiable="visiable" />
  </LayoutHeader>
</template>

<script setup lang="ts">
import { get, update,del as inquiryDel} from '@/api/B2B/inquiry/index'
import LayoutHeader from '../../components/LayoutHeader.vue'
import addPriceDialog from '../components/addPriceDialog.vue'
import dayjs from 'dayjs'
import chatList from './components/chatList.vue'
import { ArrowLeft, Edit, ArrowRight, ArrowDown, ArrowUp } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const customer = ref({})
const tabList = [
  {
    id: 'customer',
    text: '客户'
  },
  {
    id: 'order',
    text: '订单'
  },
  {
    id: 'file',
    text: '文件'
  },
  {
    id: 'offer',
    text: '物流报价'
  }
]
const contentBoxRef = ref()
const contentRef = ref()
const messageList = ref<Array<{ user: string; text: string }>>([])
const visiable = ref<boolean>(false)
const activeName = ref<string>('customer')
const message = ref<string>('')

const handlerSend =async () => {
  if (message.value) {
    messageList.value.push({ user: 'mine', text: message.value ,time:dayjs().format('YYYY-MM-DD HH:mm:ss')})
    customer.value.sellMessage = JSON.stringify(messageList.value)
    customer.value.flags = 1
    
    await update(customer.value)
    ElMessage({
      type:'success',
      message:'发送成功'
    })
    message.value = ''
  }
  scrollView()
}
const handlerAddLaji = () => {
  visiable.value = true
}
const handlerBack = () => {
  router.go(-1)
}
onMounted(async()=>{
  const res = await get({id:route.query.id})
  customer.value = res
  messageList.value = isJson(customer.value.sellMessage)
  scrollView()
})
function isJson(jsonStr){
  let arr = []
try{
  arr = JSON.parse(jsonStr)
}catch{
  arr =  []
}finally{
  return arr

}
}
const handlerDelete = async () => {

  await inquiryDel({id:route.query.id+''})
  ElNotification({
    title: '成功',
    message: '操作成功',
    type: 'success'
  })
  handlerBack()
}
function scrollView(type = 'bottom'){
  nextTick(()=>{
    const height = contentBoxRef.value.scrollHeight
  if(type == 'bottom'){
    contentRef.value.scrollTop = height
  }else{
    return contentRef.value.scrollTop = 0
  }
 
  })
}
</script>

<style lang="less" scoped>
div {
  box-sizing: border-box;
}
.chat-detail {
  width: 100%;
  height: 100%;
  display: flex;
  // background-color: #f2f3f7;

  padding: 0 40px;
  overflow: hidden;
  .chat-detail-left {
    width: 1390px;
    padding-top: 80px;
    .header {
      position: fixed;
      top: 80px;
      left: 40px;
      width: 1350px;
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 20px 0;
      border-bottom: 1px solid #ccc;
      .header-left {
        display: flex;
        align-items: center;
        .title {
          font-size: 16px;
          display: inline-block;
          width: 400px;
          white-space: nowrap;
          overflow: hidden;
          text-overflow: ellipsis;
          padding-top: 8px;
        }
        .flag {
          margin: 0 8px;
        }
      }
      .header-right {
        display: flex;
        align-items: center;
        padding-right: 100px;
      }
    }
    .message {
      width: 100%;
      padding: 15px 24px 0 21px;
      max-height: 900px;
      height: calc(100vh - 160px);
      overflow: auto;
      padding-bottom: 51px;
      background-color: #f2f3f7;
      .content {
        height: 80%;
        overflow-y: scroll;
        .content-item {
          margin-bottom: 25px;
          .time {
            font-size: 14px;
            color: #333;
            margin-left: 50px;
          }
          .acater {
            display: flex;
            .accter-img {
              width: 40px;
              height: 40px;
              border-radius: 100%;
              background-color: #c0c4cc;
            }
            .accter-right {
              margin-left: 10px;
              .text {
                background: #e6f2fe;
                box-shadow: 0 0 0 0 rgba(0, 0, 0, 0.06);
                width: auto;
                font-size: 14px;
                font-weight: 400;
                color: #333;
                padding: 13px;
                padding-left: 16px;
                margin-top: 6px;
                margin-bottom: 1px;
                display: inline-block;
              }
              .read {
                color: #999;
                font-size: 12px;
                margin: 0;
                padding: 0;
              }
            }
          }
        }
      }
      .content-right {
        .time {
          display: flex;
          justify-content: flex-end;
          margin-right: 50px;
        }
        .acater {
          justify-content: flex-end;
        }
        .accter-right {
          margin-right: 10px;
          .text {
            padding: 13px;
            padding-right: 16px;
          }
          .read {
            margin: 0;
            padding: 0;
            text-align: right;
          }
        }
      }
      .inputtext {
        position: relative;
        height: 20%;
        padding: 20px 0;
        :deep(.el-button) {
          position: absolute;
          right: 20px;
          top: 40px;
          z-index: 99;
          height: 32px;
          font-size: 14px;
          width: 80px;
          color: #fff;
          background-color: #ff7519;
        }
        :deep(.el-textarea__inner) {
          padding-right: 100px;
        }
      }
    }
  }
  .chat-detail-right {
    width: 24%;
    height: calc(100% - 130px);
    .tab-box {
      height: calc(100vh - 125px);
      overflow-y: scroll;
    }
  }
}
</style>
