<!--
 * @Author: lijiangdong
 * @Date: 2024-01-26 17:56:33
 * @LastEditTime: 2024-03-04 11:38:08
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: languageCategories.vue
 * @Description: 去发布产品-选择语言市场及类目
-->
<template>
  <div class="container">
    <section>
      <div class="header-pulish">
        <!-- 产品发布+蓝色问号图标 -->
        <div class="header-pulish">
          <div class="header-pulish-left">
            <span class="left-font">发布产品</span>
            <span>
              <el-tooltip class="box-item" effect="light" placement="right">
                <template #content>
                  <a style="color: #5584ff; cursor: pointer">如何发布产品？</a>
                </template>
                <el-icon class="quest-icon" color="#5584ff" size="18">
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </span>
          </div>
          <div class="header-pulish-right">
            <el-button type="text" size="small" @click="handlerProduct">前往管理产品</el-button>
          </div>
        </div>
      </div>
    </section>
    <section class="title-tab">
      <div class="nav-item active"> 选择语言市场及类目 </div>
      <div class="nav-item"> 填写产品营销信息 </div>
      <div class="nav-item"> 进入审核 </div>
    </section>

    <div class="form">
      <el-form ref="ruleFormRef" :model="ruleForm" label-width="160px" class="basic-infor-ruleForm" :size="formSize" status-icon label-suffix=":">
        <div class="language-body">
          <span>请选择语言市场 </span>
          <el-select v-model="ruleForm.language" class="m-2" placeholder="">
            <el-option v-for="item in languageList" :key="item" :label="item" :value="item" />
          </el-select>
          <span>请使用中文发品，发布后系统会自动将商品内容翻译成其他语言，并在对应语言市场上显示。</span>
        </div>
        <div class="categories-body">
          <div class="box-title">
            选择产品类目 <span @click="router.push('/b2b/productGroupSort')">类目提报</span> <span class="box-titletext">快速发品</span>
          </div>
          <div class="categories-tabs">
            <el-tabs class="tabs" v-model="activeName" @tab-click="tabsClick">
              <el-tab-pane label="搜索类目" name="1" />
              <el-tab-pane label="您经常使用的类目" name="2" />
            </el-tabs>
            <div class="right-select">
              <span>选择类目显示语言</span>
              <el-select v-model="ruleForm.ategoriesLanguage" class="categories-lang-select" placeholder="" @change="changeLanguage">
                <el-option v-for="item in categorieslangList" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </div>
            <el-input v-model="ruleForm.search" @input="searchInput" class="search-input" placeholder="请输入产品关键词：如Apparel" :suffix-icon="Search" @keyup.enter="getCategory" />
            <div class="cascader-body" v-show="activeName === '1'">
              <el-cascader-panel ref="cascaderRef" style="height: 480px" :options="options" @change="selectCategories" :props="cascaderProps" v-model="ruleForm.categoriesId" />
            </div>
            <div class="cascader-body" v-show="activeName === '2'">
              <el-cascader-panel ref="cascaderRef" style="height: 480px" :options="optionsHistory" @change="selectCategories" :props="cascaderProps" v-model="ruleForm.categoriesId" />
            </div>
            <div class="cascader-bottom" v-show="ruleForm.selectText">
              <span>您当前选择的是：{{ ruleForm.selectText }}</span>
              <el-icon style="margin-left: 5px" color="#a3cf02" size="18">
                <SuccessFilled />
              </el-icon>
            </div>
          </div>
        </div>

        <div class="types-radio-box">
          <span>产品类型</span>
          <el-radio-group v-model="ruleForm.types" :disabled="radioDisabled">
            <div :class="`radio-item ${ruleForm.types == item.value ? 'active' : ''}`" v-for="item in eadioList" :key="item.value">
              <el-radio class="radio" :label="item.value">
                <div class="radio-body flex-center">
                  <span>{{ item.label }}</span>
                </div>
              </el-radio>
              <span>
                <el-tooltip class="box-item" effect="light" placement="top">
                  <template #content>
                    <div style="max-width: 200px; padding: 10px">{{ item.tips }}</div>
                  </template>
                  <img width="16" height="16" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAADwklEQVRYhZ3XW4hWVRQH8J+HcaSyrMmhlx6maWokywkKpPIhhaBIKpPAootdVZDIHjK7GETRJEQhUg+W+FJhl8kiyZeciuylqEmkHMqc6C1tUtAuNl0e1j58h/GcM+frD4d9OWutvfbe67anDQ8Pa4gzcD0WYR56MCv9O4wfMYJhvIdfmwjtaEBzAR7DUnRW0JyevgHcgeN4C0/jm/+rwEw8i5XI0ty/2INPMSp2niswB1ckJTpxC5bhRazD0XYUmIu30Z/GR7ARWzBWtyNxNXfhfnFFq3EVblRyGtnkCcwXO8wXfxm9WN9gcYlmfeJ5Jc31J5nzp1JgLnaKI/1dHOG9GC9Z6ExcjsvQVfJ/HPckGX8II/5A2FSpAqdie2HxxdhWIvi8RPczduMzHMQQzimh34ZrC0oMCfs6QYFB9KX+cuwqEXYJPhfuWOTNsARf4OISvl1JJnEdg5MVuAirUn8z3igRcpLY+Sxh0WvEPfdhbdphlzDeMnfdpmUTq6SryBV4BNNE8Fhbwgy34uzUX4wXcAD7sQE3pX+94t7L8JDwqEzEFpkwpqWJYJPqCLYwtZ/g45L/74vrIdyuDOPCnaU1uzLcgOkiyGyuYCSME76uoTmQ2u4ami1prU5c16G1s6/wUw3jwyIKbqr434NrUv+7GjljSc4AFnWIxEK4VB32pK8M3dghXPl4jZI5dicF5mVavjs6BVMVuoSb5QFmRQNZ+1Lbk2kFhcMVxHXoxLu4MI3XYWsDviOpnVWWC9rB41hQ6A/W0JYi00qTZfG8DjPwQOq/iafa4M096nCGH9Kgv4K4Cr1a17exjrAEc1I7lmn59YIK4irMKPRLi40a5GuNZPgwDQaUZ7MqTBT6f7XB1ytyD3yUiQLyeJq4uw1B+0SxshnftsG3IrV/YnsmYn+e/VZjdkNBE6JYuQ//NOTpFjUmvI4juRs+g79Fqt3QUBjhRe248nM4La21IRdAFIt5+LxTVLRTYZGohA7iygb0t+O21N8oXVtR+0e1qtatqlNqjjUidnRpxYMqXC3sBfamtUxW4JgonQ+J9LyjoHEZvqzoT8ZyYejTk+wlouYE00qeZpeK6jU3xlfxoChCi8jrQHjHiYZ4Fp7HzWl8SJzqSJGoTAGi8h3SSjLH8JI4xqkyXb/wjpU4Jc3tFYXP/snEVQoQReiT4n6LL6hRUYqP4pc0Nxvni3dCMaRPiFN4QuHYmyqQo0+k2WU4eSrihN/wmnhbfl9H2ESBHDPFA2OhCNvnaiWjo2mhPeJ5vkPD/PAfBITQwsVgrGcAAAAASUVORK5CYII=" />
                </el-tooltip>
              </span>
            </div>
          </el-radio-group>
        </div>
        <div :class="`btn ${ruleForm.types ? 'active' : ''}`" @click="nextPage">
          我已阅读如下规则，现在发布产品
        </div>
      </el-form>
      <div class="rule">
        <div class="text-nav">
          <span>国际站规则</span>
          <span>禁限售商品目录</span>
          <span>禁限售规则和处罚规则</span>
          <span>知识产权规则和处罚规则</span>
        </div>
        <div class="wen-title">
          <span>阿里巴巴国际站规则</span>
        </div>
        <stationRules />
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
const formSize = 'default'
import { Search, QuestionFilled, SuccessFilled } from '@element-plus/icons-vue'
// emit
import { defineEmits, ref, onMounted } from 'vue'
const emit = defineEmits(['nextPage'])
const activeName = ref('1')
import stationRules from './stationRules.vue'
import { get as getProductInfo } from '@/api/B2B/baseinfo/index'


