<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-29 17:39:58
 * @FilePath: companyManageEditer.vue
 * @Descripttion: 
-->
<template>
  <div class="company-manage">
    <section class="header-box">
      <header class="header">
        <span class="title">管理公司信息</span>
        <span class="title-tip">
          (以下信息将在店铺企业信息下展示，完善的企业信息可获取买家更多的信任)</span>
      </header>
      <div class="info">
        <span class="info-label">信息完整度:</span>
        <div class="info-progress">
          <el-progress stroke-linecap="butt" :percentage="94" color="#5fb129" :stroke-width="20" />
        </div>
        <el-button size="small">查看线上店铺</el-button>
      </div>
      <el-divider />
      <div class="data-preview">
        <header class="preview-title">
          <span class="sub-title">数据概览</span>
          <span class="title-tip">数据验证, 商家能力的完善表达可有效提升转化</span>
          <el-button type="text" size="small">查看更多</el-button>
        </header>
        <main class="preview-main">
          <div class="grid-item">
            <span>0%</span>
            <span>公司环境</span>
          </div>
          <div class="grid-item">
            <span>75%</span>
            <span>展会信息</span>
          </div>
          <div class="grid-item">
            <span>67%</span>
            <span>客户案例</span>
          </div>
        </main>
      </div>
      <el-divider />
    </section>
    <div class="operate-model">
      <h5 class="operate-label">当前已选经营模式：</h5>
      <span class="operate-value">
        <span v-for="(item, index) in checkboxText" :key="index" style="margin-right: 15px">{{
          item.text
        }}</span>
      </span>
      <el-button size="small" @click="handlerUpdate">修改</el-button>
    </div>
    <div class="tip-box">
      <span class="tip-required">
        <img src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAB4AAAAdCAYAAAC9pNwMAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAAEnQAABJ0Ad5mH3gAAADKSURBVEhL7dEhCoNQHMfxNZMX8AB2y6rNtgPI8Bxrw+AF9AiCQQSDXRCjcWUeQPQGBst3YW8syGTh8YTtfdqDH3z58w7sRIeV0WFldFgZHVbmR8J5DtereGyTEw5DuN8hisDzYJ4hjuF2E4M1OeHTCZIEggAcB4oCzmdoGjFYkxMeR/B9ME0wDLBt6Lrn5R/ICVsWZBlcLuC60PdwPEJZisGanHBVwTS9/3hZoK5hGMRgTU74pW0hTcVjm9zw18a9wrtdrMMK/VsYHhojaKEp8CuyAAAAAElFTkSuQmCC" class="smallimg1" />
        必填项
      </span>
      <span class="tip-ok"><img src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAB8AAAAdCAYAAABSZrcyAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAAEnQAABJ0Ad5mH3gAAAKfSURBVEhL7ZXLS5RRHIa705UIgi5E9QcE1aa2tWpRi1ZtgloVtAmiEjGJiixaZEmhEUkQRVBNNywrKuhCSReIhAYlKlGTchxv44w6M+fpPd8Z8cL0zQx+4MYX5cD5zjnP7z5TmEBNwidEk/AJ0SQ8YBn9JbSm9J/EmH5vd6yCh5uUYAkH/PYQGmoxvc3e3lgFD0/3Y2LN0FYPoX3w8gxEf2DSvZkDwwoWLq/paYPwY7i9F+7vl+fP7Af3fYyChUd/watyOL4UTiyHz9cxfW3yOpY5MFoBwG1xKb/W49cVcHYtlMyHu3ug9aPSEFe+k5mzozU+uFdcenywBz5UQ+UmKF0A59fAd4U7EXGp+I9ywq3Vxj5g0loH7Y77IHnfBqPQ9B6ubJXHAp9aBU8OQLzdu+Mnf7gFpnowA1FFNko6qXWkJ2mFs6sFbu6GY0ugeA5Ub4O/YRnV6RnnJ194OtmBif+B+nvwrlJ5bXHGDD3aLXDdRRXYMjg0HSo26FyVMyqH11b+8FQE06UKri2F8vWubyONGlrq2bjyWR/SvgqsaKYL+QOFu71BXNvT2dtrpHzhtphIKKcvTsPJlWqfFfCoBFpUxeEauLETDs+Ag3rm8hb4egeTjAmue+OFOynHjU/h2g7ldLYLcU2R8rwLji5WuKe59Y3arPOnDB7I3Mut3HDbp/0dLsRlq52nRbOGPS6eC1e3Q/OnzIX8lYfnboiYSFhzWuE/slDQqQ5sV1vlGqcm1uqdK0R5wK1Uuck++P0FLm2UAfMc3IbbpqOzSUcUbp+Bkk15wiXbOnZi1Sm359Zpki2Cqs0qspCbAwWCrQqA6/GUWqhbP5fPy+CWZvfbCzJIs0D7uQZKNuUP92QUAIV/yEs7XvPs6WwqEB6k4B9OSJRSF9hJ0wAAAABJRU5ErkJggg==" class="smallimg2" />已认证信息</span>
      <span class="tip-title"><img src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAB4AAAAdCAYAAAC9pNwMAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAAEnQAABJ0Ad5mH3gAAAIHSURBVEhL7ZXbL0NBEMb9/29CxCURDzwQkaCIEE1IlEQvNE2pujRuUeISpUWdsb9lTk6x7Ykj9dIvmXS7M7Nfd+abbZf8EzrEbUOHuG3oELcNoYjfvLrcVM6leJmU9PGSJPanZW130hrrdGnZ+oghNgxaEldfKnJyk5etwwWJ50dlITsgs9s9MpPptsaaPXzEEEtOKzQlVtLVvXGJZXoltmNIcn2ymO+Xpb1Ba6zZw0cMsWHIncSUTEm5lZLFiyOydjjWYOzpjyBWyZuV3UlMvygdt1DS5cKQFMoJqZnb1F4fzacx81m42rA+JSeHXM5wwUmMWOgbJVTSg+sta5mzRd/uqmV5fL6z+0pODrmc4YKTGPUiGvrHgVj2fEWSJzH/O1aulMQz8eWHkr9HDrmo3QUnMWOivQ0Sqa3sD0vqdF7uq5dSeb6V4ueNMe01Z7jgJGZGGRctc9Ag3SxN2f6+1J9MjxMNfnLI5QwXfkXMTWuG0PNeJXcRt6oO+iMRNys1ovqAZ9df/ZFKjTC+iktt/WjCqDhpbf144pvfF5cRqAtO4p/GSW31YNQfJ9ZBH7GRxsn1gGCp0zkjrAcrLvodJCU20gPiejIhQNX6XLIOkhIb6ckE//InoVBySkffEA23Ylww1uzhIyYMKWhJDCgZ/UIsqJ0xYUYx1qgXHzHNyhtEKOK/h8g7lZ/K9x4QJh4AAAAASUVORK5CYII=" class="smallimg3" @click="showTip = !showTip" />
        <div class="tip-title-card" v-show="showTip">
          <header class="tip-title-header"></header>
          <p class="tip-title-content">认证字段不可修改，如营业执照有变更，请联系客户经理。</p>
        </div>
      </span>
    </div>
    <section class="tab-box">
      <el-tabs type="border-card" v-model="active">
        <el-tab-pane name="0" label="基本信息">
          <basic-infor ref="basicInfoRef" :list="categoryList" />
        </el-tab-pane>
        <el-tab-pane name="1" label="生产能力">
          <production-capacity ref="productionCapacityRef" />
        </el-tab-pane>
        <el-tab-pane name="2" label="外贸出口能力">
          <out-capacity ref="outCapacityRef" />
        </el-tab-pane>
        <el-tab-pane name="3" label="展示信息">
          <show-info ref="showInfoRef" />
        </el-tab-pane>
      </el-tabs>
    </section>
    <section class="submit-form">
      <el-button @click="handelerSubmit(1)">暂存</el-button>
      <el-button color="#ff8a28" @click="handelerSubmit(2)"><span style="color: #fff">提交</span></el-button>
      <span class="tips">提交前请确认您填写的所有“公司信息”完整并准确！请知悉，提交后1个工作日内进入审核中将无法再次编辑。</span>
    </section>
  </div>
