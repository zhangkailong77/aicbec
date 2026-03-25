<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-19 14:15:11
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-21 19:08:03
 * @FilePath: detail.vue
 * @Description: 营销活动
-->
<template>
  <div class="wrap-cls">
    <div class="bread-cls" style="margin-bottom: 10px">
      <div>
        <span
            v-for="(it, index) in breadTags"
            :key="index"
            :class="{ isActiveRoute: it.route !== null }"
            @click="backTo(it)"
        >
          {{ it.title }}
          <el-icon :color="'#666'" v-if="index !== breadTags?.length - 1" style="margin: 0 4px">
            <Icon icon="ep:arrow-right" :size="16"/>
          </el-icon>
        </span>
      </div>
    </div>
    <div class="box-card table-cls" style="min-height: 270px" v-if="activityData">
      <div class="ctl-btns">
        <span>活动基本信息</span>
      </div>
      <div class="text-cls">
        <div>
          <span>活动名称：{{ activityData.name }}</span>
        </div>
        <div v-if="type == 4 || type == 5">
          <span>活动使用范围：{{ activityData.useRange == 1 ? '针对店铺所有商品' : '针对店铺内指定商品' }}</span>
          <el-button v-if="activityData.useRange == 2" type="primary" size="small" link @click="showProductList">
            查看商品
          </el-button>
        </div>
        <div>
          <span>活动开始时间：{{ activityData.activeBeginTime }}</span>
        </div>
        <div>
          <span>活动结束时间：{{ activityData.activeEndTime }}</span>
        </div>
        <div v-if="type == 2">
          <span>活动店铺：<el-radio>全店铺商品</el-radio></span>
        </div>
        <div v-if="type == 2">
          <span>店铺折扣率：{{ activityData.discount }}%</span>
        </div>
        <br/><br/>
        <div v-if="type == 3">
          <div>活动商品及促销规则</div>
          <el-divider/>
          <div>
            <span
            >活动类型：{{
                activityData.activeGoodsType == 1 ? '全店铺满立减' : '商品满立减'
              }}</span>
            <el-button v-if="activityData.activeGoodsType == 2" type="primary" size="small" link @click="showProductList">
              查看商品
            </el-button>

          </div>
          <div>
            <span>选择商品：已选择全部商品</span>
          </div>
          <div>
            <span
            >满减条件：{{ activityData.condition == 1 ? '多梯度满减' : '单层级满减' }}</span
            >
          </div>
          <div>
            <span
            >满减梯度一：单笔定金金额满US$：{{ activityData.firActualPrice }}，立减US$：{{
                activityData.firDiscountPrice
              }}</span
            >
          </div>
          <div v-if="activityData.secActualPrice">
            <span
            >满减梯度二：单笔定金金额满US$：{{ activityData.secActualPrice }}，立减US$：{{
                activityData.secDiscountPrice
              }}</span
            >
          </div>
          <div v-if="activityData.thiActualPrice">
            <span
            >满减梯度三：单笔定金金额满US$：{{ activityData.thiActualPrice }}，立减US$：{{
                activityData.thiDiscountPrice
              }}</span
            >
          </div>
        </div>
        <div v-if="type == 4 || type == 5 || type == 6 || type == 7">
          <div>优惠券领取规则设置</div>
          <el-divider/>
          <div>
            <span v-if="type==4">领取条件：买家可通过领取按钮领取</span>
            <template v-if="type==5">
              <span v-if="type==5">领取条件：</span>
              <el-button type="primary" size="small" link @click="showUserList">
                查看用户
              </el-button>
            </template>
            <span v-if="type==6">领取条件：秒抢优惠券活动</span>
            <span v-if="type==7">领取条件：聚人气优惠券活动</span>
          </div>
          <div>
            <span>面额：{{ activityData.quota }}</span>
          </div>
          <div>
            <span>每人限领：{{ activityData.astrict }}</span>
          </div>
          <div>
            <span>发放总数量：{{ activityData.total }}</span>
          </div>
          <br/><br/>
          <div>优惠券使用规则设置</div>
          <el-divider/>
          <template v-if="activityData.type == 1 ||activityData.type == 2">
            <div>
            <span>使用条件：<template v-if="activityData.useConditionType == 0">不限</template><template
                v-else>
              订单金额满US${{ activityData.orderAmount }}
            </template></span>
            </div>
          </template>
          <div>
            <span>使用时间：
              <template v-if="activityData.useTimeType == 0">
                不限
              </template>
              <template v-else-if="activityData.useTimeType == 1">
                             买家领取成功时开始的{{ activityData.useDays }}天内
              </template>
              <template v-else-if="activityData.useTimeType == 2">
                              {{ activityData.validBeginTime }} - {{
                  activityData.validEndTime
                }}
              </template>


            </span>
          </div>
        </div>
      </div>
      <!-- 列表 -->
      <div class="custom-table" v-if="type == 1">
        <div class="productHead">
          <div class="table-col-1">商品名称</div>
          <div class="table-col-2">商品数</div>
          <div class="table-col-3">商品折扣率</div>
        </div>
        <!-- <el-empty description="暂无数据" v-if="list?.length == 0" /> -->
        <div class="table-body-cls">
          <div class="table-row-cls" v-for="(item, index) in couponGoodsData" :key="index">
            <div class="tr-column">
              <div class="table-col-1">{{ item.goodsName }}</div>
              <div class="table-col-2">{{ item.num }}</div>
              <div class="table-col-3">{{ item.discount }}</div>
            </div>
          </div>
        </div>
        <el-row class="row-bg">
          <Pagination
              :total="total"
              v-model:page="queryParams.pageNo"
              v-model:limit="queryParams.pageSize"
              layout="prev, pager, next, jumper, ->, total"
              @pagination="getList"
          />
        </el-row>
      </div>
    </div>
  </div>
  <el-dialog v-model="showProductListVisible" title="查看商品">
    <el-row>
      <el-table :data="couponGoodsData">
        <el-table-column label="产品图片" width="150">
          <template #default="scope">
            <div style="height: 100px">
              <img style="height: 100%;" :src="scope.row.goodsFirImg" alt=""  />

            </div>
          </template>
        </el-table-column>
        <el-table-column property="goodsName" label="产品名称" width="200"/>
        <el-table-column property="retailPrice" label="价格"/>
      </el-table>
      <el-row class="row-bg">
        <Pagination
            :total="total"
            v-model:page="queryParams.pageNo"
            v-model:limit="queryParams.pageSize"
            layout="prev, pager, next, jumper, ->, total"
            @pagination="getList"
        />
      </el-row>
    </el-row>
  </el-dialog>
  <el-dialog v-model="showUserListVisible" title="查看用户">
    <el-row>
      <el-table :data="couponUsersData">
        <el-table-column type="selection" width="55" v-if="buyerInfoAdd"/>
        <el-table-column property="cnhName" label="中文名"/>
        <el-table-column property="country" label="所在国家"/>
        <el-table-column property="city" label="所在城市"/>
        <el-table-column property="address" label="收货地址" width="200"/>
      </el-table>
      <el-row class="row-bg">
        <Pagination
            :total="usersTotal"
            v-model:page="queryUserParams.pageNo"
            v-model:limit="queryUserParams.pageSize"
            layout="prev, pager, next, jumper, ->, total"
            @pagination="getUserList"
        />
      </el-row>
    </el-row>
  </el-dialog>
