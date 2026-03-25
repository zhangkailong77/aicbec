<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-09 09:48:59
 * @FilePath: Index.vue
 * @Descripttion: 
-->

<template>
  <div class="product-manage">
    <header class="product-manage-top">
      <div class="alert">
        <div class="imgs">
          <img src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAMAAABEpIrGAAABRFBMVEUAAAAAf/8AVf8AQP8AVf8gQP8cVf8XRv8VQP8UTusSSe0RRO4QQO8PS/ALQ/QTTPYPQ/cPSfgOR/gORfgNSPITRvISSfMSR/MRSvQQR/QPRvUPRfUOSPUORvYSSPYSRvYRSPYRR/cQRvcPRvQPRfQQRvUQSPYPRvYPRvYRSPYQR/QQR/QQRvQQSPQPSPUPR/QPR/QRRvQRSPQRR/UQR/UPSPYRR/YRR/YRRvYRSPYQR/QQSPQQR/QQRvQPR/URRvURR/UQR/UQR/UQR/UQR/UQSPUQR/YQRvYQSPYQR/YQR/YQRvQQR/QQR/UPR/UQR/UQR/UQR/UQR/UQR/UQR/UQR/UPR/YQR/QQR/QQR/UQR/UQR/UQR/UQR/UQR/UQR/UQR/UQR/UQR/UQRvUPR/UQR/UQR/UQR/UQR/UQR/UQR/UQR/UVwNxXAAAAa3RSTlMAAgMEBggJCwwNDg8QERcbIiMkJScoKistLzM0NTc5Ojw9PkVGUFJUV1ldXl9gZ3Z3eHl6fYeIiYqLjY6QkZeYmpudnp+goqOkvr/AwcXGys/Q0dPU1dfZ2ujp6uvs7e/z9PX29/j5+vv8/hysZc8AAAGXSURBVDjLfVNpIwJRFH2k0WKpRkh2oRAiqSzZidRUZKmhmlbn/3/3ZprmTUzdL+8uZ+55c9+5hGhm2Uyki5JUTCf8FvLfnOcVaFa5cP0pm4+acqH1nn5+aylexKyvO7I093W2OiIHIyunIg2zDlaf/QRqYR2xJSwBJY9GXwTy7l5OPkcR6kW4PJCyd/zh4JqKsCfpV5zixoCcWie7+OFV10Z7nCjNWpC6SbKOyoTGUkV7mp43wAHjnplk/j5wS7lqEEdZcsHLfO4DjTGyBcRYzgcssugY2JEZdKkgEGTRPHBHBNRN/QDDVeTIN15IPwDJokyAp/6AR2AwgE5zMIVAKQTUBl9y0G96gXuyA0T7ASJyZK+jxBkD5FGPK48VMgbsAQ/0cLdR5Y0AznLnuUmcCsamJjcAX1eXAnCqSS7Zldx2YKjjWemQXlUduEq0B28g2qlu5KEI6VAn+9FQldbndHtHWSDGl5WZmpbi8uLke3pyUWXhGoVUqtBQVi/G/dlO15XElle6dhnst9V/mRGbTTFzGbCx7C/o53yPOjkjzwAAAABJRU5ErkJggg==" alt="" />
        </div>
        <p>【重要】从2021年6月21日开始，在对应国家（包含核心国家和非核心国家）没有明确运费金额的直接下单品和RTS商品，在该国家下的免费流量会有所影响！请各位商家在看到后台的提醒和推送的商品任务后，根据提示尽快配置相应国家的运费模板，确保商品能够在更多国家的买家中获得展示机会
          ！ <el-button size="small" type="text">点击查看详情</el-button></p>
      </div>
      <div class="product-header">
        <div class="product-left">
          <label>产品列表 </label>
          <el-select size="large" v-model="ruleForm.productCategory" @change="handlerSearch">
            <el-option v-for="(item, index) in language" :key="index" :label="item.label" :value="item.value" />
          </el-select>
        </div>
        <div class="product-right">
          <el-button type="primary" size="small" @click="router.push('/b2b/productPublish')">去发布产品</el-button>
        </div>
      </div>
      <div class="list-card">
        <div class="list-item" v-for="(item, index) in titleList" :key="index">
          <div class="list-item-box">
            <img style="height: 26px" :src="item.img" />
            <div class="list-item-right">
              <div class="title-box">
                <span class="title">{{ item.title }} </span>
                <span class="num" v-show="index == 0">{{ marketingList[0].num }}</span>
              </div>
              <div class="desc"> {{ item.text }} </div>
            </div>
          </div>
        </div>
      </div>
    </header>
    <section class="search-box">
      <div class="search-item-box">
        <div class="marketing-state">
          <span class="label">营销信息状态: </span>
          <div class="content">
            <span v-for="item in marketingList" :key="item.id" :class="{ active: item.id == ruleForm.marketingStatus }" @click="marketingActive(item)">{{ `${item.name}(${item.num})` }}</span>
          </div>
        </div>
        <div class="out-state">
          <span class="label">出口信息状态: </span>
          <div class="content">
            <span :class="{ active: item.id == ruleForm.status }" v-for="item in outList" @click="statusActive(item)" :key="item.id">{{ item.name }}</span>
          </div>
        </div>
        <div class="search">
          <el-form ref="ruleFormRef" :model="ruleForm" status-icon :rules="rules" :size="formSize" class="demo-ruleForm">
            <el-row :gutter="10">
              <el-col :span="6">
                <el-form-item>
                  <el-input v-model="ruleForm.productName" placeholder="请输入产品名称" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item>
                  <el-input v-model="ruleForm.model" placeholder="请输入产品型号" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item>
                  <el-tree-select placeholder="所有分组" :props="{ value: 'id', label: 'name' }" v-model="ruleForm.productGroup" :data="treeData" check-strictly :render-after-expand="false" style="width: 240px" />

                </el-form-item>
              </el-col>

              <el-col :span="6">
                <div class="seach-btn">
                  <el-button size="small" color="#1047f5" round @click="handlerSearch">搜索
                    <el-icon class="el-icon--right">
                      <Search />
                    </el-icon>
                  </el-button>
                  <el-button size="small" round @click="clearSearch">清空</el-button>
                  <el-button size="small" type="text" round>
                    高级搜索
                    <el-icon class="el-icon--right">
                      <ArrowDown />
                    </el-icon>
                  </el-button>
                </div>
              </el-col>
            </el-row>
          </el-form>
        </div>
      </div>
    </section>
    <section class="search-table">
      <div class="search-table-box">
        <header class="header-title">
          <div class="left-title">营销视图 </div>
          <div class="right-setting"> <span>总数: {{ total }} |</span> <span>自定义列</span> </div>
        </header>
        <main class="table">
          <header class="action-header">
            <div class="action-left">
              <div class="checkbox-box">
                <el-checkbox value="" size="large" />
              </div>
              <el-button round size="small">分配给
                <el-icon class="el-icon--right">
                  <ArrowDown />
                </el-icon>
              </el-button>

              <el-dropdown trigger="click">
                <el-button round size="small">移动到
                  <el-icon class="el-icon--right">
                    <ArrowDown />
                  </el-icon>
                </el-button>
                <template #dropdown>
                  <div style="width: 250px">
                    <el-tree-v2 :data="treeData" :props="treeProps" :height="226" width="250" @node-click="handleNodeClick">
                      <template #default="{ node }">
                        <el-dropdown-item v-if="!node?.children">
                          <span>{{ node.label }}</span>
                        </el-dropdown-item>
                        <span v-else>{{ node.label }}</span>
                      </template>
                    </el-tree-v2>
                  </div>
                </template>
              </el-dropdown>
              <el-button size="small" round @click="refresh">刷新 </el-button>
              <el-button size="small" round @click="toGrounding(1)">上架 </el-button>
              <el-button size="small" round @click="toGrounding(0)">下架 </el-button>
              <el-button size="small" round>批量生成直接下单品 </el-button>
              <el-button size="small" round>批量修改 </el-button>
              <el-button size="small" round @click="delProduct">删除 </el-button>
              <el-button size="small" :disabled="selectedRows.length == 0" round> 批量合成视频 </el-button>
            </div>
            <div class="action-right">
              <span>1</span>
              <span>/1</span>
            </div>
          </header>
          <el-table :data="tableData" @selection-change="tableSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column prop="marketing" label="产品营销" width="260">
              <template #default="scope">
                <div class="marketing-box">
                  <div class="img">
                    <img :src="scope.row.productSpecificationsImg" alt="" />
                  </div>
                  <div class="content">
                    <div class="title"> {{ scope.row.productName }} </div>
                    <div class="tags">
                      <!-- <el-tooltip class="box-item" effect="dark" content="规格化商品" placement="top-start">
                        <el-tag size="small" color="#a2c1ff" @click="upadteP(scope.row)">规</el-tag>
                      </el-tooltip> -->
                      <el-tag size="small" color="#a2c1ff" @click="upadteP(scope.row)">规</el-tag>
                      <el-tag size="small" color="#a2c1ff" @click="upadteVideo()">视</el-tag>
                    </div>
                    <div class="group">分组：{{ scope.row.productGroupName }}</div>
                    <div class="ids">ID: {{ scope.row.id }} </div>
                  </div>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="productType" label="产品类型" align="center" />
            <el-table-column prop="priceUnit" label=" 价格" align="center">
              <template #default="{ row }">
                <el-button type="text" @click="upadteP(row)">
                  <!-- {{ row.priceUnit }} -->
                  点击查看
                  <el-icon class="el-icon--right">
                    <Edit />
                  </el-icon>
                </el-button>
              </template>
            </el-table-column>
            <el-table-column prop="productHeadName" label="负责人" align="center" />

            <el-table-column prop="time" label="更新时间" align="center" />

            <el-table-column prop="productLayering" label="产品分层" align="center">
              <template #default="{ row }">
                <span v-if="row.productLayering == 0">低分品</span>
                <span v-if="row.productLayering == 1">爆品</span>
              </template>
            </el-table-column>

            <el-table-column prop="status" label="状态" align="center">
              <template #default="{ row }">
                <span v-if="row.status == 0">已失效</span>
                <span v-else-if="row.status == 2">审核通过</span>
                <span v-else-if="row.status == 3">资料待补充</span>
                <span v-else-if="row.status == 4">审核拒绝</span>
                <span v-else>审核中</span>

                <div class="m-t-10px">{{ row.groundingFlag == 0 ? '未上架' : '已上架' }}</div>
              </template>
            </el-table-column>

            <el-table-column prop="monthlyExposure" label="月曝光量" align="center" />
            <el-table-column fixed="right" label="操作" width="180">
              <template #default="{ row }">
                <el-dropdown split-button type="text" trigger="click">
                  <span class="el-dropdown-link" @click="checkItem('1', row)"> 编辑 </span>
                  <template #dropdown>
                    <el-dropdown-menu>
                      <el-dropdown-item v-for="item in actionMenuList" :key="item.id" @click="checkItem(item.id, row)">{{
            item.title
          }}</el-dropdown-item>
                    </el-dropdown-menu>
                  </template>
                </el-dropdown>
              </template>
            </el-table-column>
          </el-table>
          <div class="pagination-box">
            <el-pagination v-model:current-page="ruleForm.pageNo" @size-change="loadTable" @current-change="loadTable" v-model:page-size="ruleForm.pageSize" prev-text="上一页" next-text="下一页" layout="sizes,prev, pager, next, jumper, ->, total" :page-sizes="[5, 10, 20, 30, 40, 50]" :total="total" />
          </div>
        </main>
      </div>
    </section>
  </div>

  <!-- 修改产品规格弹窗 -->
  <el-dialog title="修改产品规格" v-model="dialogVisible" width="1200px" append-to-body>
    <div class="diabody">
      <div class="box-item">
        <basicForm v-model="productForm" :onlyShowColor="true" />
      </div>
      <div class="box-item">
        <transactionForm v-model="productForm" />
      </div>
      <!-- 提交按钮 -->
      <div class="submit-box">
        <el-button type="primary" @click="submitForm" round>提交</el-button>
      </div>
    </div>
  </el-dialog>

  <!-- 修改产品视频 -->
  <el-dialog title="修改产品视频" v-model="videoDialogVisible" width="1200px" append-to-body>
    <div class="diabody">
      <div class="flex">
        <p>产品视频</p>
        <div class="m-l-20px">
          <p>1、主图视频时长不超过45秒，大小不超过100M，展示位置在产品首图第一张<a>查看主图视频规范</a></p>
          <p>2、详情视频时长不超过10分钟，大小不超过500M，展示位置在产品详情描述的上方<a>详情视频功能介绍</a></p>
          <p>3、点击右下方可直接为当前商品添加“在线定制”模型，展示位置在产品主图区域<a>详情功能介紹</a></p>

          <h4>选用主图视频</h4>
          <div class="video-body">
            <el-icon :size="30" color="#dadde2">
              <VideoPlay />
            </el-icon>
          </div>

          <h4>重选详情视频</h4>
          <div class="video-body">
            <el-icon :size="30" color="#dadde2">
              <VideoPlay />
            </el-icon>
          </div>

        </div>
      </div>
      <!-- 提交按钮 -->
      <div class="submit-box">
        <el-button type="primary" round>提交</el-button>
      </div>
    </div>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import { ArrowDown, Search, Edit, VideoPlay } from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
