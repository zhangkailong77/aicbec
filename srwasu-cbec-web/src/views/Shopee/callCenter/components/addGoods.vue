<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-20 15:55:53
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-18 11:28:50
 * @FilePath: addGoods.vue
 * @Descripttion: 
-->
<template>
  <el-dialog
    custom-class="add-coupon-goods"
    width="950px"
    append-to-body
    v-model="dialogVisible"
    title="选择商品"
    @close="dialogVisible = false"
  >
    <div class="dialog-goods-box">
      <el-tabs v-model="activeName">
        <el-tab-pane label="选择" name="select">
          <section class="dialog-goods-main">
            <el-form :inline="true" label-width="75" size="large">
              <el-row>
                <el-col :span="10">
                  <el-form-item label="分类">
                    <el-cascader
                      v-model="formData.user"
                      :options="options"
                      :props="cascaderProps"
                      @change="selectCategories"
                     
                    />
                  </el-form-item>
                </el-col>
                <el-col :span="14">
                  <el-form-item label="搜索">
                    <el-input v-model="formData[searchType]" :placeholder="placeholderCom()">
                      <template #prepend>
                        <el-select v-model="searchType" placeholder="Select" style="width: 115px">
                          <el-option
                            :label="item.text"
                            :value="item.type"
                            v-for="(item, index) in searchTypeList"
                            :key="index"
                          />
                        </el-select>
                      </template>
                    </el-input>
                  </el-form-item>
                </el-col>
              </el-row>
            </el-form>
            <header class="table-header">
              <span>
                <el-button color="#ee4d2d" size="large" @click="handlerSearch('search')"
                  >搜索</el-button
                >
                <el-button size="large" @click="handlerSearch('reset')">重置</el-button>
              </span>
              <el-checkbox color="#ee4d2d" v-model="suit" size="large">仅显示适用商品</el-checkbox>
            </header>
            <div class="main">
              <el-table
                :data="tableData"
                style="max-width: 100%"
                @selection-change="handleSelectionChange"
                fit
                v-loading="loading"
              >
                <el-table-column type="selection" width="55" :selectable="checkSelectable" />
                <el-table-column prop="productName" label="商品" width="330">
                  <template #default="{ row }">
                    <div class="system-box">
                      <imgPrivew :url="row.productImg" v-if="row.productImg"/>
                      <p class="system-title">
                        <el-tooltip class="box-item" effect="light" placement="top">
                          <template #content>
                            <div style="max-width: 250px"
                              >{{row.productName}}</div
                            >
                          </template>
                          <span >
                            <span>{{ row.productName }}</span>
                          </span>
                        </el-tooltip>
                        
                        <span>编号:{{ row.id }}</span>
                      </p>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column prop="maxNum" label="销售" sortable>
                  <template #default>
                    {{ parseInt(Math.random() * 100) }}
                  </template>
                </el-table-column>
                <el-table-column prop="price" label="税后价" sortable>
                  <template #default="{ row }">
                    <span>RM{{ numCom(row.price, 0.3) }}-RM{{ numCom(row.price) }}</span>
                  </template>
                </el-table-column>
                <el-table-column prop="commodityNum" label="库存">
                  <template #header="{ column }">
                    <div style="display: flex; align-items: center">
                      <span> {{ column.label }}</span>
                      <el-tooltip class="box-item" effect="light" placement="top">
                        <template #content>
                          <div style="max-width: 250px"
                            >对于您已在商品管理平台中设置了“前台库存上限”的商品，这里显示的数字可能与买家所看到的数字不同。</div
                          >
                        </template>
                        <span style="padding-top: 5px; padding-left: 5px">
                          <el-icon size="14px" color="#909399">
                            <QuestionFilled />
                          </el-icon>
                        </span>
                      </el-tooltip>
                    </div>
                  </template>
                </el-table-column>
              </el-table>
              <footer class="pagination-footer">
                <el-pagination
                  v-model:current-page="formData.pageNo"
                  v-model:page-size="formData.pageSize"
                  layout=" prev, pager, next"
                  :total="total"
                  @current-change="handleCurrentChange"
                />
              </footer>
            </div>
          </section>
        </el-tab-pane>
        <el-tab-pane label="上传商品列表" name="upload">
          <section class="main-box">
            <div class="box-sss">
              <div class="main-left">
                <p>使用我们的Excel文件模板一次性上传您的商品列表。</p>
                <p
                  >了解如何轻松地批量添加商品到促销中
                  <el-link type="primary" :underline="false">了解更多</el-link></p
                >

                <p
                  >从此列表中查找您的商品编号<el-link type="primary" :underline="false"
                    >下载</el-link
                  ></p
                >
              </div>
              <div class="main-right">
                <el-button color="#ee4d2d" :icon="Download">下载模板</el-button>
              </div>
            </div>
            <div class="upload-coupon">
              <el-upload
                class="upload-demo"
                drag
                action="https://run.mocky.io/v3/9d059bf9-4660-45f2-925d-ce80ad6c4d15"
                multiple
              >
                <el-icon class="el-icon--upload"><upload-filled /></el-icon>
                <div class="el-upload__text">
                  <p> 在此处选择或上传您的Excel文件 </p>
                  <p class="el-upload__tip"> 最多500个规格，仅支持.xlsx文件格式。 </p>
                  <p><el-button color="#ee4d2d">选择文件</el-button></p>
                </div>
              </el-upload>
            </div>
          </section>
        </el-tab-pane>
      </el-tabs>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-space :size="20">
          <span class="tips" v-if="multipleSelection.length > 0">
            已选<strong>{{ multipleSelection.length }}</strong
            >个商品
          </span>
          <el-button @click="dialogVisible = false" size="large">取消</el-button>
          <el-button
            color="#ee4d2d"
            size="large"
            @click="handlerSubmit"
            :disabled="multipleSelection.length == 0"
          >
            确定
          </el-button>
        </el-space>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { productPage } from '@/api/shopee/callCenter/goods'
