<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-04 15:18:30
 * @FilePath: productionCapacity.vue
 * @Descripttion: 
-->

<template>
  <div class="production-capacity">
    <el-form
ref="ruleFormRef" :model="ruleForm" :rules="rules" label-width="160px" class="production-capacity-ruleForm"
      :size="formSize" status-icon label-suffix=":">
      <el-form-item label="是否增加合作工厂信息" prop="factoryList">
        <el-radio-group v-model="radio" >
          <el-col :span="8">
            <el-radio label="1" size="large">是</el-radio>
            <section class="form-card-box" v-if="radio == '1'">
              <div class="form-card-item" v-for="(item, index) in ruleForm" :key="index">
                <header class="title">
                  <div class="title-left">合作工厂</div>
                  <div class="title-right">
                    <el-button type="text" @click="handlerUpdate(item, index)" v-if="item?.id">修改</el-button>
                    <el-button type="text" v-if="ruleForm.length > 1" @click="removeForm(item, index)">删除</el-button>
                  </div>
                </header>
                <main class="main">
                  <el-form-item label="合作工厂名称" prop="factoryName">
                    <el-col :span="16">
                      <el-input v-model="item.factoryName" />
                    </el-col>
                  </el-form-item>
                  <div style="width: 100%; height: 10px"></div>
                  <el-form-item label="合作工厂证明合同" prop="contract">
                    <div style="display: flex">
                      <div class="img-box img-loading">
                        <el-image :src="item.contract" loading="lazy"  style="width: 100%; height: 100%;" >
                        <template #placeholder>
                            <div style="width: 100%; height: 100%;" v-loading="true" element-loading-text="加载中..."></div>
                        </template>
                        </el-image>
                      </div>
                      <div class="upload-box">
                        <el-upload

:show-file-list="false" class="upload-demo" :auto-upload="false"
                          @change="handlerSelect($event, index)">
                          <template #trigger>
                            <el-button size="small">从我的电脑上传</el-button>
                          </template>
                        </el-upload>
                        <p style="padding: 0; margin: 0; font-size: 12px; color: #888">仅支持jpg png图片，且文件小于200K</p>
                        <el-button size="small" type="text" @click="handlerDelete('contract', index)">删除</el-button>
                      </div>
                    </div>
                  </el-form-item>
                  <el-form-item label="合作工厂合作年限" prop="cooperationYears">
                    <el-select v-model="item.cooperationYears" class="m-2" placeholder="请选择合作工厂合作年限">
                      <el-option
v-for="itec in cooperationYearsList" :key="itec.value" :label="itec.label"
                        :value="itec.value" />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="上一年合作金额" prop="cooperationAmount">
                    <el-select v-model="item.cooperationAmount" class="m-2" placeholder="请选择上一年合作金额">
                      <el-option
v-for="itec in cooperationAmountList" :key="itec.value" :label="itec.label"
                        :value="itec.value" />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="合作工厂供应详情" prop="item.detail">
                    <div style="width: 100%">
                      <el-form class="production-capacity-children" :size="formSize" status-icon label-suffix=":">
                        <el-row :gutter="10" v-for="(items, i) in detailList[index]" :key="i">
                          <el-col :span="5">
                            <el-form-item label="供应产品" prop="chanpin">
                              <el-input v-model="items.chanpin" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="10">
                            <el-form-item label="年供应量" prop="num">
                              <el-col :span="8">
                                <el-input v-model="items.num" />
                              </el-col>
                              <el-col :span="16">
                                <el-select v-model="items.unit" class="m-2" placeholder="请选择单位">
                                  <el-option
v-for="ite in unitList" :key="ite.value" :label="ite.label"
                                    :value="ite.value" />
                                </el-select>
                              </el-col>
                            </el-form-item>
                          </el-col>
                        </el-row>
                      </el-form>
                    </div>
                  </el-form-item>
                </main>
                <div class="right-action">
                  <span style="padding-left: 10px">
                    <el-icon color="#666" size="14">
                      <Plus @click="handlerCreate" />
                    </el-icon>
                  </span>
                  <!-- <span style="padding-left: 10px" v-if="ruleForm.length > 1">
                    <el-icon color="#666" size="14">
                      <Minus @click="removeForm(item, index)" />
                    </el-icon>
                  </span> -->
                </div>
              </div>
            </section>
            <el-radio label="0" size="large">否</el-radio>
          </el-col>
        </el-radio-group>
      </el-form-item>
    </el-form>
  </div>