import { PageFace, FormFace, page as baseinfoPage, update as baseinfoUpdate, del as baseinfoDelete, count as baseinfoCount } from '@/api/B2B/baseinfo/index'
import { get, page as groupPage } from '@/api/B2B/group/index'
import { ElNotification } from 'element-plus'

import basicForm from '../productPublish/components/basicForm.vue'
import transactionForm from '../productPublish/components/transactionForm.vue'

import { setProductType, uploadFormData } from '../productPublish/utils/setProductType'
const router = useRouter()

interface Tree {
  id: string
  label: string
  children?: Tree[]
}
const ruleFormRef = ref<FormInstance>()
const dialogVisible = ref(false)

const countNum = computed(() => {
  return arr => {
    return arr.reduce((itc, itv) => itc.count * 1 + itv.count * 1)
  }
})
// 通过分组id查询分组名称
const getGroupName = async (item: any) => {
  if (!item.productGroup) {
    return
  }
  const res = await get({ id: item.productGroup })
  if (res) {
    item.productGroupName = res.name
  } else {
    item.productGroupName = ''
  }
}

const selectedRows = ref<FormFace[]>([])
const tableSelectionChange = (val: any) => {
  console.log(val)
  selectedRows.value = val;
}

const productForm = ref({});
const upadteP = (row: any) => {
  dialogVisible.value = true
  const p = setProductType(row)
  productForm.value = {
    ...p.value
  }
}

