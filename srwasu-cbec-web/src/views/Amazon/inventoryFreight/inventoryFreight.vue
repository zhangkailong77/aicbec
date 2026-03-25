<template>
  <div class="freight">
    <div class="freight-header" @click="newBuilt">新建运费模板</div>
    <div class="table">
      <el-table :data="tableData" style="width: 100%" border :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }" :pager="true" :page-size="1">
        <el-table-column prop="title" label="运费模板" show-overflow-tooltip />
        <el-table-column prop="placeOfDeliveryCode" label="发货地邮编" width="120" />
        <el-table-column prop="createTime" label="更新时间" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button link class="el-btn" size="small" @click="edit(scope.row, 1)">编辑</el-button>
            <el-button link class="el-btn" size="small" @click="copyTemplate(scope.row, 1)">复制模板</el-button>
            <el-button link class="el-btn" size="small" @click="delTemplate(scope.row, 1)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="elPagination">
      <el-pagination v-model:current-page="currentPage" v-model:page-size="pageSize" prev-text="上一页" next-text="下一页" :small="small" :disabled="disabled" :background="background" layout="prev, pager, next, jumper" :total="total" @current-change="handleCurrentChange" />
    </div>

    <!-- 新建模板弹窗 -->
    <el-dialog v-model="centerDialogVisible" title="选择发货地" width="30%" align-center>
      <div class="eldialog">
        <p>根据您当前所在地 中国大陆 为必填项</p>
        <el-checkbox v-model="checkedItems" :label="item" v-for="(item, index) in items" :key="item" :checked="index === 0">{{ item }}</el-checkbox>

      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="centerDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="visibleConfiem">确认</el-button>
        </span>
      </template>
    </el-dialog>

  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from "vue"
import { ElNotification, ElMessage } from 'element-plus'
import { useRouter } from "vue-router"
import {
  templatePage,
  templateDelete,
  templateGet,
  getSellerId
} from '@/api/amazon/index.ts'

const checkedItems = ref([]);
const items = ['中国大陆']; // 假设这是你的选项数据


const router = useRouter()

const centerDialogVisible = ref(false)
// const checked = ref(true)
const tableData = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const small = ref(false)
const background = ref(false)
const disabled = ref(false)
const total = ref()

async function init(val) {
  //模板列表
  const result = await templatePage({
    pageNo: val || currentPage.value,
    pageSize: pageSize.value,
    sellerId: getSellerId()
  })
  tableData.value = result.list
  total.value = result.total
}

onMounted(() => {
  init('')
})

const handleCurrentChange = async (val: number) => {
  init(val)
}

//编辑运费模板
const edit = async (e) => {
  router.push({
    path: '/amazon/inventoryTemplate',
    query: { id: e.id }
  })
}

//复制运费模板
const copyTemplate = async (e) => {
  router.push({
    path: '/amazon/inventoryTemplate',
    query: {
      id: e.id,
      type: 'copy'
    }
  })

  // /amazon/inventoryTemplate?id=1
}

//删除运费模板
const delTemplate = async (e) => {
  const result = await templateDelete({ id: e.id })
  if (result) {
    ElMessage.success({ message: '操作成功' })
   await init('')
  }
}

//新建运费模板
const newBuilt = () => {
  // console.log(checked.value)
  centerDialogVisible.value = true
}

//新建运费模板确认
const visibleConfiem = () => {
  if (checkedItems.value.length == 0) {
    ElNotification({
      title: '请选择发货地',
      type: 'error',
    })
    return
  }
  router.push({
    path: '/amazon/inventoryTemplate',
    query: { area: checkedItems.value[0] }
  })
 
}

</script>

<style scoped >
.freight {
  padding: 20px 80px 0;
}

.freight-header {
  width: 120px;
  height: 35px;
  font-size: 12px;
  line-height: 35px;
  color: #fff;
  text-align: center;
  cursor: pointer;
  background: #00a5be;
  border-radius: 100px;
}

.table {
  width: 100%;
  margin-top: 30px;
}

.el-btn ::v-deep {
  color: #ff6e01;
}

.elPagination {
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: center;
  margin-top: 30px;
}
</style>