</template>

<script lang="ts" setup>
import { Plus, Minus } from '@element-plus/icons-vue'
import { FormInstance, FormRules, ElNotification, ElLoading } from 'element-plus'
import { uploadImgs } from '@/api/B2B/attestation/index'
import { update as factoryUpdate, FormFace, del as factoryDel } from '@/api/B2B/company/factory'
import { page } from '@/api/B2B/dict/index'

defineExpose({
  initData,
  submit
})
const emits=defineEmits(['delRefsh'])
// data
const ruleFormRef = ref<FormInstance>()
const radio = ref<string>('1')
const formSize = 'default'
const rules = reactive<FormRules<{ factorySaveReqVOList: FormFace[] }>>({
  factorySaveReqVOList: [{ required: true, message: '是否增加合作工厂信息必填', trigger: 'blur' }]
})
const unitList = ref<Array<{ label: string; value: string }>>([])
const cooperationAmountList = ref<Array<{ label: string; value: string }>>([
  {
    label: '',
    value: '---请选择---'
  },
  {
    label: 'Below $100 Thousand',
    value: 'Below $100 Thousand'
  },
  {
    label: '$100 Thousand - $300 Thousand',
    value: '$100 Thousand - $300 Thousand'
  },
  {
    label: '$300 Thousand - $500 Thousand',
    value: '$300 Thousand - $500 Thousand'
  },
  {
    label: '$500 Thousand - $1 Million',
    value: '$500 Thousand - $1 Million'
  },
  {
    label: '$1 Million  - $2.5 Million',
    value: '$1 Million  - $2.5 Million'
  },
  {
    label: '$2.5 Million - $5 Million',
    value: '$2.5 Million - $5 Million'
  },
  {
    label: '$5 Million - $10 Million',
    value: '$5 Million - $10 Million'
  },
  {
    label: 'Above $10 Million',
    value: 'Above $10 Million'
  }
])
const cooperationYearsList: { label: string; value: number }[] = []
for (let key = 2; key <= 10; key++) {
  cooperationYearsList.push({
    label: `${key} Year`,
    value: key
  })
}
const spliceIds = ref([])
const ruleForm = ref<FormFace[]>([
  {
    comid: 0,
    contract: '',
    cooperationAmount: '',
    cooperationYears: 2,
    detail: '',
    factoryName: ''
  }
])
const detailList = ref<{ chanpin: string; num: number; unit: string }[][]>([
  [
    {
      chanpin: '',
      num: 0,
      unit: ''
    },
    {
      chanpin: '',
      num: 0,
      unit: ''
    },
    {
      chanpin: '',
      num: 0,
      unit: ''
    }
  ]
])

// function
// const handlerRemove = async (item) => {
//   const res = await factoryDel({ id: item.id })
//   if (res) {
//     let index: number = ruleForm.value.findIndex((itc) => itc.id == item.id)
//     if (index != -1) {
//       ruleForm.value.splice(index, 1)
//     }
//   }
//   ElNotification({
//     title: '提示',
//     message: res ? '删除成功' : '删除失败',
//     type: res ? 'success' : 'error'
//   })
// }
// 上传
const handlerSelect = async (uploadFile, index) => {
  let loading = ElLoading.service({
    target:'.img-loading'
  })
  try{
    const res = await uploadImgs({ file: uploadFile.raw })
  if (res.data) {
    ruleForm.value[index].contract = res.data
  }
  }finally{
    loading.close()
  }
  
}

const removeForm = async (item, index) => {
  if (item?.id) {
    await factoryDel({ id: item.id })
    ElNotification({
      title: '提示',
      message: '删除成功',
      type: 'success'
    })
  }
  ruleForm.value.splice(index, 1)
}

const handlerUpdate = async (item, index) => {
  item.detail = JSON.stringify(detailList.value[index])
  const res = await factoryUpdate(ruleForm.value)

  ElNotification({
    title: '提示',
    message: res ? '修改成功' : '修改失败',
    type: res ? 'success' : 'error'
  })
}