// 修改信息并提交
const submitForm = () => {
  const formFace = uploadFormData(productForm)

  baseinfoUpdate(formFace).then(() => {
    ElNotification({
      title: '成功',
      message: '修改成功',
      type: 'success'
    })
    dialogVisible.value = false
    // 刷新表格
    handlerSearch()
  })
}

const videoDialogVisible = ref(false)
const upadteVideo = () => {
  videoDialogVisible.value = true
}
const titleList = [
  {
    title: '商品任务',
    text: '只能批量处理',
    img: 'data:image/png;base64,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'
  },
  {
    title: '营销信息状态',
    text: '有曝光品问题处理',
    img: 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0nMjgnIGhlaWdodD0nMjgnIHhtbG5zPSdodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2Zyc+PGcgc3Ryb2tlPScjNjg5NkZDJyBmaWxsPScjQzlEOUZFJz48cGF0aCBkPSdNMTQgMUM2Ljg1IDEgMSA2Ljg1IDEgMTRzNS44NSAxMyAxMyAxMyAxMy01Ljg1IDEzLTEzUzIxLjE1IDEgMTQgMXptOC4xMjUgMTIuMTg4Yy0uMTYzLTEuMy0uNDg4LTIuNDM4LTEuMTM3LTMuNDEzbDIuNDM3LTEuOTVjLjk3NSAxLjQ2MiAxLjYyNSAzLjQxMyAxLjc4NyA1LjM2MmgtMy4wODd6bS02LjgyNS0xLjNjLS4xNjMgMC0uMzI1LS4xNjMtLjQ4OC0uMTYzVjcuNWMxLjQ2My4xNjIgMi45MjYuODEzIDMuOSAxLjk1TDE1LjMgMTEuODg4em0tMi4xMTMtLjE2M2MtLjY1LjE2Mi0xLjMuODEzLTEuNDYyIDEuNDYzSDcuNjYyYy4zMjUtMi45MjYgMi43NjMtNS4zNjMgNS41MjYtNS42ODh2NC4yMjV6bS0xLjQ2MiAzLjA4OGMuMTYyLjY1LjgxMyAxLjMgMS40NjMgMS40NjJ2NC4wNjJhNi4yMjQgNi4yMjQgMCAwMS01LjUyNi01LjUyNGg0LjA2M3ptNC43MTMtMS42MjZsMy4yNS0yLjQzN2MuNDg3LjY1LjgxMiAxLjQ2My44MTIgMi40MzhoLTQuMDYzem02LjE3NS02LjY2MmwtMi42IDEuOTVjLTEuMy0xLjQ2Mi0zLjA4OC0yLjI3NS01LjItMi42di0zLjI1YzMuMDg3LjE2MyA1Ljg1IDEuNDYyIDcuOCAzLjl6bS05LjQyNS0zLjl2My4yNWMtMy45LjQ4Ny02LjgyNiAzLjQxMi03LjE1IDcuMzEzaC0zLjI1QzMuMTEzIDcuNSA3LjUgMy4xMTMgMTMuMTg4IDIuNjI0em0tMTAuNCAxMi4xODhoMy4yNWMuMzI0IDMuOSAzLjQxMiA2LjgyNCA3LjE1IDcuMTV2My4yNWMtNS42ODgtLjE2My05LjkxMy00LjcxMy0xMC40LTEwLjR6bTEyLjAyNCAxMC41NjJ2LTMuMjVjLjQ4OCAwIDEuMy0uMTYzIDEuOTUtLjQ4OC0uNDg3LS4zMjUtLjgxMi0uODEyLS45NzUtMS40NjItLjMyNS4xNjItLjY1LjE2Mi0uOTc1LjE2MnYtNC4wNjJjLjY1LS4zMjUgMS4zLS44MTMgMS40NjMtMS40NjNoNC4wNjJjMCAuNDg4LS4xNjIuOTc1LS4zMjUgMS4zLjQ4OC4xNjMuOTc2LjY1IDEuMyAxLjEzOC4zMjUtLjgxMy40ODgtMS4zLjY1LTIuMjc1aDMuMjVjLS4xNjIgNS41MjUtNC43MTIgOS45MTItMTAuNCAxMC40eicvPjxwYXRoIGQ9J00xNy4yNSAxOS4wMzhhMS42MjUgMS42MjUgMCAxMDMuMjUgMCAxLjYyNSAxLjYyNSAwIDAwLTMuMjUgMHonLz48L2c+PC9zdmc+'
  },
  {
    title: '出口信息状态',
    text: '提升产品效果',
    img: 'data:image/png;base64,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'
  },
  {
    title: '品牌检索效果',
    text: '品牌查询',
    img: 'data:image/png;base64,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'
  }
]


