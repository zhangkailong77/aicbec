<template>
  <div class="table-view">
    <el-table :data="tableData" border style="width: 100%">
      <el-table-column prop="couponName" label="优惠券名称" width="200">
        <template #default="{ row }">
          <div class="coupon-name">
            <p class="name-text">{{ row.couponName }}</p>
            <p class="id-text">ID:{{ row.couponId }}</p>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="activeTime" label="活动时间（从领取开始计算）" >
        <template #default="{ row }">
          <div class="active-time">
            <p class="name-text">
              <span class="c-#999 p-r-8px">从</span>
              <span class="c-#000000A6">{{ row.activeTime[0] }}</span>
            </p>
            <p class="id-text">
              <span class="c-#999 p-r-8px">到</span>
              <span class="c-#000000A6">{{ row.activeTime[1] }}</span>
            </p>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="applicableScope" label="适用范围" />
      <el-table-column prop="received" label="已领取" />
      <el-table-column prop="couponType" label="优惠券类型" />
      <el-table-column prop="couponDetail" label="优惠详情">
        <template #default="{ row }">
          <div class="coupon-detail">
            <p class="c-#000000A6">优惠为: ฿{{ row.couponMoney }}</p>
            <p class="c-#858b9c">当订单金额大于等于: ฿{{ row.couponOrder }}</p>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template #default>
          <el-space direction="vertical" alignment="start">
            <el-link :underline="false" type="primary">编辑</el-link>
            <el-link :underline="false" type="primary">复制</el-link>
            <el-link :underline="false" type="primary">暂停</el-link>
            <el-link :underline="false" type="primary">分享链接</el-link>
          </el-space>
        </template>
      </el-table-column>
    </el-table>
    <footer class="pagination-box">
      <el-pagination background layout="total, sizes, prev, pager, next" :total="total" :page-sizes="pageSize" />
    </footer>
  </div>
</template>

<script setup lang="ts">
const total = ref(3)
const pageSize = [10,20,30]
const tableData = [
  {
    id: 1,
    couponName: '店铺粉丝券 2024-02-05 14:46:38',
    couponId: '900000024308733',
    activeTime: ['2024-02-05 15:01:39', '2024-07-31 14:46:39'],
    applicableScope: '全店商品',
    received: '95/1000',
    couponType: '店铺粉丝券',
    couponMoney: '10.00',
    couponOrder: '1.00'
  },
  {
    id: 2,
    couponName: '店铺粉丝券 2024-02-05 14:46:38',
    couponId: '900000024308733',
    activeTime: ['2024-02-05 15:01:39', '2024-07-31 14:46:39'],
    applicableScope: '全店商品',
    received: '632/1500',
    couponType: '优惠券',
    couponMoney: '70.00',
    couponOrder: '1,599.00'
  },
  {
    id: 3,
    couponName: '店铺粉丝券 2024-02-05 14:46:38',
    couponId: '900000024308733',
    activeTime: ['2024-02-05 15:01:39', '2024-07-31 14:46:39'],
    applicableScope: '全店商品',
    received: '2786/3000',
    couponType: '店铺新客券',
    couponMoney: '20.00',
    couponOrder: '299.00'
  }
]
total.value = tableData.length
</script>

<style lang="scss" scoped>
p {
  padding: 0;
  margin: 0;
}

.table-view {
  .pagination-box{
    margin-top: 12px;
  }

  :deep(.el-table--border th.el-table__cell){
    padding: 12px 16px;
    overflow: hidden;
    font-weight: 700;
    color: rgb(0 0 0 / 65%);
    text-align: left;
    text-overflow: ellipsis;
    background: #f9fbfe;
    border-right: 1px solid #eee;
    border-bottom: 1px solid #eee;
  }

  :deep(.el-table){
    border-top-right-radius: 8px;
    border-top-left-radius: 8px;
    
  }

  .coupon-name {
    overflow: hidden;
    text-overflow: ellipsis;

    .name-text {
      color: rgb(0 0 0 / 65%);
    }

    .id-text {
      color: rgb(133 139 156);
    }
  }

  .active-time {
    color: rgb(0 0 0 / 65%);
  
    
  }
}
</style>
