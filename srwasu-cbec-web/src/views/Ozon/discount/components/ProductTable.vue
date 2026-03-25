<template>
  <div class="product-table-container">
    <el-table
      :data="tableData"
      style="width: 100%"
      class="product-table"
      @selection-change="handleSelectionChange"
      :reserve-selection="true"
      row-key="id"
    >
      <el-table-column
        type="selection"
        width="60"
        align="center"
      >
        <template #header>
          <el-checkbox />
        </template>
      </el-table-column>
      <el-table-column label="照片" width="100" align="center">
        <template #default="scope">
          <el-image
            style="width: 50px; height: 50px"
            :src="
              scope.row.img ||
              'https://ir-2.ozonstatic.cn/s3/multimedia-1-l/7240855629.jpg'
            "
          />
        </template>
      </el-table-column>
      <el-table-column label="货号、Ozon ID" width="150" prop="offerId">
        <template #default="scope">
          <span>{{ scope.row.offerId }}</span>
        </template>
      </el-table-column>
      <el-table-column label="名称、类别" width="300" prop="productName">
        <template #default="scope">
          <span>{{ scope.row.productName }}</span>
        </template>
      </el-table-column>
      <el-table-column label="折扣前价格、当前价格、最低价格" width="160" align="right">
        <template #default="scope">
          <div class="price-column">
            <span class="old-price">{{ scope.row.price || '-' }}</span>
            <span class="current-price">{{ scope.row.price || '-' }}</span>
            <span class="min-price">{{ scope.row.price || '-' }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="促销价格" width="160" align="right">
        <template #default="scope">
          <span class="discount-price">{{ scope.row.discountPrice || '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="应用促销后的折扣" width="160" align="right">
        <template #default="scope">
          <span>{{ scope.row.afterDiscount || '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="适用于其他促销活动" width="160" align="center">
        <template #default="scope">
          <span>{{ scope.row.applicableForOthers || '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="在Ozon仓库/卖家" width="175" align="right">
        <template #default="scope">
          <span>{{ scope.row.warehouseSeller || '-' }}</span>
        </template>
      </el-table-column>
    </el-table>
    <div class="product-actions" style="float: right; margin-top: 10px">
      <el-button type="primary" @click="addSelectedProducts">添加商品</el-button>
      <el-button type="primary" @click="handleRemoveProducts">删除商品</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, defineEmits, defineProps } from 'vue'
import {
  ElTable,
  ElTableColumn,
  ElCheckbox,
  ElImage,
  ElButton,
  ElMessageBox,
  ElMessage
} from 'element-plus'
import { getProductList } from '@/api/ozon/promotion'
import { addProductsToPromotion, deleteProductsFromPromotion } from '@/api/ozon/discount'

const props = defineProps({
  promotionId: {
    type: Number,
    required: true
  }
})

const emit = defineEmits(['update:selectedProducts'])

const tableData = ref([])
const selectedProducts = ref([])

const fetchProducts = async () => {
  try {
    // 从 localStorage 中获取 TeamInfo
    const rawTeamInfo = localStorage.getItem('TeamInfo')
    if (!rawTeamInfo) {
      console.error('TeamInfo 未在 localStorage 中找到')
      ElMessage.error('TeamInfo 信息未在 localStorage 中找到')
      return
    }

    // 解析 TeamInfo
    const teamInfo = JSON.parse(rawTeamInfo)

    const response = await getProductList('', teamInfo.storeId, teamInfo.matchId)
    console.log('商品列表 API Response:', response)
    tableData.value = response.map(item => {
      return {
        id: item.id,
        offerId: item.code, // 使用代码作为货号
        productName: item.name,
        price: item.price,
        originalPrice: item.originalPrice,
        img: JSON.parse(item.imgUrl)[0], // 获取图片数组中的第一个
        discountPrice: item.price, // 如果有折扣，可以在此基础上进行计算
        // 根据需要添加更多字段
      }
    })
    console.log('商品列表:', tableData.value)
  } catch (error) {
    console.error('获取商品列表失败:', error)
    ElMessage.error('获取商品列表失败')
  }
}

const handleSelectionChange = (val) => {
  selectedProducts.value = val
  emit('update:selectedProducts', selectedProducts.value)
}

const addSelectedProducts = async () => {
  try {
    const productIds = selectedProducts.value.map((p) => p.id)
    console.log('API 请求发送的数据:', {
      promotionId: props.promotionId,
      productIds
    })

    if (!productIds.length) {
      ElMessage.error('请选择商品')
      return
    }

    // 添加团队信息获取
    const rawTeamInfo = localStorage.getItem('TeamInfo')
    if (!rawTeamInfo) {
      ElMessage.error('缺少团队信息')
      return
    }
    const teamInfo = JSON.parse(rawTeamInfo)

    // 调用API时传递正确的参数结构
    const response = await addProductsToPromotion(
      props.promotionId,
      productIds
    )

    ElMessage.success('添加成功')

  } catch (e: any) {
    console.error('添加失败:', e)
    ElMessage.error(`添加失败：${e.response?.data?.message || e.message}`)
  } finally {
    // 关闭抽屉
    // drawerVisible.value = false;
  }
}

const handleRemoveProducts = () => {
  if (selectedProducts.value.length === 0) {
    ElMessage.error('请选择要删除的商品')
    return
  }

  // 显示确认对话框
  ElMessageBox.confirm('确定要删除选中的商品吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const productIdsToRemove = selectedProducts.value.map((p) => p.id)
      console.log('API 请求发送的数据:', {
        promotionId: props.promotionId,
        productIdsToRemove
      })

      if (!productIdsToRemove.length) {
        ElMessage.error('请选择要删除的商品')
        return
      }

      // 调用API时传递正确的参数结构
      const response = await deleteProductsFromPromotion(
        props.promotionId,
        productIdsToRemove
      )

      selectedProducts.value = selectedProducts.value.filter(sp => !productIdsToRemove.includes(sp.id))
      emit('update:selectedProducts', selectedProducts.value)

      ElMessage.success('删除成功')

    } catch (e: any) {
      console.error('删除失败:', e)
      ElMessage.error(`删除失败：${e.response?.data?.message || e.message}`)
    }
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}

onMounted(() => {
  fetchProducts()
})
</script>

<style scoped>
.product-table-container {
  margin-top: 20px;
}

.product-table {
  width: 100%;
}

.product-actions {
  float: right;
  margin-top: 10px;
}

.price-column {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
}

.old-price {
  font-size: 12px;
  color: #999;
  text-decoration: line-through;
}

.current-price {
  font-weight: 500;
  color: #333;
}

.min-price {
  font-size: 12px;
  color: #f56c6c;
}
</style>