const actionMenuList = [
  {
    id: '1',
    title: '样品服务设置'
  },
  {
    id: '2',
    title: '发布类似产品'
  },
  {
    id: '3',
    title: '修改规格信息'
  },
  {
    id: '4',
    title: '修改产品库存'
  },
  {
    id: '5',
    title: '设置国际/地区偏好'
  },
  {
    id: '6',
    title: '设置私密权限'
  },
  {
    id: '7',
    title: '分享'
  },
  {
    id: '8',
    title: '删除'
  }
]

const checkItem = (id: string, row: FormFace) => {
  if (id === '1') {
    router.push('/b2b/productPublish?id=' + row.id)
  }
  if (id === '2') {
    router.push('/b2b/productPublish?id=' + row.id)
  }
  if (id === '3') {
    // 弹窗修改
    dialogVisible.value = true
    const p = setProductType(row)
    productForm.value = {
      ...p.value
    }
  }
  if (id === '4') {
    router.push('/b2b/productPublish?id=' + row.id)
  }
  if (id === '5') {
    router.push('/b2b/productPublish?id=' + row.id)
  }
  if (id === '6') {
    router.push('/b2b/productPublish?id=' + row.id)
  }
}

const formSize = 'default'
const language = [
  { label: '全球市场（推荐）', value: '' },
  { label: '西语市场', value: '西语市场' },
  { label: '日语市场', value: '日语市场' },
  { label: '法语市场', value: '法语市场' },
  { label: '葡语市场', value: '葡语市场' },
  { label: '俄语市场', value: '俄语市场' },
  { label: '德语市场', value: '德语市场' },
  { label: '意大利语市场', value: '意大利语市场' },
  { label: '阿语市场', value: '阿语市场' },
  { label: '土耳其语市场', value: '土耳其语市场' },
  { label: '韩语市场', value: '韩语市场' },
  { label: '越南语市场', value: '越南语市场' }
]
const rules = reactive<FormRules<PageFace>>({})
const ruleForm = reactive<PageFace>({
  pageNo: 1,
  pageSize: 5,
  productGroup: '',
  productName: '',
  model: '', // 型号
  marketingStatus: 4, // 营销信息状态
  status: 5, // 出口信息状态
  productCategory: language[0].value,
  sort:true 
})