import { get } from '@/api/B2B/inquiry/category'
import { QuestionFilled, Download, UploadFilled } from '@element-plus/icons-vue'
import imgPrivew from './imgPrivew.vue';
const props = defineProps({
  visiable: {
    type: Boolean,
    default: false
  },
  limit:{
    type:Number,
    default: 0
  }
})
const cascaderProps = ref({
  label: 'title',
  value: 'id',
  emitPath: false
})
const emit = defineEmits(['update:visiable', 'submit'])
// data
const loading = ref(true)
const options = ref([])
const total = ref(0)
const tableData = ref([])
const multipleSelection = ref([])
const activeName = ref('select')
const formData = reactive({
  productCategory: '',
  productName: '',
  pageNo: 1,
  pageSize: 10
})

const search = ref('')
const getCategory = async () => {
  try {
    const res = await get({ keywords: { search: '', selectText: '' } })
    options.value = res
  } catch (e) {
    console.log(e)
  }
}
const suit = ref(false)
const searchType = ref('productName')
const searchTypeList = [
  {
    type: 'productName',
    text: '商品名称'
  },
  {
    type: 'id',
    text: '商品编号'
  }
]
// computed
const imgCom = computed(()=>{
  return str=> {
    return str.split(',')
  }
})
const numCom = computed(() => {
  return (str, tax = 1) => {
    return ((str * 100 * tax) / 100).toFixed(2)
  }
})
const dialogVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => props.visiable
})
const placeholderCom = computed(() => {
  return () => {
    return formData.searchType == 'name'
      ? ''
      : formData.searchType == 'code'
        ? '输入商品编号，以“,”分割'
        : ''
  }
})
// function
const selectCategories = (val: any) => {
console.log(val,'val--------------ssss')
formData.productCategory = val
}
 const checkSelectable = (row)=>{
  return true
  
 }