import { get, getRecommendCategory, getIndustry } from '@/api/B2B/inquiry/category'

const radioDisabled = ref<boolean>(true)

const cascaderProps = ref({
  label: 'title',
  value: 'id',
  emitPath: false
})

// ruleForm
interface RuleForm {
  language: string
  ategoriesLanguage: string
  search: string
  types: string
  categoriesId: string
  selectText: string
}

const ruleForm = reactive<RuleForm>({
  language: '全球市场（推荐）',
  ategoriesLanguage: '简体中文',
  search: '',
  types: '',
  categoriesId: '',
  selectText: ''
})

// searchInput
const searchInput = (val: string) => {
  if (val === '') {
    getCategory()
  }
}

const getCategory = async () => {
  try {
    const res = await get({ keywords: ruleForm.search })
    console.log(res)
    options.value = res
    activeName.value = '1'
  } catch (e) {
    console.log(e)
  }
}

// onMounted
onMounted(() => {
  const route = useRoute()
  const queryId = route.query.id
  console.log('queryParam', queryId)

  getCategory()
  getHistoryCategories()

  // 通过Id获取产品信息
  if (queryId) {
    getProduct(Number(queryId))
  }
})

const getHistoryCategories = async () => {
  try {
    const res = await getRecommendCategory()
    // 将res循环,并且将其id转化为逗号隔开的字符串
    let ids = ''
    res.forEach((item: any) => {
      ids += item.id + ','
    })
    ids = ids.substring(0, ids.length - 1)

    const list = await getIndustry({ id: ids })
    console.log('经常使用的类目: ', list)
    optionsHistory.value = list
  } catch (e) {
    console.log(e)
  }
}