// data
const marketingList = ref([
  { name: '全部', num: 0, id: 4 },
  { name: '审核通过', num: 0, id: 2 },
  { name: '审核不通过', num: 0, id: 3 },
  { name: '审核中', num: 0, id: 1 },
  { name: '草稿', num: 0, id: 0 }
])
const outList: { name: string; id: number }[] = [
  { name: '全部', id: 5 },
  { name: '审核通过', id: 2 },
  { name: '审核待通过', id: 6 },
  { name: '待补充资料', id: 3 },
  { name: '审核中', id: 1 },
  { name: '审核拒绝', id: 4 },
  { name: '已失效', id: 0 }
]

const total = ref(0)
const tableData = ref<PageFace[]>([])
async function loadTable() {
  const res = await baseinfoPage(ruleForm)

  for (const item of res.list) {
    if (item.productSpecificationsImg) {
      item.productSpecificationsImg = item.productSpecificationsImg.split(',')[0]
    }

    await getGroupName(item);
  }

  tableData.value = res.list
  total.value = res?.total || 0


}
const handlerSearch = () => {
  ruleForm.pageNo = 1
  loadTable()
}

// getCount
const getCount = async () => {
  const res = await baseinfoCount()
  let newArr = res.filter(itc => itc.id != 4)
  let allCount = 0
  newArr.forEach(item => {
    marketingList.value.forEach(i => {
      if (i.id === item.marketing_status) {
        i.num = item.count
        allCount += item.count
      }
    })
  })
  marketingList.value[0].num = allCount
}