</template>

<script lang="ts" setup name="companyManageEditer">
import { ref } from 'vue'
import basicInfor from './basicInfor.vue'
import outCapacity from './outCapacity.vue'
import productionCapacity from './productionCapacity.vue'
import showInfo from './showInfo.vue'
import { get as baseinfoGet, update as baseinfoUpdate, create as baseinfoCreate } from '@/api/B2B/company/baseinfo'
import {
  get as factoryGet,
  update as factoryUpdate,
  create as factoryCreate
} from '@/api/B2B/company/factory'
import { get as capacityGet, update as capacityUpdate, create as capacityCreate } from '@/api/B2B/company/capacity'
import {
  get as customsGet,
  update as customsUpdate,
  create as customsCreate
} from '@/api/B2B/company/customs'
import {
  get as overseasGet,
  update as overseasUpdate,
  create as overseasCreate
} from '@/api/B2B/company/overseas'
import {
  get as exhibitionGet,
  update as exhibitionUpdate,
  create as exhibitionCreate
} from '@/api/B2B/company/exhibition'
import { get as categoryGet } from '@/api/B2B/inquiry/category'

const emits = defineEmits(['update:view', 'update:value', 'submit'])
const props = withDefaults(
  defineProps<{
    list: { id: string; text: string }[]
    value: string[]
  }>(),
  {
    list: () => [],
    value: () => []
  }
)
const categoryList = ref<{ label: string; value: string }[]>()

