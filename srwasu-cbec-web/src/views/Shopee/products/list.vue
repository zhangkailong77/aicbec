<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-04-18 16:46:13
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div class="content">
    <div class="searchBox">
      <el-form :model="searchForm" label-width="auto">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item>
              <div class="flex w-[100%]">
                <span sole="label">
                  <el-select
v-model="searchOption[0].label" placeholder="Select" clearable style="width: 100px;"
                    disabled>
                    <el-option v-for="item in searchOption" :key="item.value" :label="item.label" :value="item.value" />
                  </el-select>
                </span>
                <el-input
v-model="searchForm.productName" placeholder="Please input value"
                  clearable />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="类别">
              <el-input v-model="searchForm.productCategory" placeholder="Please input value" clearable />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="商品数量">
              <div class="flex w-[100%]">
                <el-input v-model="searchForm.minNum" placeholder="最少" clearable />
                <span class="w-[60px] text-center"> - </span>
                <el-input v-model="searchForm.maxNum" placeholder="最多" clearable />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="销售">
              <div class="flex w-[100%]">
                <el-input v-model="searchForm.minSale" placeholder="最少" clearable />
                <span class="w-[60px] text-center"> - </span>
                <el-input v-model="searchForm.maxSale" placeholder="最多" clearable />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 搜索,重置 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-button color="#ee4d2d" @click="getList">搜索</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-col>
        </el-row>
      </el-form>
    </div>
    <div class="product-main">
      <el-affix :offset="50">
        <div class="product-main-tab">
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane
style="width: 100px;" v-for="(item, index) in tabList" :key="index"
              :label="item.label + ' ' + item.num" :name="item.name" />
          </el-tabs>
        </div>
      </el-affix>
      <div class="flex" style="align-items: center;justify-content: space-between; padding: 0 20px;">
        <div>
          <p class="p-title">{{ total }}个商品</p>
          <el-progress class="mt-4px" :percentage="10" status="success" :show-text="false" />
          <el-popover
:width="300"
            popper-style="box-shadow: rgb(14 18 22 / 35%) 0px 10px 38px -10px, rgb(14 18 22 / 20%) 0px 10px 20px -15px; padding: 15px;">
            <template #reference>
              <div class="p-small">
                <span>最多上传{{5000-total}}个商品</span>
                <el-icon style="font-size: 22px;">
                  <Warning style="padding-left: 6px;" />
                </el-icon>
              </div>
            </template>
            <template #default>
              <p>商品上架数量限制</p>
              <p class="popover-text">已经发布 <span>25</span></p>
              <p class="popover-text">可发布商品数量 <span>4975</span></p>
              <p class="popover-text">可上架商品总量 <span>5000</span></p>
              <p class="text-blue"> 查看商店商品数量限制详情> </p>
              <div class="detail-desc"> 已发布商品 = 全部商品 - 未上架商品 - Shopee删除商品 </div>
            </template>
          </el-popover>
        </div>
        <div class="flex-c">
          <div class="text-blue pr-20px"> 优化您的商品 </div>
          <el-button type="primary" :icon="Plus" color="#ee4d2d" @click="toAddPage(null)">新增商品</el-button>
          <el-button>
            批量工具
            <el-icon class="pl-6px">
              <ArrowDown />
            </el-icon>
          </el-button>
        </div>
      </div>
      <el-checkbox-group v-model="checkList" style="width: 1604px;font-size: unset;line-height: unset;">
        <div class="table mt-20px pl-20px pr-20px" style="width: 100%;">
          <el-row :gutter="20">
            <el-col :span="4" v-for="item in list" :key="item">
              <div class="table-item">
                <div class="item-img">
                  <img v-if="!item.productImg" src="@/assets/imgs/login-bg2.png" />
                  <img v-if="item.productImg" :src="item.productImg" />
                  <span class="add-tag">加购优惠</span>
                  <div class="product-badges">&nbsp;{{ item.rate?item.rate:0 }}% 折扣</div>
                  <div class="product-check">
                    <el-checkbox :label="item.id" fill="#ee4d2d" size="large" />
                  </div>

                  <!-- 遮罩 -->
                  <div class="zhezhao" v-if="item.status == 1">未上架</div>
                </div>
                <a class="product-name-wrap">{{ item.productName }}</a>
                <div class="flex-num mt-3px">
                  <div class="p-info">
                    <div>RM{{ item.price }} - RM{{ item.price }}</div>
                  </div>
                  <div>
                    <span class="t-r">商品数量</span>
                    <span>{{ item.commodityNum }}</span>
                  </div>
                </div>
                <div class="icon-num flex-c mt-10px">
                  <div>
                    <Icon icon="fa:eye" />
                    <span class="pl-5px"> 0 </span>
                  </div>
                  <div>
                    <Icon icon="fa:heart" />
                    <span class="pl-5px"> 0 </span>
                  </div>
                  <div>
                    <span>销售</span>
                    <span class="pl-5px"> 0 </span>
                  </div>
                </div>
                <div class="mt-10px pro-btn">
                  <div @click="toAddPage(item.id)">
                    <Icon icon="fa-solid:pen" />
                  </div>
                  <div class="pro-btn-border">
                    <el-dropdown trigger="click">
                      <span class="el-dropdown-link">
                        <Icon icon="fa:ellipsis-h" />
                      </span>
                      <template #dropdown>
                        <el-dropdown-menu>
                          <!-- <el-dropdown-item>推广</el-dropdown-item>
                          <el-dropdown-item>复制</el-dropdown-item>
                          <el-dropdown-item>实时预览</el-dropdown-item>
                          <el-dropdown-item>下架</el-dropdown-item>
                          <el-dropdown-item>点我置顶推广</el-dropdown-item> -->
                        </el-dropdown-menu>
                      </template>
                    </el-dropdown>
                  </div>
                </div>
              </div>
            </el-col>
          </el-row>
        </div>
      </el-checkbox-group>

      <div class="mt-15px mb-40px flex justify-end pr-20px">
        <el-pagination