const treeProps = ref({
  label: 'name',
  children: 'children',
  value: 'id'
})

const treeData = ref<Tree[]>([])
const getGroupList = async () => {
  const res = await groupPage({ pageNo: 1, pageSize: 100})
  treeData.value = res
}

const delProduct = async () => {
  if (!selectedRows.value.length) {
    ElNotification({
      title: '请至少选择一个产品',
      type: 'warning'
    })
    return
  }
  await Promise.all(selectedRows.value.map(row => baseinfoDelete({ id: row.id })));
  ElNotification({
    title: `删除成功`,
    type: 'success'
  });
  loadTable()
  getCount()
}

const toGrounding = async (type: number) => {
  if (!selectedRows.value.length) {
    ElNotification({
      title: '请至少选择一个产品',
      type: 'warning'
    })
    return
  }
  await Promise.all(selectedRows.value.map(row => baseinfoUpdate({ id: row.id, groundingFlag: type })));

  ElNotification({
    title: `${type === 1 ? '上架成功' : '下架成功'}`,
    type: 'success'
  });
  loadTable()
}

const refresh = () => {
  loadTable()
  getGroupList()
  getCount()
}

const handleNodeClick = async (data: any) => {
  if (!selectedRows.value.length) {
    ElNotification({
      title: '请至少选择一个产品',
      type: 'warning'
    })
    return
  }
  console.log(data)

  await Promise.all(selectedRows.value.map(row => baseinfoUpdate({ id: row.id, productGroup: data.id })));

  ElNotification({
    title: `修改成功!`,
    type: 'success'
  });
  loadTable()
}