// 点击tabs
const tabsClick = (tab: any) => {
  console.log(tab.index)
  // 清除选中值
  ruleForm.categoriesId = ''
  // 清除选中的产品类型
  ruleForm.types = ''

  if (tab.index === '1') {
    // 读取经常使用的类目

  }
}

// 选择分类
const cascaderRef = ref<any>(null);
const selectCategories = (val: any) => {
  // val为数组,将其转化为逗号隔开的字符串
  // val = val.join(',')
  // ruleForm.categoriesId = val;
  // if (cascaderRef.value) {
  const label = cascaderRef.value.getCheckedNodes(0);
  console.log(label)
  //   ruleForm.selectText = label.join('>>')
  // }
  radioDisabled.value = false;
}

// changeLanguage
const changeLanguage = (val: any) => {
  if (val === 'English') {
    cascaderProps.value.label = 'englishName'
  } else {
    cascaderProps.value.label = 'title'
  }
  // 清除cascader选择的值
  cascaderRef.value.clearCheckedNodes(0);
  ruleForm.selectText = ''
}

// 定义options
const options = ref<Array<any>>([])
const optionsHistory = ref<Array<any>>([])


const eadioList = ref<Array<{ label: string; value: string; active: Boolean; tips: string }>>([
  {
    value: 'Ready to Ship',
    label: 'Ready to Ship',
    active: true,
    tips: 'Ready to Ship · 需要支持买家直接下单 · 核心国家有明确的运费 · 最小起订量交期小于15天等要求 支持在产品管理和产品运营工作台中直接筛选'
  },
  {
    value: 'Customization',
    label: 'Customization',
    active: false,
    tips: 'Customization · 指不支持买家直接下单 · 发品形式和要求与原“非直接下单品一致” · 支持在产品管理和产品运营工作台中直接筛选'
  }
])

const categorieslangList = ref<Array<{ label: string; value: string }>>([
  {
    value: '简体中文',
    label: '简体中文'
  },
  {
    value: 'English',
    label: 'English'
  }
])

const languageList = ref<Array<string>>([
  '全球市场（推荐）',
  '西语市场',
  '日语市场',
  '法语市场',
  '葡语市场',
  '俄语市场',
  '德语市场',
  '意大利语市场',
  '阿语市场',
  '土耳其语市场',
  '韩语市场',
  '越南语市场'
])

const router = useRouter()

const getProduct = async (queryId: number) => {
  const res = await getProductInfo({ id: queryId })

  ruleForm.categoriesId = String(res.productCategoryId)
}

// 去发布产品
const handlerProduct = () => {
  router.push('/b2b/productManage')
}

// 下一步通知父组件
const nextPage = () => {
  if (ruleForm.types) {
    // 存储历史记录
    emit('nextPage', false, ruleForm)
  }
}
</script>

<style lang="scss" scoped>
::v-deep(.el-tabs__nav-wrap::after) {
  height: 0;
}