const active = ref<string>('0')
const basicInfoRef = ref()
const productionCapacityRef = ref()
const resForm = reactive({
  production: [],
  capacity: [],
  customs: [],
  overseas: [],
  exhibition: [],
  baseinfo: {}
})
const outCapacityRef = ref()
const showInfoRef = ref()

const showTip = ref<boolean>(false)

const checkboxText = computed({
  get: () => {
    return props.list.filter((itc) => props.value.includes(itc.id))
  },
  set: (val) => {
    emits('update:value', val)
  }
})


const handlerUpdate = () => {
  emits('update:view', 'updateModel')
}
async function initCategory() {
  const res = await categoryGet({ level: 2, keywords: '' })
  categoryList.value = res.map((itc) => {
    return { label: itc.keywords, value: itc.id }
  })
}
const handelerSubmit = async (type) => {
  // 基础信息修改form
  let basicInfo = basicInfoRef.value.submit()
  // 工厂
  let factory = productionCapacityRef.value.submit()
  // 外贸
  let capacity = outCapacityRef.value.submit()
  // 展示信息
  let showInfo = showInfoRef.value.submit()
  basicInfo.basicInfoForm = { ...basicInfo.basicInfoForm, ...showInfo.baseInfoSon }
  let str: Promise<Function>[] = []
  // 基础信息修改form
  if (factory.factoryForm.length == 0) {
    basicInfo.basicInfoForm.teamFactoryId = ''
  }
  if (basicInfo.basicInfoForm?.id) {
    str.push(baseinfoUpdate(basicInfo.basicInfoForm))
  } else {
    const res1 = await baseinfoCreate(basicInfo.basicInfoForm)
    basicInfo.basicInfoForm.id = res1
  }

  // // 工厂
  let factoryIds = factory.factoryForm.filter((itc) => itc.id)
  let factoryNoIds = factory.factoryForm.filter((itc) => !itc.id)

  if (factoryIds?.length > 0) {
    str.push(factoryUpdate(factoryIds))
  }
  // //  外贸
  if (capacity.capacityForm?.id) {
    str.push(capacityUpdate([capacity.capacityForm]))
  }

  // 客户案例
  let customsIds = capacity.customerForm.filter((itc) => itc.id)
  let customsNoIds = capacity.customerForm.filter((itc) => !itc.id)
  if (customsIds?.length > 0) {
    str.push(customsUpdate(customsIds))
  }
  //  海外办事处
  let overseasIds = capacity.overseasForm.filter((itc) => itc.id)
  let overseasNoIds = capacity.overseasForm.filter((itc) => !itc.id)

  if (overseasIds?.length > 0) {
    str.push(overseasUpdate(overseasIds))
  }
  // // 展示信息
  let showInfoIds = showInfo.showForm.filter((itc) => itc.id)
  let showInfoNoIds = showInfo.showForm.filter((itc) => !itc.id)

  if (showInfoIds?.length > 0) {
    str.push(exhibitionUpdate(showInfoIds))
  }

  await Promise.all(str)
  if (factoryNoIds?.length > 0) {
    const factoryAllIds = await backData(factoryIds, factoryNoIds, factoryCreate)
    // 工厂
    basicInfo.basicInfoForm.teamFactoryId = factoryAllIds.join(',')
  }
  if (customsNoIds?.length > 0) {
    const factoryAllIds = await backData(customsIds, customsNoIds, customsCreate)
    // 客户
    basicInfo.basicInfoForm.customerCase = factoryAllIds.join(',')
  }
  // 海外
  if (overseasNoIds?.length > 0) {
    const factoryAllIds = await backData(overseasIds, overseasNoIds, overseasCreate)
    basicInfo.basicInfoForm.overseasBranch = factoryAllIds.join(',')
  }
  // 客户

  if (showInfoNoIds?.length > 0) {
    const factoryAllIds = await backData(showInfoIds, showInfoNoIds, exhibitionCreate)
    basicInfo.basicInfoForm.companyExhibition = factoryAllIds.join(',')
  }
  if (!capacity.capacityForm?.id) {
    const factoryAllIds = await backData([], [capacity.capacityForm], capacityCreate)
    basicInfo.basicInfoForm.managementModel = factoryAllIds.join(',')
  }

  // basicInfo.basicInfoForm.managementModel = ''


  baseinfoUpdate(basicInfo.basicInfoForm)
  // 保存经营模式
  localStorage.setItem('B2BcompanyManageEditer', JSON.stringify(checkboxText.value))
  ElMessage({
    message: type == 1 ? `保存成功` : '修改成功',
    type: 'success'
  })
  await loadData(basicInfo.basicInfoForm.teamFactoryId)

}
const backData = async (ids, noId, callback) => {
  let allId = ids.map(itc => itc.id)
  if (noId?.length > 0) {
    const resF = await callback(noId)
    allId.push(resF)
  }
  return allId
}
const loadData = async (teamFactoryId = null) => {
  try {
    initCategory()
    resForm.baseinfo = await baseinfoGet()
    console.log('basicInfo.basicInfoForm-创建后', resForm.baseinfo)

    resForm.production = await factoryGet({ id: resForm.baseinfo.id, ids: teamFactoryId || resForm.baseinfo?.teamFactoryId || '' })
    resForm.capacity = await capacityGet({ ids: resForm.baseinfo.managementModel })
    resForm.customs = await customsGet({ ids: resForm.baseinfo.customerCase })
    resForm.overseas = await overseasGet({ ids: resForm.baseinfo.overseasBranch })
    resForm.exhibition = await exhibitionGet({ ids: resForm.baseinfo.companyExhibition })
  } catch (e) {
  } finally {
    nextTick(() => {
      basicInfoRef.value.initData(resForm.baseinfo)
      productionCapacityRef.value.initData(resForm.production)
      outCapacityRef.value.initData(resForm.capacity, resForm.customs, resForm.overseas)
      let res3Data = {
        companyLogo: resForm.baseinfo?.companyLogo || '',
        companyDetails: resForm.baseinfo?.companyDetails || '',
        companyDisplayImage: resForm.baseinfo?.companyDisplayImage || ''
      }
      showInfoRef.value.initData(resForm.exhibition, res3Data)
    })
  }
}