</template>

<script lang="ts" setup>
import {ref, reactive, onMounted} from 'vue'
import * as AliExpressApi from '@/api/aliExpress/marketing'
import {useRouter} from 'vue-router'
import {getCouponUsers} from "@/api/aliExpress/marketing";

const {query} = useRoute() // 查询参数
const {go} = useRouter()

const pageStr = ref([
  '限时限量打折',
  '全店铺打折',
  '店铺满立减',
  '领取型优惠券活动',
  '定向发放型优惠券活动',
  '秒抢优惠券活动',
  '聚人气优惠券活动'
])
const showProductListVisible = ref(false)
const showUserListVisible = ref(false)
const breadTags = ref([
  {title: query.pageTitle, id: 1, route: null},
  {title: query.pageTitle + '详情', id: 2, route: null}
])
const type = pageStr.value.indexOf(query.pageTitle) + 1

const activityData: any = ref()
const couponGoodsData: any = ref()
const total = ref(0) // 列表的总页数

const couponUsersData: any = ref()

const usersTotal = ref(0) // 列表的总页数

const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  id: query.id,
  type: pageStr.value.indexOf(query.pageTitle) + 1
})

const queryUserParams = reactive({
  pageNo: 1,
  pageSize: 10,
  id: query.id
})
const queryActivityParams = reactive({
  pageNo: 1,
  pageSize: 10,
  id: query.id,
  type: pageStr.value.indexOf(query.pageTitle) + 1
})

/** 查询列表 */
const getList = async () => {
  try {
    const data = await AliExpressApi.getCouponGoods(queryParams)
    couponGoodsData.value = data.list
    total.value = data.total
  } finally {
  }
}
const getUserList = async () => {
  try {
    const data = await AliExpressApi.getCouponUsers(queryUserParams)
    couponUsersData.value = data.list
    usersTotal.value = data.total
  } finally {
  }
}
const getActivityGoods = async () => {
  try {
    const data = await AliExpressApi.getActivityGoods(queryActivityParams)
    couponGoodsData.value = data.list
    total.value = data.total
  } finally {
  }
}