function handlerDelete(name, index) {
  switch (name) {
    case 'contract':
      ruleForm.value[index]['contract'] = ''
      break
  }
}
const handlerCreate = async () => {
  let obj: FormFace = {
    comid: 6,
    contract: '',
    cooperationAmount: '',
    cooperationYears: 2,
    detail: '',
    factoryName: ''
  }
  ruleForm.value.push(obj)

  detailList.value.push([
    {
      chanpin: '',
      num: 0,
      unit: ''
    },
    {
      chanpin: '',
      num: 0,
      unit: ''
    },
    {
      chanpin: '',
      num: 0,
      unit: ''
    }
  ])
}
const loadMenuList = async () => {
  const res = await page({ pageNo: 1, pageSize: 100, type: 9 })
  unitList.value = res.list.map((itc) => {
    return { label: itc.name, value: itc.englishName }
  })
}
function isJson(val) {
  let str: any = []
  try {
    str = JSON.parse(val)
  } catch {
    str = []
  } finally {
    return str
  }
}
function initData(data) {
  try {
    loadMenuList()
  } finally {
    if (data?.length > 0) {
      radio.value ='1'

      data.map((itc, index) => {
        let detailArray = isJson(itc.detail)
        if (detailArray?.length > 0) {
          if (detailList.value[index]) {
            detailArray.map((itv, j) => {
              detailList.value[index][j] = itv
            })
          } else {
            detailList.value.push(detailArray)
          }
        } else {
          detailList.value.push([
            {
              chanpin: '',
              num: 0,
              unit: ''
            },
            {
              chanpin: '',
              num: 0,
              unit: ''
            },
            {
              chanpin: '',
              num: 0,
              unit: ''
            }
          ])
        }
      })
      ruleForm.value = data
    } else {
      radio.value = '0'

    }
  }
}
function submit() {
  if(radio.value == '0'){
    ruleForm.value = []
  }
  ruleForm.value.map((itc,index) => {
    itc.detail = JSON.stringify(detailList.value[index])
  })
  return { factoryForm: ruleForm.value }
}
</script>

<style scoped lang="less">
.production-capacity {
  background: #fff;

  .production-capacity-ruleForm {
    :deep(.el-form-item__label) {
      font-weight: 700;
      color: #666;
      font-size: 12px;
    }

    :deep(.el-input, .el-textarea) {
      font-size: 12px;
    }

    .production-capacity-children {
      :deep(.el-form-item__label) {
        font-size: 12px;

        font-weight: 400;
        color: #666;
      }
    }

    .tips-title {
      color: #999;
      font-size: 12px;
      line-height: 1.8;
    }

    .form-card-box {
      width: 750px;

      .form-card-item {
        position: relative;
        width: 100%;
        border: 1px solid #c9c9c9;
        box-sizing: border-box;
        margin-top: 10px;

        .right-action {
          width: 50px;
          position: absolute;
          right: -50px;
          top: 2px;
        }

        .title {
          width: inherit;
          height: 28px;
          background-color: #f2f2f2;
          display: flex;
          justify-content: space-between;

          .title-left {
            padding-left: 10px;
          }

          .title-right {
            display: flex;

            :deep(.el-button) {
              margin-right: 10px;
            }
          }
        }

        .main {
          box-sizing: border-box;
          padding: 36px 20px;
        }
      }
    }
  }

  .img-box {
    width: 124px;
    height: 124px;
    border: 1px solid #ccc;
    margin-right: 10px;
  }

  .upload-box {
    .smallimg3 {
      position: relative;
      width: 17px;

      img {
        width: 100%;
      }

      .tips {
        position: absolute;
        left: 0;
        top: 40px;
        border: 1px solid #ccc;
        background: #fff;
        z-index: 99;

        header {
          height: 6px;
          background: #e2ebf7;
        }

        .content {
          width: 310px;
          padding: 10px 8px;
          font-size: 12px;
          word-break: break-all;
          overflow-wrap: break-word;
          color: #333;
          text-align: left;
          cursor: auto;
          line-height: 1.4;
        }
      }
    }
  }
}
</style>