const handleCurrentChange = (val: number) => {
  loadData()
}
const handleSelectionChange = (val) => {
  console.log(val,'val')
  multipleSelection.value = val
}
const handlerSearch = (record) => {
  if (record == 'reset') {
    for (let key in formData) {
      if (key == 'pageNo') {
        formData[key] = 1
      } else if (key == 'pageSize') {
        formData[key] = 10
      } else {
        formData[key] = ''
      }
    }
  } else {
    formData.pageNo = 1
  }
  loadData()
}
const handlerSubmit = () => {
  // if(props.limit == 1 &&  multipleSelection.value.length > 1){
    
  //   return ElMessage.info('加购优惠仅支持选择一件商品')
  // }
  dialogVisible.value = false
  console.log(multipleSelection.value,'multipleSelection.value')
  emit('submit', multipleSelection.value)
}
const loadData = async () => {
  loading.value = true
  const res = await productPage(formData)
  console.log(res,'res')
  loading.value = false

  tableData.value = res.list
  total.value = res.total
}
onMounted(() => {
  multipleSelection.value = []
  loadData()
  getCategory()
})
</script>

<style lang="scss">
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.add-coupon-goods {
  min-height: 400px;
  padding: 0 24px;

  .el-dialog__body {
    padding: 0 !important;
  }

  .el-input-group__prepend {
    background-color: #fff;
  }

  .dialog-goods-box {
    max-height: 680px;

    .dialog-goods-main {
      max-height: 580px;
      overflow-y: scroll;
    }

    .el-tabs__item.is-active {
      font-weight: 600;
      color: #ee4d2d;
    }

    .el-tabs__active-bar {
      background-color: #ee4d2d;
    }

    .el-tabs__item:hover {
      color: #ee4d2d;
    }
  }

  .table-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;
  }

  .main {
    .el-table th.el-table__cell {
      font-size: 14px;
      font-weight: 400;
      background-color: #f5f5f5;
    }

    .system-box {
      display: flex;
      width: 100%;

      .system-item {
        width: 34px;
        height: 34px;
        cursor: zoom-in;
        border-radius: 2px;

        img {
          width: 100%;
          max-height: 100%;
        }
      }

      .system-title {
        display: flex;
        width: calc(100% - 180px);
        margin-left: 10px;
        flex-wrap: wrap;

        span {
          width: 100%;

          &:nth-of-type(1) {
            height: 18px;
            max-width: 264px;
            overflow: hidden;
            font-size: 14px;
            font-weight: 500;
            color: #333;
            text-overflow: ellipsis;
            white-space: pre;
          }

          &:nth-of-type(2) {
            font-size: 12px;
            color: #999;
            white-space: nowrap;
          }
        }
      }
    }
  }

  .pagination-footer {
    display: flex;
    padding: 24px;
    font-size: 14px;
    justify-content: flex-end;
    align-items: center;
  }

  .dialog-footer {
    display: flex;
    height: 80px;
    justify-content: flex-end;
    padding: 0;
    overflow: hidden;
    box-shadow: 0 -4px 4px 0 rgb(0 0 0 / 4%);
    flex-shrink: 0;
  }

  .main-box {
    .box-sss {
      display: flex;

      .main-left {
        flex: 1;

        p {
          &:nth-of-type(1) {
            font-size: 16px;
            font-weight: 500;
            color: #333;
          }

          &:nth-of-type(2) {
            margin-top: 15px;
            font-size: 14px;
            color: #666;
          }

          &:nth-of-type(3) {
            margin-top: 3px;
            font-size: 14px;
            color: #666;
          }
        }
      }
    }

    .upload-coupon {
      margin-top: 20px;

      .el-upload-dragger {
        background-color: #fafafa;
      }

      .el-upload__text {
        p {
          &:nth-of-type(1) {
            font-size: 16px;
            font-weight: 500;
            line-height: 19px;
            color: #333;
            text-align: center;
          }

          &:nth-of-type(2) {
            margin-top: 8px;
            font-size: 14px;
            line-height: 16px;
            color: #999;
            text-align: center;
            transition: color 0.2s ease-out;
          }

          &:nth-of-type(3) {
            margin-top: 14px;
          }
        }
      }
    }
  }
}
</style>