layout="prev, pager, next, sizes" :total="total" @current-change="getListNo"
          :page-sizes="[12, 24, 48]" @size-change="getListSize" v-model:current-page="searchForm.pageNo"
          v-model:current-size="searchForm.pageSize" />
      </div>
      <el-affix :offset="0" position="bottom">
        <div class="product-bottom">
          <div>&nbsp;</div>
          <!-- <el-checkbox fill="#ee4d2d" label="选择全部" @change="handleCheckAllChange" v-model="checkedAll" size="large" /> -->
          <div class="flex" style="align-items: center;">
            <p class="pr-20px">已选择{{ checkList.length }}个商品</p>
            <el-button @click="dele">删除</el-button>
            <el-button @click="down">下架</el-button>
            <el-button type="primary" color="#ee4d2d" @click="up">上架</el-button>
          </div>
        </div>
      </el-affix>
    </div>

  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { EditPen, Plus, ArrowDown, Warning, Search } from '@element-plus/icons-vue'
import { ElMessage, ElLoading } from 'element-plus'
import * as AliExpressApi from '@/api/shopee/product'

const { push } = useRouter()

// const checkeds = ref([])
// const checkedAll = ref(false)
const activeName = ref('1')
const checkList = ref([])

// const handleCheckAllChange = (val: boolean) => {
//   checkList.value = val ? cities : []
//   isIndeterminate.value = false
// }

const searchForm = reactive({
  productName: '',
  productCategory: '',
  minNum: '',
  maxNum: '',
  minSale: '',
  maxSale: '',
  status: "",
  pageNo: 1,
  pageSize: 12,
})
const total = ref(0)

const getListNo = (val: number) => {
  searchForm.pageNo = val
  getList()
}
const getListSize = (val: number) => {
  searchForm.pageSize = val
  getList()
}

const toAddPage = (id) => {
  push({
    path: "/shopee/goods/add",
    query: { id: id }
  })
}
const dele = async () => {
  console.log(checkList.value)
  let ids = checkList.value.join(",");
  if (!ids) {
    ElMessage({
      message: '请选择商品',
      type: 'warning',
    })
    return;
  }
  await AliExpressApi.shopeeProductDelete({ id: ids });
  ElMessage({
    message: '删除成功',
    type: 'success',
  })
  getList()
}
const down = async () => {
  console.log(checkList.value)
  let ids = checkList.value.join(",");
  if (!ids) {
    ElMessage({
      message: '请选择商品',
      type: 'warning',
    })
    return;
  }
  await AliExpressApi.shopeeProductUpswept({ id: ids, status: 1 });
  ElMessage({
    message: '下架成功',
    type: 'success',
  })
  getList()
}
const up = async () => {
  console.log(checkList.value)
  let ids = checkList.value.join(",");
  if (!ids) {
    ElMessage({
      message: '请选择商品',
      type: 'warning',
    })
    return;
  }
  await AliExpressApi.shopeeProductUpswept({ id: ids, status: 2 });
  ElMessage({
    message: '上架成功',
    type: 'success',
  })
  getList()
}