// clearSearch
const clearSearch = () => {
  ruleForm.productGroup = ''
  ruleForm.productName = ''
  ruleForm.model = ''
  ruleForm.marketingStatus = 4
  ruleForm.status = 5
  handlerSearch()
}


const marketingActive = (item) => {
  ruleForm.marketingStatus = item.id
  handlerSearch()
}
const statusActive = (item) => {
  ruleForm.status = item.id
  handlerSearch()
}
onMounted(() => {
  // 初始化数据
  loadTable()
  getGroupList();
  getCount()
})
</script>

<style scoped lang="less">
.product-manage {
  width: 100%;
  box-sizing: border-box;
  padding: 0 29px;

  .product-manage-top {
    width: 100%;
    box-sizing: border-box;
    padding: 30px;

    .alert {
      box-sizing: border-box;
      padding: 13px;
      width: 100%;
      display: flex;
      background-color: #e5f2fe;
      font-size: 12px;
      color: #666;

      p {
        margin: 0;
      }

      .imgs {
        width: 20px;

        img {
          width: 100%;
        }
      }
    }

    .product-header {
      width: 100%;
      height: 80px;
      display: flex;
      justify-content: space-between;
      align-items: center;

      .product-left {
        label {
          font-size: 14px;
          color: #999;
          padding-right: 15px;
        }
      }
    }

    .list-card {
      width: 100%;
      height: 90px;
      box-sizing: border-box;
      padding: 20px 0;
      display: flex;
      align-items: center;
      background-color: #fff;

      .list-item {
        width: 25%;
        height: 50px;
        display: flex;
        justify-content: center;
        align-items: center;

        border-right: 1px solid #999;

        &:nth-last-of-type(1) {
          border-right: none;
        }

        .list-item-box {
          display: flex;
          align-items: center;
          justify-content: center;

          .list-item-right {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            font-size: 16px;
            padding-left: 15px;

            .title-box {
              display: flex;

              .title {
                color: blue;
              }

              .num {
                color: #333;

                margin-left: 30px;
              }
            }

            .desc {
              color: #999;
            }
          }
        }
      }
    }
  }

  .search-box {
    box-sizing: border-box;
    width: 100%;
    padding: 0 30px;

    .search-item-box {
      width: 100%;
      background-color: #fff;
      box-sizing: border-box;
      height: 124px;
      padding: 20px 10px 20px 20px;

      .marketing-state {
        font-size: 12px;
        font-weight: 300;
        display: flex;

        .label {
          color: #999;
        }

        .content {
          color: #666;

          span {
            cursor: pointer;
            padding: 0 16px;

            &:nth-of-type(2) {
              border-left: 1px solid #666;
            }
          }
        }
      }

      .out-state {
        font-size: 12px;
        font-weight: 300;
        display: flex;
        margin: 10px 0;

        .label {
          color: #999;
        }

        .content {
          color: #666;

          span {
            padding: 0 16px;
            cursor: pointer;

            border-right: 1px solid #666;

            &:last-of-type {
              border-right: none;
            }
          }
        }
      }

      .search {
        .seach-btn {
          :deep(.el-button) {
            padding: 4px 25px;

            &:last-of-type {
              padding: 4px 0;
            }
          }
        }
      }

      .active {
        color: #409eff;
      }
    }
  }

  .search-table {
    margin-top: 15px;
    box-sizing: border-box;
    width: 100%;
    padding: 0 30px;

    .search-table-box {
      .header-title {
        width: 100%;
        height: 31px;
        display: flex;
        justify-content: space-between;
        align-items: flex-end;
        font-size: 12px;

        .left-title {
          width: 100px;
          display: flex;
          justify-content: center;
          line-height: 31px;
          color: #1047f5;
          border-bottom: 1px solid #1047f5;
        }

        .right-setting {
          span {
            &:nth-of-type(1) {
              color: #666;
            }

            &:nth-of-type(2) {
              color: #1047f5;
            }
          }
        }
      }

      .table {
        width: 100%;

        :deep(.el-table td.el-table__cell, .el-table th.el-table__cell.is-leaf) {
          border-top: 10px solid #f5f7fa;
        }

        .action-header {
          width: 100%;
          display: flex;
          justify-content: space-between;
          align-items: center;
          height: 50px;
          background: #ebecf0;

          .action-left {
            display: flex;
            align-items: center;

            .checkbox-box {
              width: 42px;
              text-align: center;
            }

            :deep(.el-dropdown) {
              margin: 0 12px;
            }
          }

          .action-right {
            padding: 0 20px;

            span {
              font-size: 20px;

              &:nth-of-type(1) {
                color: rgb(42, 81, 245);
              }

              &:nth-of-type(2) {
                color: #999;
              }
            }
          }
        }

        .marketing-box {
          display: flex;
          align-items: center;

          .img {
            width: 75px;
            height: 50px;

            img {
              width: 100%;
              height: 100%;
              object-fit: contain;
            }
          }

          .content {
            padding-left: 10px;

            >div {
              font-size: 12px;
              height: 18px;
              font-weight: 300;
            }

            .title {
              color: #666;
            }

            .tags {
              :deep(.el-tag) {
                color: #fff;
                height: 18px;
              }
            }

            .ids,
            .group {
              color: #999;
            }
          }
        }
      }

      .pagination-box {
        height: 57px;
        width: 100%;
        display: flex;
        justify-content: flex-end;
        align-items: center;
        padding-top: 30px;
        position: relative;

        :deep(.el-pagination__sizes) {
          position: absolute;
          left: 0;
          top: 50%;
          transform: translateY(-50%);
        }
      }
    }
  }
}

.diabody {
  max-height: 550px;
  overflow-y: auto;
  padding: 0 20px;
  padding-bottom: 20px;
  box-sizing: border-box;

  .box-item {
    padding: 0 20px;
    margin-top: 20px;
    color: #333;
    background: #fff;
    border-radius: 0;
    border-radius: 6px;
    box-shadow: 2px 2px 14px 0 rgb(0 0 0 / 10%);
    box-sizing: border-box;
  }

  .submit-box {
    display: flex;
    justify-content: center;
    margin-top: 20px;
  }

  .video-body {
    width: 150px;
    height: 112px;
    display: flex;
    justify-content: center;
    align-items: center;
    background: #f5f7fa;
    border-radius: 6px;
  }

  .flex {
    display: flex;
  }
}

a {
  color: #5584ff;
  cursor: pointer;

  &:hover {
    color: #5584ff;
    text-decoration: underline;
  }
}
</style>