::v-deep(.el-input__wrapper) {
  border-radius: 20px;
}

::v-deep(.el-cascader-menu) {
  background: #fff;
}

::v-deep(.el-cascader-menu__wrap.el-scrollbar__wrap) {
  height: 480px;
}

.container {
  width: 100%;
  min-width: 1080px;
  margin: 0 auto;
  margin-top: 6px;
  box-sizing: border-box;
}

.header-pulish {
  display: flex;
  width: 100%;
  align-items: center;
  justify-content: space-between;

  .header-pulish-left {
    display: flex;
    height: 20px;

    .left-font {
      font-size: 16px;
    }

    .quest-icon {
      margin-top: 2px;
      margin-left: 5px;
    }
  }
}

.title-tab {
  display: flex;
  width: 100%;
  margin-top: 10px;

  .nav-item {
    height: 32px;
    font-size: 16px;
    font-weight: 300;
    line-height: 32px;
    color: #999;
    text-align: center;
    cursor: pointer;

    &:first-child {
      width: 33%;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAAB0ElEQVR4nO3dPYhUZxTH4Wd1AxKsBCEQSGFhkSZFEBGshEAsFD+adCFgmhArOzsLsdFqu6RIqlhoqUUQFMEEsgkh2CykCFi4KQQRFNRqLYYFWdzd2a+ZK/ye8r7nHKb6c89b3JlZXFxckiQ740ecx+vtGLZrO4YkySq+xT18vB3DCqwkO+0I/sLRrQ4qsJJMwke4i++3MqTASjIpH2AOP2PPZgYUWEkm7Ws8wCcbbSywkkzD50b3Wsc20lRgJZmW/fgVF8ZtKLCSTNMsruI6PlyvuMBKMgRf4XccWKuowEoyFJ/hT3y5WkGBlWRI9uEWLmJm5WGBlWRoduMybmDv2wcFVpKhOos/cHD5QYGVZMg+xTxOwEyfl0nyHljCpd6wkrwPnuOf2Wn/iiRZx784hYXesJIM2W0cxgJduicZpiVcwUk8W37YSphkaF7gG9xceVBgJRmS/3AaD9912EqYZCju4JBVwooCK8kwXMNxPF2rqJUwyTS9xDn8Mk5xgZVkWh7hDP4et6GVMMk03De6rxo7rCiwkkzeHL7Ak402thImmZRX+A4/bXZAgZVkEh4b3VfNb2VIK2GSnfab0X3VlsKKAivJzvrB6M9S/9+OYW8AHLs7oNsD7oQAAAAASUVORK5CYII=') no-repeat;
      background-size: 100% 100%;
    }

    &:nth-child(2) {
      position: relative;
      left: -20px;
      z-index: 3;
      width: 33%;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAAC4ElEQVR4nO3dT6ilYxwH8M89cyeTsJBbU2qKhWTBgutPsWAQiWJSU6NkNLLAhii7WUjCgqGEYiP5F8oUKfK3zDBko2ZBUxyKdEOMDGPx3DOdezrn3HPe51l+P5v3nPO+76/f6tt5n57neRf6/f7teBwbRUS09QzuxN8tivXwFLbi5xYFIyKG7ML7OLVFsd7q8SMs48sWRSMihlyEz3FxbaHe0OdDqwVfri0aETFiM97DHTVFeiPf/8R23I//agpHRIzYiD14Hpu6FBgNLDiKB3EdfuvaWUTEBDfjY2yZ98ZxgTWwFxfiYMemIiImOVcZ17psnpumBRZ8gwvwTsemIiImWVKy5e5Zb1gvsGAF1+Dhjk1FREyyiEfwIo5f7+JZAgv+xb24CYc7txYRMd52fIrTp100a2ANvIBL8H3HpiIiJjkH+3HVpAvmDSzKQNmykoYRES2djLeUqVULoye7BBb8pIzuP9u9r4iIsTbgAbyCE4ZPdA0symLGXcrCxiMVdSIixtmGz3DG4IeawBp4Alfilwa1IiKGnYV9uBYW+v1+q8Kn4Q2c3apgRMSqo9jd4h/WwHd4rGG9iIiB3/FVq8BaVCaWZhA+Ilo7qCwTfHOxQbElvIRLG9SKiBi2V5mwvkL9oPv5OCBhFRFtDe8aszL4seYf1m3KXvDH1fUVEbHGH7gFr46e6BJYm/AkdlY2FREx6ltcj6/HnZw3sLbgNZxX2VRExKh3lUXQv066YJ4xrMvxhYRVRLT3KK42JayYLbAWcB/exin1fUVEHPMXduAeZRurqdZ7JDwJz+GG+r4iItY4pGTLgVlvmBZYZ+L11WNEREsf4EZzvsB50iPhNmXBYcIqIlrbgyt0eNv8aGBtwEPKPjQn1vcVEXHMYWU61F34p0uB4UfCJWUj+K31fUVErPGDMl61r6bIILCWlVmlc7/YMCJiHZ8o41U/1hbq4VZ8KGEVEe09rWynXh1W8D8GPWzntPUpSQAAAABJRU5ErkJggg==') no-repeat;
      background-size: 100% 100%;
    }

    &:nth-child(3) {
      position: relative;
      left: -40px;
      z-index: 2;
      width: 34%;
      color: #999;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAAC4ElEQVR4nO3dT6ilYxwH8M89cyeTsJBbU2qKhWTBgutPsWAQiWJSU6NkNLLAhii7WUjCgqGEYiP5F8oUKfK3zDBko2ZBUxyKdEOMDGPx3DOdezrn3HPe51l+P5v3nPO+76/f6tt5n57neRf6/f7teBwbRUS09QzuxN8tivXwFLbi5xYFIyKG7ML7OLVFsd7q8SMs48sWRSMihlyEz3FxbaHe0OdDqwVfri0aETFiM97DHTVFeiPf/8R23I//agpHRIzYiD14Hpu6FBgNLDiKB3EdfuvaWUTEBDfjY2yZ98ZxgTWwFxfiYMemIiImOVcZ17psnpumBRZ8gwvwTsemIiImWVKy5e5Zb1gvsGAF1+Dhjk1FREyyiEfwIo5f7+JZAgv+xb24CYc7txYRMd52fIrTp100a2ANvIBL8H3HpiIiJjkH+3HVpAvmDSzKQNmykoYRES2djLeUqVULoye7BBb8pIzuP9u9r4iIsTbgAbyCE4ZPdA0symLGXcrCxiMVdSIixtmGz3DG4IeawBp4Alfilwa1IiKGnYV9uBYW+v1+q8Kn4Q2c3apgRMSqo9jd4h/WwHd4rGG9iIiB3/FVq8BaVCaWZhA+Ilo7qCwTfHOxQbElvIRLG9SKiBi2V5mwvkL9oPv5OCBhFRFtDe8aszL4seYf1m3KXvDH1fUVEbHGH7gFr46e6BJYm/AkdlY2FREx6ltcj6/HnZw3sLbgNZxX2VRExKh3lUXQv066YJ4xrMvxhYRVRLT3KK42JayYLbAWcB/exin1fUVEHPMXduAeZRurqdZ7JDwJz+GG+r4iItY4pGTLgVlvmBZYZ+L11WNEREsf4EZzvsB50iPhNmXBYcIqIlrbgyt0eNv8aGBtwEPKPjQn1vcVEXHMYWU61F34p0uB4UfCJWUj+K31fUVErPGDMl61r6bIILCWlVmlc7/YMCJiHZ8o41U/1hbq4VZ8KGEVEe09rWynXh1W8D8GPWzntPUpSQAAAABJRU5ErkJggg==') no-repeat;
      background-size: 100% 100%;

      &::after {
        position: absolute;
        right: -22px;
        width: 60px;
        height: 100%;
        background-color: #e6e6e6;
        content: ' ';
      }
    }

    &.active {
      color: #fff;
      background: url('data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAASwAAAAgCAYAAACoyEW6AAABzklEQVR4nO3dP6jVZRzA4efmDUIEIwgEwcHBwcUhJIQmIdIhMV3cRMhFcnJzaYoWne6mg0056CLYIIIimOAtIlwuNAQN4iCIoJFO1+FwIS7ef957z/kJn2c87/t+OdOH877Lmfr4q3/nJcnmuIyzeL0Rwz7YiCFJsoTTuIudGzGsYCXZbAfwO75Y76CClWQcduAOvlvPkIKVZFw+xAx+wkfvMqBgJRm3k7iPXWs9WLCSTMJnRu9aB9dyqGAlmZRPcQvnVnugYCWZpGlcwFVsXWlzwUoyBCfwALuX21SwkgzFPvyGQ0ttKFhJhuQT3MR5TC1eLFhJhmYLfsA1bPv/QsFKMlTH8RB7Fj4oWEmGbC9m8TUFK8nwbccNfF+wkrwPXuDP6Ul/iyRZwV84irl+YSUZsl/wOeboDSvJMM3jRxzB84UPuxImGZqXOIXrixcKVpIh+Rvf4NHbFrsSJhmK29hviVhRsJIMw0UcxrPlNnUlTDJJ/+Fb/LyazQUryaT8g2P4Y7UHuhImmYR7Ru9Vq44VBSvJ+M3gSzxd68GuhEnG5RXO4Mq7DihYScbhsdF71ex6hnQlTLLZfjV6r1pXrChYSTbXJaM/S32yEcPeAPDNNkmNYYd/AAAAAElFTkSuQmCC') no-repeat;
      background-size: 100% 100%;
    }
  }
}