const resetForm = () => {
  searchForm.productName = '';
  searchForm.productCategory = '';
  searchForm.minNum = '';
  searchForm.maxNum = '';
  searchForm.minSale = '';
  searchForm.maxSale = '';
  searchForm.status = '';
  getList()
}

const handleClick = async (tab, event) => {
  const loading = ElLoading.service({
    lock: true,
    text: 'Loading',
    background: 'rgba(0, 0, 0, 0.7)',
  })
  console.log(tab.props.name, event, activeName.value)
  searchForm.status = '';

  if (tab.props.name == '2') {
    searchForm.status = '2';
    await getList();
  } else if (tab.props.name == '6') {
    searchForm.status = '1';
    await getList();
  } else if (tab.props.name == '1') {
    await getList();
  }
  else {
    list.value = [];
  }

  loading.close()
}

const getList = async () => {
  const data = await AliExpressApi.shopeeProductPage(searchForm);
  console.log(data)
  list.value = data.list
  list.value.forEach(element => {
    if (element.productImg) {
      element.productImg = element.productImg.split(",")[0]
    }
  });
  total.value = data.total
}

const searchOption = [
  { value: '1', label: '商品名称' },
  // { value: '2', label: '主商品货号' },
  // { value: '3', label: '商品货号' },
  // { value: '4', label: '规格' },
  // { value: '5', label: '商品编号' }
]

const tabList = [
  { label: '全部', name: '1', num: '' },
  { label: '上架商品', name: '2', num: '' },
  { label: '已售完', name: '3', num: '' },
  { label: '审查中', name: '4', num: '' },
  { label: '违规', name: '5', num: '' },
  { label: '未上架', name: '6', num: '' }
]
// const queryParams = reactive({
//   pageNo: 1,
//   pageSize: 10,
//   name: ''
// })
const list: any = ref([]) // 列表的数据

/** 初始化 **/
onMounted(async () => {
  getList()
})

</script>

<style scoped lang="less">
:deep(.el-tabs__item) {
  min-width: 80px;
}

:deep(.el-tabs__item.is-active) {
  color: #ee4d2d;
}

:deep(.el-tabs__active-bar) {
  background-color: #ee4d2d;
}

:deep(.el-checkbox__input.is-checked .el-checkbox__inner) {
  border-color: #ee4d2d;
  background-color: #ee4d2d;
}

.content {
  width: 1640px;
  min-width: 1200px;
  margin: 0 auto;
}

.searchBox {
  margin-bottom: 16px;
  padding: 24px;
  background: #fff;
  box-shadow: 0 1px 4px 0 #0002;
  border-radius: 6px;
  position: relative;
  overflow: hidden;
}