/** 初始化 **/
onMounted(async () => {
  if (type < 4) {
    activityData.value = await AliExpressApi.getActivityById(query.id)
    getActivityGoods()
  } else {
    activityData.value = await AliExpressApi.couponGet(query.id)
    getList()
    getUserList()
  }
  // console.log(activityData.value)
})

const backTo = (menu) => {
  if (menu?.route) {
    go(-1)
  }
}

const showProductList = () => {
  showProductListVisible.value = true
}
const showUserList = () => {
  showUserListVisible.value = true
}
</script>

<style scoped lang="less">
.wrap-cls {
  width: 1200px;
  margin: auto;
}

.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.box-card {
  background: #fff;
}

.pro-title {
  font-size: 18px;
  font-weight: 600;
  padding: 14px 20px;
  border-bottom: 1px solid #e6e6e6;

  > span {
    font-size: 14px;
    font-weight: 400;
    margin-left: 12px;

    > span {
      color: red;
    }
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.ctl-btns {
  display: flex;
  justify-content: space-between;
  padding: 14px 0;

  > span {
    color: #000;
    font-weight: bold;
  }

  > div {
    span {
      display: inline-block;
      font-size: 14px;
      text-align: center;
      margin-right: 18px;
      width: 88px;
      height: 32px;
      line-height: 32px;
      background: #ff5a59;
      border-radius: 5px;
      color: #fff;
      text-align: center;
      cursor: pointer;
    }
  }
}

:deep(.el-card__body) {
  padding: 0;
}

:deep(.el-table__header) {
  background: #f6f8fa;
}

:deep(.el-table th.el-table__cell) {
  background-color: #f6f8fa;
  color: #000;
}

:deep(.el-table tr) {
  color: #000;
}

:deep(.el-card) {
  border: none;
}

.star-cls {
  color: red;
  display: inline-block;
  margin: 0 4px;
}

.f-cls {
  display: flex;
  justify-content: center;
}

.head_cp {
  width: 400px;
  margin-left: 10px;
  display: flex;

  img {
    width: 90px;
    margin-left: 20px;
  }

  .cp_describe {
    font-size: 12px;
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;

    > span {
      color: #666;
    }

    > span:first-child {
      color: #000;
      font-weight: 500;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      word-wrap: break-word;
    }
  }
}

// 自定义表格
.custom-table {
  .productHead {
    font-weight: bold;
    overflow: hidden;
    font-size: 14px;
    display: flex;
    padding: 12px;
    background: #f6f8fa;
    margin-top: 12px;
    justify-content: space-between;

    > div {
      flex-shrink: 0;
      display: flex;
      align-items: center;
    }
  }

  .table-body-cls {
    .table-row-cls {
      border-bottom: 1px solid #f2f2f2;
      padding: 10px 0 15px;
    }

    .tr-column {
      display: flex;
      justify-content: space-between;
      font-size: 14px;

      > div {
        flex-shrink: 0;
        display: flex;
        align-items: center;
      }
    }

    .tr-info {
      display: flex;
      align-items: center;
      margin: 10px 0 10px;
      font-size: 14px;

      > div {
        margin-left: 30px;
        color: #666;
      }
    }
  }

  .table-col-1 {
    width: 30%;
  }

  .table-col-2,
  .table-col-3 {
    width: 10%;
  }

  .table-col-4 {
    width: 15%;
  }

  .table-col-5 {
    width: 10%;
  }

  .table-col-6 {
    width: 10%;
  }

  .detail-cls {
    font-weight: bold;

    > span {
      cursor: pointer;
      color: var(--el-color-primary);
    }

    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: flex-start !important;
  }
}

.bread-cls {
  padding: 10px 10px;
  display: flex;
  font-size: 14px;
  align-items: center;

  > div > span {
    display: inline-flex;
    align-items: center;
    font-size: 14px;
  }
}

.isActiveRoute {
  font-weight: bold;
  cursor: pointer;

  &:hover {
    color: var(--el-color-primary);
  }
}

.title-line {
  font-size: 16px;
  background: #f6f8fa;
  padding: 10px;
  margin-top: 16px;
  margin-bottom: 10px;
  font-weight: bold;
}

.text-cls {
  // color: #363636;
  margin: 10px 0 0 10px;

  > div {
    padding: 5px 0;
    font-size: 14px;
  }
}
</style>