.form-body {
  margin-top: 10px;
}

.language-body {
  display: flex;
  color: #999;
  align-items: center;
}

.categories-body {
  width: 100%;
  padding: 30px;
  margin-top: 10px;
  background: #fff;
  box-sizing: border-box;

  .box-title {
    padding: 20px 0;
    font-size: 14px;
    font-weight: 600;
    color: #333;

    span {
      margin-left: 10px;
      font-weight: 500;
      color: #1047f5;
      cursor: pointer;
    }

    .box-titletext {
      float: right;
    }
  }

  .categories-tabs {
    position: relative;

    .right-select {
      position: absolute;
      top: 0;
      right: 0;
    }

    .categories-lang-select {
      width: 120px;
      margin-left: 10px;
    }
  }

  .search-input {
    width: 300px;
    border-radius: 50%;
  }

  .cascader-body {
    padding: 10px;
    margin-top: 10px;
    background: #dae2ed;
    border: none;
    box-sizing: border-box;
  }

  .cascader-bottom {
    display: flex;
    height: 40px;
    padding-left: 15px;
    font-size: 14px;
    font-weight: 400;
    line-height: 40px;
    color: #333;
    background: #f5f5f5;
    align-items: center;
  }
}

.types-radio-box {
  display: flex;
  width: 100%;
  height: 60px;
  margin-top: 30px;
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 0 0 0 rgb(32 36 68 / 10%);
  align-items: center;
  justify-content: center;

  .radio-item {
    display: flex;
    width: 240px;
    padding: 10px 16px;
    margin-left: 40px;
    border: 1px solid #d1dbe8;
    border-radius: 6px;
    box-sizing: border-box;
    flex-direction: row;
    -ms-flex-pack: justify;
    justify-content: space-between;
    -ms-flex-align: center;
    align-items: center;

    &.active {
      border: 1px solid #ff6e01;

      .radio-body {
        color: #ff6e01;
      }

    }

    .radio {
      width: 100%;
      height: 100%;
    }

    .radio-body {
      display: flex;
      align-items: center;
      justify-content: center;

    }
  }
}

.btn {
  width: 280px;
  height: 26px;
  margin: 0 auto;
  margin-top: 50px;
  font-size: 12px;
  font-weight: 400;
  line-height: 26px;
  color: #fff;
  text-align: center;
  cursor: pointer;
  background: rgb(204 204 204);
  border-radius: 13px;

  &.active {
    background: #ff6e01;
  }
}

.rule {
  width: 100%;
  height: 160px;
  padding: 12px;
  margin-top: 35px;
  margin-bottom: 16px;
  overflow-y: auto;
  border: 1px solid #ddd;
  box-sizing: border-box;

  .text-nav {
    height: 45px;
    line-height: 45px;
    color: #1047f5;
    border-bottom: 1px solid #ccc;

    span {
      padding: 0 4px;
      cursor: pointer;

      &+span {
        border-left: 1px solid #333;
      }
    }
  }

  .wen-title {
    margin: 10px 0 15px;
    font-size: 16px;
    font-weight: 700;
    text-align: center;
  }
}
</style>
