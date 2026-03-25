<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-26 12:00:46
 * @FilePath: keyWordDrawer.vue
 * @Descripttion: 
-->
<template>
  <el-drawer v-model="visiableDrawer" :close-on-click-modal="false" size="84%">
    <template #title>
      <div class="header">关键词工具</div>
    </template>
    <div class="content-view">
      <main class="key-word-view">
        <div class="tabs-left">
          <header class="find-header">
            <el-space :size="15" direction="horizontal" alignment="center">
              <el-input v-model="search" style="width: 400px" placeholder="请输入关键词以搜索相关词" />
              <el-button round>查询</el-button>
              <el-button link size="small">如何选择添加关键字</el-button>
            </el-space>
          </header>
          <div class="tabs">
            <el-tabs v-model="activeName" class="demo-tabs" type="card">
              <el-tab-pane label="系统推荐" name="0">
                <sell-tab @submit="sellSubmmit" @submit-all="submitAll"  ref="sellRef"/>
              </el-tab-pane>
              <el-tab-pane label="按分组" name="1">
                <group-tab />
              </el-tab-pane>
            </el-tabs>
          </div>
        </div>
        <div class="tabs-right">
          <header class="title">加词清单(0/200)</header>
          <div class="tip">计划创建后, 您可以到计划详 情页调整出价</div>
          <div class="areatext">
            <div class="areatext-left">
              <el-input
ref="areaReadonlyRef" disabled type="textarea" resize="none" readonly size="small"
                input-style="height:300px;" value="" />
            </div>
            <div class="areatext-right">
              <el-input
@keydown.enter="handleKeyCode" @input="areaValueChange" ref="textAreaValueRef"
                v-model="textAreaValue" type="textarea" resize="none" input-style="height:300px;" />
            </div>
          </div>
          <div class="radio-select">
            <el-radio-group size="small" v-model="radios">
              <div class="radio-select-item">
                <el-radio label="1">使用建议出价(大概率进入主题搜索列表)</el-radio>
              </div>
              <div class="radio-select-item">
                <el-radio label="2">按同行平均价+￥</el-radio>
                <el-input v-model="radioVal1" :disabled="radios != '2'" style="width: 48px" />
              </div>
              <div class="radio-select-item">
                <el-radio label="3">按市场底价+￥</el-radio>
                <el-input v-model="radioVal2" :disabled="radios != '3'" style="width: 48px" />
              </div>
            </el-radio-group>
          </div>
          <div class="footer">
            <el-button @click="handlerSubmit" :disabled="!radios" round> 提交 </el-button>
          </div>
        </div>
      </main>
    </div>
  </el-drawer>
</template>

<script lang="ts" setup>
import groupTab from './groupTab.vue'
import sellTab from './sellTab.vue'
import { create } from '@/api/B2B/campaign/keyword'
const emits = defineEmits(['update:drawer', 'refsh'])
const props = defineProps({
  drawer: {
    type: Boolean,
    default: false
  },
  data:{
    type:Array,
    default:() => []
  }
})
const route = useRoute()
const textAreaValue = ref<string>()
const textAreaValueRef = ref<HTMLTextAreaElement>()
const areaReadonlyRef = ref<HTMLTextAreaElement>()
const sellRef = ref()
const activeName = ref<string>('0')
const search = ref('')
const radios = ref('1')
const radioVal2 = ref('')
const radioVal1 = ref('')

const visiableDrawer = computed({
  set: (val) => {
    emits('update:drawer', val)
  },
  get: () => props.drawer
})
const areaValueChange = () => {
  handleKeyCode()
}
const handleKeyCode = () => {
  let arrText = textAreaValueRef.value.textarea.value.split('\n')
  let newText = arrText.map((itc, index) => index + 1 + '\n')
      areaReadonlyRef.value.textarea.value = newText.join('')
      sellRef.value.setSelected(arrText)
}
const sellSubmmit = (word) => {
  let arr = textAreaValueRef.value.textarea.value.split('\n')
  if(!arr.some(itv => itv == word)){
    textAreaValueRef.value.textarea.value += `${word}\n`
  }
  handleKeyCode()
}
const submitAll = (recordList) => {
  let arr = textAreaValueRef.value.textarea.value.split('\n')
  let filterData = recordList.filter(itc => {
    return !arr.some(itv => itv == itc)
  })
  filterData.map(itc => {
    textAreaValueRef.value.textarea.value += `${itc}\n`
  })
  handleKeyCode()
}
const handlerSubmit = async () => {
  let arr = textAreaValueRef.value.textarea.value.split('\n')

  let obj = arr.map(itc => {
    return { promoteId: route.query.id, keyword: itc, state: 0 }
  })
  
  let Objs = arr.filter(itv => {
    return props.data.some(itb => itb.keyword == itv)
  })
  if(Objs.length > 0){
    return ElMessage({
      type:'error',
      message:`关键词:${Objs.join(',')}已加入,请勿重复添加`
    })
  }
 let newObj = obj.filter(itv => {
    return (!props.data.some(itb => itb.keyword == itv.keyword)) && itv.keyword
  })
  
  await create(newObj)
  ElMessage({
    type: 'success',
    message: '创建成功'
  })
  emits('refsh', true)

  visiableDrawer.value = false

}

</script>

<style lang="less" scoped>
div {
  box-sizing: border-box;
}

.el-drawer {
  background: #fff;

  .header {
    font-size: 24px;
    font-weight: 700;
    margin-bottom: 10px;
    color: #000;
  }
}

.content-view {
  width: 100%;
  background: #fff;

  .key-word-view {
    width: 100%;
    height: 638px;
    display: flex;

    .tabs-left {
      width: 75%;
      height: 100%;
      margin-right: 15px;
      display: inline-block;
      background: #fff;
      padding: 23px 25px;
      font-size: 12px;

      .find-header {
        display: flex;
        padding-bottom: 15px;
      }
    }

    .tabs-right {
      width: 25%;
      height: 100%;

      background: #fff;
      display: inline-block;
      font-size: 12px;
      padding: 20px 10px;
      border: 1px solid #eee;
      border-radius: 5px;

      .title {
        font-size: 12px;
        line-height: 30px;
        height: 30px;
        padding-left: 5px;
      }

      .tip {
        padding-left: 5px;

        color: #999;
      }

      .areatext {
        width: 100%;
        height: 300px;
        display: flex;

        .areatext-left {
          width: 20px;
          height: 100%;

          textarea {
            padding: 10px 4px;
            width: 100%;
            text-align: right;
            color: #999;
            font-weight: 700;
            overflow-y: hidden;
            overflow-x: hidden;
            border: 0;
            background: #c7d0dc;
          }
        }

        .areatext-right {
          width: 83%;
          height: 100%;

          textarea {
            height: 100%;
            font-size: 12px;
            line-height: 24px;
            box-sizing: border-box;
            outline: none;
            resize: none;
          }
        }
      }

      .radio-select {
        padding-left: 5px;

        .radio-select-item {
          width: 100%;
          display: flex;
          align-items: center;
          margin-top: 10px;
        }
      }
    }
  }

  .footer {
    display: flex;
    justify-content: center;
    padding-top: 30px;
  }
}</style>