.product-main {
  background: #fff;
  -webkit-box-shadow: 0 1px 4px 0 rgba(0, 0, 0, .1);
  box-shadow: 0 1px 4px 0 rgba(0, 0, 0, .1);
  border-radius: 6px;
  overflow: hidden;
  // padding: 20px;

  .product-main-tab {
    background: #fff;
    padding: 20px;
    padding-bottom: 0;
  }

  .p-title {
    font-size: 18px;
    text-transform: capitalize;
    white-space: nowrap;
    margin: 0;
  }

  .p-small {
    color: rgb(153, 153, 153);
    font-size: 12px;
    line-height: 16px;
    margin: 0;
    margin-top: 4px;
    display: flex;
    align-items: center;
    cursor: pointer;
  }

  .table {
    // width: 100%;
  }

  .table-item {
    position: relative;
    color: rgb(64, 64, 64);
    box-shadow: rgb(229, 229, 229) 0px 0px 0px 1px;
    background: rgb(255, 255, 255);
    border-radius: 4px;
    transition: box-shadow 0.2s ease 0s, -webkit-box-shadow 0.2s ease 0s;
    margin-bottom: 20px;

    .item-img {
      border: none;
      overflow: visible;
      width: 100%;
      cursor: pointer;
      position: relative;

      .zhezhao {
        background-color: #333333c9;
        width: 100%;
        height: 100%;
        position: absolute;
        top: 0;
        color: white;
        font-size: 20px;

        display: flex;
        align-items: center;
        justify-content: center;
      }

      img {
        width: 100%;
        height: 250px;
        width: 250px;
      }

      .add-tag {
        position: absolute;
        left: 4px;
        bottom: 8px;
        padding-right: 4px;
        background-color: #fff;
        display: inline-flex;
        align-items: center;
        border-radius: 2px;
        color: #ee4d2d;
        border: 1px solid #f6a696;
        height: 18px;
        padding: 0 4px;
        font-size: 12px;
        font-weight: 500;
        box-sizing: border-box;
      }

      .product-badges {
        position: absolute;
        top: 0;
        right: 8px;
        z-index: 1;
        width: 48px;
        height: 48px;
        text-align: center;
        background: #fcd536;
        color: #fff;
        display: flex;
        align-items: center;
        justify-content: center;
        opacity: 0.8;

        &:after {
          content: ' ';
          width: 48px;
          height: 20px;
          position: absolute;
          bottom: -20px;
          z-index: 5;
          right: 0;
          background: conic-gradient(from 90deg at 50% 0, #fcd536 0, #fcd536 10deg, transparent 10deg);
        }

        &:before {
          content: ' ';
          width: 48px;
          height: 20px;
          position: absolute;
          bottom: -20px;
          z-index: 5;
          left: 0;
          transform: rotateY(180deg);
          background: conic-gradient(from 90deg at 50% 0, #fcd536 0, #fcd536 10deg, transparent 10deg);
        }
      }

      .product-check {
        position: absolute;
        top: 0;
        left: 8px;
        z-index: 1;
        padding: 4px;
      }
    }

    .product-name-wrap {
      line-height: 1.5;
      padding: 4px 8px;
      width: 100%;
      max-width: 100%;
      height: 52px;
      cursor: pointer;
      word-break: break-all;
      overflow: hidden;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      box-sizing: border-box;
      font-weight: 500;
    }

    .flex-num {
      display: flex;
      -webkit-box-pack: justify;
      justify-content: space-between;
      -webkit-box-align: center;
      align-items: center;
      width: 100%;
      max-width: 100%;
      padding: 1px 8px;
      line-height: 1;
      box-sizing: border-box;

      .p-info {
        -webkit-box-flex: 1;
        flex: 1 1 0%;
        min-width: 36%;
        margin-right: 4px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;

        div {
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
          color: rgb(238, 77, 45);
        }
      }

      .t-r {
        margin-right: 1px;
        color: rgb(140, 140, 140);
      }
    }

    .icon-num {
      width: 100%;
      justify-content: space-between;
      padding: 0 10px;
      box-sizing: border-box;
      line-height: 1.5;
      font-size: 12px;
      color: #bababa;

      &>div {
        display: flex;
        align-items: center;
      }
    }

    .pro-btn {
      border-top: 1px solid #f0f0f0;
      display: flex;
      align-items: center;
      justify-content: space-between;
      color: #7c7c7c;

      &>div {
        width: 50%;
        height: 36px;
        display: flex;
        align-items: center;
        justify-content: center;
        cursor: pointer;
      }

      .pro-btn-border {
        border-left: 1px solid #f0f0f0;
      }

      .pro-sale {
        background-color: #fcd536;
        overflow: hidden;
        display: inline-block;
        position: relative;
        margin: 0;
        width: 48px;
        height: 54px;
        font-size: 14px;
      }
    }
  }

  .product-bottom {
    width: 100%;
    background: #fff;
    height: 60px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 20px;
    box-sizing: border-box;
  }
}

.popover-text {
  color: #707070;
  margin: 0;
  margin-top: 4px;
  font-weight: 400;

  span {
    color: #333;
  }
}

.text-blue {
  color: #2673dd;
  cursor: pointer;
}

.detail-desc {
  font-size: 12px;
  color: rgb(153, 153, 153);
  padding: 8px;
  background: rgb(250, 250, 250);
  border-radius: 4px;
}

.flex-c {
  display: flex;
  align-items: center;
}

.bottom-check {
  left: 0;
  bottom: 0;
  position: fixed;
  display: flex;
  align-items: center;
  width: 100%;
  background: #fff;
  box-shadow: 0 -2px 6px 0 rgba(0, 0, 0, .05);
  width: 100%;
  height: 64px;

}
</style>
