<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: lijiangdong
 * @LastEditTime: 2024-02-08 11:27:56
 * @FilePath: \srwasu-cbec-web\src\views\B2B\campaign\createCampaign\components\keyWordDrawer.vue
 * @Descripttion: 
-->
<template>
  <el-drawer v-model="visiableDrawer" :close-on-click-modal="false" size="70%">
    <div class="content-view">
      <div class="header">关键词工具</div>
      <main class="key-word-view">
        <div class="tabs-left">
          <header class="find-header">
            <el-input v-model="tabName" placeholder="请输入关键词以搜索相关词" />
            <span style="padding-left: 15px"></span>
            <el-button round @click="addTabs">查询</el-button>
          </header>
          <div class="tips">如何选择添加关键词</div>
          <div class="tabs">
            <el-tabs v-model="activeName" class="demo-tabs" type="card">
              <el-tab-pane label="系统推荐" name="0">
                <sell-tab :list="keywordList" @change="getKeywordList" />
              </el-tab-pane>
              <el-tab-pane label="按分组" name="1">
                <group-tab />
              </el-tab-pane>
              <el-tab-pane :label="`搜索结果: ${tabName}`" name="2" v-if="showTab" />
            </el-tabs>
          </div>
        </div>
        <div class="tabs-right">
          <header class="title">加词清单({{ keywordList?.length }}/200)</header>
          <div class="tip">计划创建后, 您可以到计划详 情页调整出价</div>
          <div class="areatext">
            <div class="areatext-left">
              <el-input ref="areaReadonlyRef" v-model="textAreaNumValue" type="textarea" resize="none" readonly size="small" input-style="height:300px;" />
            </div>
            <div class="areatext-right">
              <el-input @keydown.enter="handleKeyCode" @input="areaValueChange" ref="textAreaValueRef" v-model="textAreaValue" readonly type="textarea" resize="none" input-style="height:300px;" />
            </div>
          </div>
          <div class="radio-select">
            <el-radio-group size="small" v-model="promoteType">
              <div class="radio-select-item">
                <el-radio label="1">使用建议出价(大概率进入主题搜索列表)</el-radio>
              </div>
              <div class="radio-select-item">
                <el-radio label="2">按同行平均价+￥</el-radio>
                <el-input value="" disabled style="width: 48px" />
              </div>
              <div class="radio-select-item">
                <el-radio label="3">按市场底价+￥</el-radio>
                <el-input value="" disabled style="width: 48px" />
              </div>
            </el-radio-group>
          </div>
        </div>
      </main>

      <div class="footer">
        <el-button type="primary" size="large" round @click="confirm"> 确定 </el-button>
        <el-button type="default" size="large" round @click="close"> 取消 </el-button>
      </div>
    </div>
  </el-drawer>
</template>

<script lang="ts" setup>
import groupTab from './groupTab.vue'
import sellTab from './sellTab.vue'

const keywordList = ref<string[]>([])
const promoteType = ref<string>('1')

const emits = defineEmits(['update:drawer', 'select'])
const props = defineProps({
  drawer: {
    type: Boolean,
    default: false
  },
  list: {
    type: Array,
    default: () => []
  }
})

watch(() => props.list, (val) => {
  keywordList.value = val
})

const textAreaValue = ref<string>()
const textAreaNumValue = ref<string>()
const textAreaValueRef = ref<HTMLTextAreaElement>()
const areaReadonlyRef = ref<HTMLTextAreaElement>()
const activeName = ref<string>('0')
const visiableDrawer = computed({
  set: (val) => {
    emits('update:drawer', val)
  },
  get: () => props.drawer
})
const areaValueChange = (event) => {
  handleKeyCode(event)
}
const handleKeyCode = (event) => {
  if (event.key === 'Backspace' || event.key === 'Delete') {
    const lines = textAreaValue.value ? textAreaValue.value.split('\n') : [];
    if (lines.length > 0) {
      lines.pop(); // 删除最后一行
      textAreaValue.value = lines.join('\n');
    }
    event.preventDefault(); // 阻止默认的删除行为
  } else {
    const value = textAreaValueRef.value?.value
    if (value) {
      const list = value.split('\n')
      textAreaNumValue.value = ''
      list.forEach((item, index) => {
        textAreaNumValue.value += `${index + 1}\n`
      })
    }
  }

}

const showTab = ref<boolean>(false)
const tabName = ref<string>('')
const addTabs = () => {
  showTab.value = true
}

const getKeywordList = (list: any) => {
  keywordList.value = list
  textAreaValue.value = ''
  textAreaNumValue.value = ''
  list.forEach((item, index) => {
    textAreaValue.value += item.keyword + '\n'
    textAreaNumValue.value += `${index + 1}\n`
  })
}
const confirm = () => {
  emits('select', keywordList.value)
  visiableDrawer.value = false
}
const close = () => {
  visiableDrawer.value = false
}
</script>

<style lang="less">
div {
  box-sizing: border-box;
}

.el-drawer {
  background: #f2f2f2;
}

.content-view {
  width: 100%;
  background: #f2f2f2;

  .header {
    font-size: 24px;
    font-weight: 700;
    margin-bottom: 10px;
  }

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
      }

      .tips {
        color: #666;
      }
    }

    .tabs-right {
      width: 25%;
      height: 100%;

      background: #fff;
      display: inline-block;
      font-size: 12px;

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
            padding-left: 6px;
            width: 100%;
            text-align: right;
            color: #999;
            font-weight: 700;
            overflow-y: hidden;
            overflow-x: hidden;
            border: 0;
            background: #c7d0dc;
            line-height: 24px;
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
    padding-top: 30px;
  }
}
</style>