// 初始化数据
onMounted(() => {
  loadData(null)


})
</script>

<style scoped lang="less">
.company-manage {
  background: #fff;
  box-sizing: border-box;
  padding: 0 50px;

  .header-box {
    width: 100%;
    box-sizing: border-box;
    padding: 30px 20px;

    :deep(.el-divider--horizontal) {
      margin: 10px 0;
    }

    .header {
      padding: 20px 0;
      display: flex;
      align-items: center;

      .title {
        padding-right: 10px;
        font-size: 20px;
        color: #002858;
      }

      .title-tip {
        color: #999;
        font-size: 14px;
      }
    }

    .info {
      width: 100%;
      height: 35px;
      display: flex;

      .info-label {
        color: #666;
        font-size: 12px;
        padding-right: 10px;
      }

      .info-progress {
        width: 440px;
        height: 100%;
        vertical-align: middle;

        :deep(.el-progress-bar__outer) {
          border-radius: 0;
        }

        :deep(.el-progress-bar__inner) {
          border-radius: 0;
        }
      }
    }

    .data-preview {
      width: 100%;
      box-sizing: border-box;
      background: #f6f9fd;
      border: 1px solid #c4d3e5;
      padding: 10px;

      .preview-title {
        display: flex;

        .sub-title {
          color: #333;
          font-size: 16px;
          padding-right: 5px;
        }

        .title-tip {
          color: #999;
          font-size: 14px;
        }
      }

      .preview-main {
        padding: 20px 0 0;
        padding-left: 60px;
        display: flex;

        .grid-item {
          font-weight: 400;
          font-size: 16px;
          color: #333;
          height: 50px;
          padding-right: 80px;
          display: flex;
          align-items: center;
          flex-direction: column;
          line-height: 1.8;
        }
      }
    }
  }

  .operate-model {
    display: flex;
    align-items: center;
    font-size: 12px;
    box-sizing: border-box;
    padding: 0 20px;

    .operate-label {
      color: #666;
    }

    .operate-value {
      color: #333;
      padding-right: 15px;
    }
  }

  .tip-box {
    display: flex;
    justify-content: flex-end;
    align-items: flex-end;
    width: 100%;
    height: 28px;
    font-size: 12px;
    color: #333;

    .tip-required {
      position: relative;
      padding-left: 24px;

      .smallimg1 {
        position: absolute;
        width: 24px;

        left: 0;
        bottom: 0;
      }
    }

    .tip-ok {
      position: relative;

      padding-left: 24px;

      .smallimg2 {
        position: absolute;
        width: 24px;
        left: 0;
        bottom: 0;
      }
    }

    .tip-title {
      position: relative;

      padding-left: 24px;

      .smallimg3 {
        position: absolute;
        width: 24px;

        left: 0;
        bottom: 0;
      }

      .tip-title-card {
        position: absolute;
        right: 0;
        position: absolute;
        top: 5px;
        min-width: 310px;
        width: 310px;
        right: 0;
        border: 1px solid #ccc;
        z-index: 99;
        background: #fff;

        .tip-title-header {
          background: #e2ebf7;
          padding: 4px 8px 2px;
          color: #333;
        }

        .tip-title-content {
          padding: 1px 8px;
          word-break: break-all;
          overflow-wrap: break-word;
          color: #333;
          text-align: left;
        }
      }
    }
  }

  .submit-form {
    box-sizing: border-box;
    padding: 10px 0 20px 0;
    display: flex;
    align-items: center;

    .tips {
      font-size: 12px;
      color: #999;
      padding-left: 15px;
    }
  }
}
</style>
