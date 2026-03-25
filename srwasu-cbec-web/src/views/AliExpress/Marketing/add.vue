<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-19 14:15:11
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-02-29 17:22:19
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\Marketing\add.vue
 * @Description: 创建营销活动和优惠券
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
    <div class="box-card table-cls" style="min-height: 270px">
      <div class="ctl-btns">
        <span>活动基本信息</span>
        <el-button type="primary" @click="submitForm(ruleFormRef)" v-if="type < 4">确认</el-button>
        <el-button type="primary" @click="submitForm2(ruleFormRef2)" v-if="type > 3"
        >确认
        </el-button
        >
      </div>
      <div class="text-cls" v-if="type == 1">
        <el-row>
          <el-col :span="14">
            <el-form
                ref="ruleFormRef"
                :model="ruleForm"
                :rules="rules"
                label-width="120px"
                class="demo-ruleForm"
                status-icon
            >
              <el-form-item label="活动名称" prop="name">
                <el-input v-model="ruleForm.name" style="width: 300px"/>
              </el-form-item>
              <el-form-item label="活动开始时间" prop="activeBeginTime">
                <el-date-picker
                    v-model="ruleForm.activeBeginTime"
                    type="datetime"
                    placeholder="选择开始时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="活动结束时间" prop="activeEndTime">
                <el-date-picker
                    v-model="ruleForm.activeEndTime"
                    type="datetime"
                    placeholder="选择结束时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="选择活动商品">
                <el-button type="primary" size="small" @click="dialogTableVisible = true"
                >添加
                </el-button
                >
                <el-button type="danger" link size="small" @click="deleteTableFun">删除</el-button>
              </el-form-item>
              <el-table
                  :data="gridDataSel"
                  @selection-change="handleSelectionChangeSel"
                  v-if="gridDataSel.length > 0"
              >
                <el-table-column type="selection" width="55"/>
                <el-table-column property="title" label="产品名称" width="200"/>
                <el-table-column label="商品数" width="150">
                  <template #default="scope">
                    <el-input class="pinput" v-model="scope.row.num" type="number" width="300"/>
                  </template>
                </el-table-column>
                <el-table-column label="商品折扣率" width="150">
                  <template #default="scope">
                    <el-input class="pinput" v-model="scope.row.discount"/>
                    %
                  </template>
                </el-table-column>
              </el-table>
            </el-form>
          </el-col>
        </el-row>
      </div>
      <div class="text-cls" v-if="type == 2">
        <el-row>
          <el-col :span="14">
            <el-form
                ref="ruleFormRef"
                :model="ruleForm"
                :rules="rules"
                label-width="120px"
                class="demo-ruleForm"
                status-icon
            >
              <el-form-item label="活动名称" prop="name">
                <el-input v-model="ruleForm.name" style="width: 300px"/>
              </el-form-item>
              <el-form-item label="活动开始时间" prop="activeBeginTime">
                <el-date-picker
                    v-model="ruleForm.activeBeginTime"
                    type="datetime"
                    placeholder="选择开始时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="活动结束时间" prop="activeEndTime">
                <el-date-picker
                    v-model="ruleForm.activeEndTime"
                    type="datetime"
                    placeholder="选择结束时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="活动店铺">
                <el-radio>全店铺商品</el-radio>
              </el-form-item>
              <el-form-item label="店铺折扣率" prop="discount">
                <el-input-number
v-model="ruleForm.discount" :precision="2"  :min="1"
                                 style="width: 180px;"
                                 size="large"/>
                %
              </el-form-item>
            </el-form>
          </el-col>
        </el-row>
      </div>
      <div class="text-cls" v-if="type == 3">
        <div>活动基本信息</div>
        <el-divider/>
        <el-row>
          <el-col :span="14">
            <el-form
                ref="ruleFormRef"
                :model="ruleForm"
                :rules="rules"
                label-width="120px"
                class="demo-ruleForm"
                status-icon
            >
              <el-form-item label="活动名称" prop="name">
                <el-input v-model="ruleForm.name" style="width: 300px"/>
              </el-form-item>
              <el-form-item label="活动开始时间" prop="activeBeginTime">
                <el-date-picker
                    v-model="ruleForm.activeBeginTime"
                    type="datetime"
                    placeholder="选择开始时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="活动结束时间" prop="activeEndTime">
                <el-date-picker
                    v-model="ruleForm.activeEndTime"
                    type="datetime"
                    placeholder="选择结束时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>

              <br/>
              <div>活动商品及促销规则</div>
              <el-divider/>
              <el-form-item label="活动类型" prop="resource">
                <el-radio-group v-model="ruleForm.activeGoodsType">
                  <el-radio :label="1">全店铺满立减</el-radio>
                  <el-radio :label="2">商品满立减</el-radio>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="选择商品" v-if="ruleForm.activeGoodsType == 1"> 已选择全部商品</el-form-item>
              <el-form-item label="选择商品" v-if="ruleForm.activeGoodsType == 2">
                <el-button type="danger" @click="addProducts"
                >添加商品
                </el-button>
                <el-button type="primary" @click="showProductList">查看商品</el-button>
              </el-form-item>
              <el-form-item label="满减条件">
                <el-radio-group v-model="ruleForm.condition" @change="conditionChange">
                  <el-radio :label="1">多梯度满减</el-radio>
                  <el-radio :label="2">单层级满减</el-radio>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="满减梯度一：">
                <div class="rowItem">
                  <span>单笔定金金额满US$：</span>
                  <el-input
                      v-model="ruleForm.firActualPrice"
                      style="width: 100px; font-size: 12px; margin-right: 30px"
                      size="large"
                  />
                  <span>立减US$：</span>
                  <el-input
                      v-model="ruleForm.firDiscountPrice"
                      style="width: 100px; font-size: 12px"
                      size="large"
                  />
                </div>
              </el-form-item>
              <template v-if="ruleForm.condition != 2">
                <el-form-item label="满减梯度二：">
                  <div class="rowItem">
                    <span>单笔定金金额满US$：</span>
                    <el-input
                        v-model="ruleForm.secActualPrice"
                        style="width: 100px; font-size: 12px; margin-right: 30px"
                        size="large"
                    />
                    <span>立减US$：</span>
                    <el-input
                        v-model="ruleForm.secDiscountPrice"
                        style="width: 100px; font-size: 12px"
                        size="large"
                    />
                  </div>
                </el-form-item>
                <el-form-item label="满减梯度三：">
                  <div class="rowItem">
                    <span>单笔定金金额满US$：</span>
                    <el-input
                        v-model="ruleForm.thiActualPrice"
                        style="width: 100px; font-size: 12px; margin-right: 30px"
                        size="large"
                    />
                    <span>立减US$：</span>
                    <el-input
                        v-model="ruleForm.thiDiscountPrice"
                        style="width: 100px; font-size: 12px"
                        size="large"
                    />
                  </div>
                </el-form-item>
              </template>
            </el-form>
          </el-col>
        </el-row>
      </div>

      <div v-if="type == 4">
        <el-row>
          <el-col :span="14">
            <el-form
                ref="ruleFormRef2"
                :model="ruleForm2"
                :rules="rules2"
                label-width="120px"
                class="demo-ruleForm"
                status-icon
            >
              <el-form-item label="活动名称" prop="name">
                <el-input v-model="ruleForm2.name" style="width: 300px"/>
              </el-form-item>
              <el-form-item label="活动使用范围" prop="resource">
                <el-radio-group v-model="ruleForm2.useRange">
                  <el-radio :label="1">针对店铺内所有商品</el-radio>
                  <el-radio :label="2">针对店铺内定向商品</el-radio>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="选择活动商品" v-if="ruleForm2.useRange == 2">
                <el-button type="danger" @click="addProducts"
                >添加商品
                </el-button>
                <el-button type="primary" @click="showProductList">查看商品</el-button>
              </el-form-item>
              <el-form-item label="活动开始时间" prop="activeBeginTime">
                <el-date-picker
                    v-model="ruleForm2.activeBeginTime"
                    type="datetime"
                    placeholder="选择开始时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="活动结束时间" prop="activeEndTime">
                <el-date-picker
                    v-model="ruleForm2.activeEndTime"
                    type="datetime"
                    placeholder="选择结束时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>

              <br/>
              <div>优惠券领取规则设置</div>
              <el-divider/>
              <el-form-item label="领取条件" prop="resource">
                <el-radio-group>
                  <el-radio>买家可通过领取按钮领取</el-radio>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="面额 US$" prop="quota">
                <el-input-number
v-model="ruleForm2.quota" :precision="2" :step="1" :min="0.01"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>
              <el-form-item label="每人限领" prop="astrict">
                <el-input-number
v-model="ruleForm2.astrict" :min="1" :step="1"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>

              </el-form-item>
              <el-form-item label="发放总数量" prop="total">
                <el-input-number
v-model="ruleForm2.total" :min="1" :step="1"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>

              <br/>
              <div>优惠券使用规则设置</div>
              <el-divider/>
              <el-form-item label="使用条件" prop="resource">
                <el-radio-group v-model="ruleForm2.useConditionType">
                  <el-radio :label="0">不限</el-radio>
                  <br/>
                  <div class="rowItem">
                    <el-radio :label="1">订单金额满：US$</el-radio>
                    <el-input-number
v-model="ruleForm2.orderAmount" :precision="2" 
                                     :min="0.01"
                                     style="width: 180px; font-size: 12px"
                                     size="large"/>
                  </div>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="使用时间" prop="resource">
                <el-radio-group v-model="ruleForm2.useTimeType">
                  <div class="rowItem">
                    <el-radio :label="1">有限天数买家领取成功时开始的</el-radio>
                    <el-input-number
v-model="ruleForm2.useDays" :min="1" :step="1"
                                     style="width: 150px; font-size: 12px"
                                     size="large"/>
                    <span style="font-size: 12px">天内</span></div
                  >
                  <div class="rowItem">
                    <el-radio :label="2">指定有效期</el-radio>
                    <el-date-picker
                        v-model="ruleForm2.validBeginTime"
                        type="datetime"
                        placeholder="选择开始时间"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                    <span style="font-size: 12px">&nbsp;到&nbsp;</span>
                    <el-date-picker
                        v-model="ruleForm2.validEndTime"
                        type="datetime"
                        placeholder="选择结束时间"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                  </div>
                </el-radio-group>
              </el-form-item>
            </el-form>
          </el-col>
        </el-row>
      </div>
      <div v-if="type == 5">
        <el-row>
          <el-col :span="14">
            <el-form
                ref="ruleFormRef2"
                :model="ruleForm2"
                :rules="rules2"
                label-width="120px"
                class="demo-ruleForm"
                status-icon
            >
              <el-form-item label="活动名称" prop="name">
                <el-input v-model="ruleForm2.name" style="width: 300px"/>
              </el-form-item>
              <el-form-item label="活动使用范围" prop="resource">
                <el-radio-group v-model="ruleForm2.useRange">
                  <el-radio :label="1">针对店铺内所有商品</el-radio>
                  <el-radio :label="2">针对店铺内定向商品</el-radio>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="选择活动商品" v-if="ruleForm2.useRange == 2">
                <el-button type="danger" @click="addProducts"
                >添加商品
                </el-button>
                <el-button type="primary" @click="showProductList">查看商品</el-button>
              </el-form-item>
              <el-form-item label="活动开始时间" prop="activeBeginTime">
                <el-date-picker
                    v-model="ruleForm2.activeBeginTime"
                    type="datetime"
                    placeholder="选择开始时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="活动结束时间" prop="activeEndTime">
                <el-date-picker
                    v-model="ruleForm2.activeEndTime"
                    type="datetime"
                    placeholder="选择结束时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>

              <br/>
              <div>优惠券领取规则设置</div>
              <el-divider/>
              <el-form-item label="领取条件" prop="resource">
                <el-button type="danger" @click="addBuyerList"
                >添加用户
                </el-button>
                <el-button type="primary" @click="showBuyerList">查看列表</el-button>
              </el-form-item>
              <el-form-item label="面额 US$" prop="quota">
                <el-input-number
v-model="ruleForm2.quota" :precision="2" :step="1" :min="0.01"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>
              <el-form-item label="每人限领" prop="astrict">
                <el-input-number
v-model="ruleForm2.astrict" :min="1" :step="1"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>
              <el-form-item label="发放总数量" prop="total">
                <el-input-number
v-model="ruleForm2.total" :min="1" :step="1"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>

              <br/>
              <div>优惠券使用规则设置</div>
              <el-divider/>
              <el-form-item label="使用条件" prop="resource">
                <el-radio-group v-model="ruleForm2.useConditionType">
                  <el-radio :label="0">不限</el-radio>
                  <br/>
                  <div class="rowItem">
                    <el-radio :label="1">订单金额满：US$</el-radio>
                    <el-input-number
v-model="ruleForm2.orderAmount" :precision="2" 
                                     :min="0.01"
                                     style="width: 180px; font-size: 12px"
                                     size="large"/>
                  </div>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="使用时间" prop="resource">
                <el-radio-group v-model="ruleForm2.useTimeType">
                  <div class="rowItem">
                    <el-radio :label="1">有限天数买家领取成功时开始的</el-radio>
                    <el-input-number
v-model="ruleForm2.useDays" :min="1" :step="1"
                                     style="width: 150px; font-size: 12px"
                                     size="large"/>
                    <span style="font-size: 12px">天内</span></div
                  >
                  <div class="rowItem">
                    <el-radio :label="2">指定有效期</el-radio>
                    <el-date-picker
                        v-model="ruleForm2.validBeginTime"
                        type="datetime"
                        placeholder="选择开始时间"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                    <span style="font-size: 12px">&nbsp;到&nbsp;</span>
                    <el-date-picker
                        v-model="ruleForm2.validEndTime"
                        type="datetime"
                        placeholder="选择结束时间"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                  </div>
                </el-radio-group>
              </el-form-item>
            </el-form>
          </el-col>
        </el-row>
      </div>
      <div v-if="type == 6 || type == 7">
        <el-row>
          <el-col :span="14">
            <el-form
                ref="ruleFormRef2"
                :model="ruleForm2"
                :rules="rules2"
                label-width="120px"
                class="demo-ruleForm"
                status-icon
            >
              <el-form-item label="活动名称" prop="name">
                <el-input v-model="ruleForm2.name" style="width: 300px"/>
              </el-form-item>
              <el-form-item label="活动开始时间" prop="activeBeginTime">
                <el-date-picker
                    v-model="ruleForm2.activeBeginTime"
                    type="datetime"
                    placeholder="选择开始时间"
                    value-format="YYYY-MM-DD HH:mm:ss"
                />
              </el-form-item>
              <el-form-item label="活动结束时间">
                <span>活动开始后的2小时结束</span>
              </el-form-item>

              <br/>
              <div>优惠券领取规则设置</div>
              <el-divider/>
              <el-form-item label="领取条件" prop="resource">
                <el-radio-group>
                  <el-radio>{{ type == 6 ? '秒抢优惠券活动' : '聚人气优惠券活动' }}</el-radio>
                </el-radio-group>
              </el-form-item>
              <el-form-item label="面额 US$" prop="quota">
                <el-input-number
v-model="ruleForm2.quota" :precision="2" :step="1" :min="0.01"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>
              <el-form-item label="每人限领" prop="astrict">
                <el-input-number
v-model="ruleForm2.astrict" :min="1" :step="1"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>
              <el-form-item label="发放总数量" prop="total">
                <el-input-number
v-model="ruleForm2.total" :min="1" :step="1"
                                 style="width: 180px; font-size: 12px"
                                 size="large"/>
              </el-form-item>

              <br/>
              <div>优惠券使用规则设置</div>
              <el-divider/>

              <el-form-item label="使用条件" prop="resource">
                <el-radio-group v-model="ruleForm2.useTimeType">

                  <div class="rowItem">
                    <el-radio :label="0">不限</el-radio>
                  </div>
                  <div class="rowItem">
                    <el-radio :label="2">指定有效时间</el-radio>
                    <el-date-picker
                        v-model="ruleForm2.validBeginTime"
                        type="datetime"
                        placeholder="选择开始时间"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                    <span style="font-size: 12px">&nbsp;到&nbsp;</span>
                    <el-date-picker
                        v-model="ruleForm2.validEndTime"
                        type="datetime"
                        placeholder="选择结束时间"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                  </div>
                </el-radio-group>
              </el-form-item>
            </el-form>
          </el-col>
        </el-row>
      </div>
    </div>

    <el-dialog v-model="dialogTableVisible" title="添加商品">
      <el-row>
        <el-table :data="gridData" ref="gridDataTable" @selection-change="handleSelectionChange">
          <el-table-column type="selection" width="55"/>
          <el-table-column label="产品图片" width="150">
            <template #default="scope">
              <img class="pimg" :src="scope.row.firstImg" alt=""/>
            </template>
          </el-table-column>
          <el-table-column property="title" label="产品名称" width="200"/>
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
          <el-button type="primary" @click="psubmitForm">确认</el-button>
        </el-row>
      </el-row>
    </el-dialog>
    <el-dialog v-model="showProductListVisible" title="查看商品">
      <el-row>
        <el-table :data="multipleSelection" @selection-change="handleSelectionChange">
          <el-table-column label="产品图片" width="150">
            <template #default="scope">
              <img class="pimg" :src="scope.row.firstImg" alt=""/>
            </template>
          </el-table-column>
          <el-table-column property="title" label="产品名称" width="200"/>
          <el-table-column property="retailPrice" label="价格"/>
        </el-table>
      </el-row>
    </el-dialog>
    <el-dialog v-model="buyerInfoListVisible" :title="buyerInfoAdd?'添加':'查看'">
      <el-row>
        <el-table :data="buyerInfoAdd?buyerInfoList:buyerListCheckSel" @selection-change="handleBuyerListChange">
          <el-table-column type="selection" width="55" v-if="buyerInfoAdd"/>
          <el-table-column property="cnhName" label="中文名"/>
          <el-table-column property="country" label="所在国家"/>
          <el-table-column property="city" label="所在城市"/>
          <el-table-column property="address" label="收货地址" width="200"/>
        </el-table>
        <el-row class="row-bg" v-if="buyerInfoAdd">
          <Pagination
              :total="total"
              v-model:page="buyerQueryParams.pageNo"
              v-model:limit="buyerQueryParams.pageSize"
              layout="prev, pager, next, jumper, ->, total"
              @pagination="buyerInfoListFunc"
          />
          <el-button type="primary" @click="buyerSubmitForm">确认</el-button>
        </el-row>
      </el-row>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import {ref, reactive, onMounted} from 'vue'
import {useRouter} from 'vue-router'
import type {FormInstance, FormRules} from 'element-plus'
import * as AliExpressApi from '@/api/aliExpress/marketing'
import {buyerInfoPage} from "@/api/aliExpress/marketing";

defineOptions({name: 'TradingOrderDetail'})

const {query} = useRoute() // 查询参数
const {push, go} = useRouter()
const pageStr = ref([
  '限时限量打折',
  '全店铺打折',
  '店铺满立减',
  '领取型优惠券活动',
  '定向发放型优惠券活动',
  '秒抢优惠券活动',
  '聚人气优惠券活动'
])
const gridData = ref([])
const gridDataSel = ref([])
const total = ref(0) // 列表的总页数
const type = pageStr.value.indexOf(query.pageTitle) + 1
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10
})

const buyerQueryParams = reactive({
  pageNo: 1,
  pageSize: 10
})
const buyerInfoList = ref([])
const buyerInfoTotal = ref(0)
const buyerListCheck = ref([])
const buyerListCheckSel = ref([])

onMounted(async () => {
  // 如果是秒抢 || 聚人气优惠券使用时间类型默认选2
  if (type == 6 || type == 7) {
    ruleForm2.useTimeType = 2
  }
  getList()
  buyerInfoListFunc()
})

/** 查询列表 */
const getList = async () => {
  try {
    const data = await AliExpressApi.goodsPage(queryParams)
    gridData.value = data.list
    total.value = data.total
  } finally {
  }
}

const buyerInfoListFunc = async () => {
  try {
    const data = await AliExpressApi.buyerInfoPage(buyerQueryParams)
    buyerInfoList.value = data.list
    buyerInfoTotal.value = data.total
  } catch (e) {
  } finally {
  }
}

const breadTags = ref([
  {title: query.pageTitle, id: 1, route: null},
  {title: '创建' + query.pageTitle, id: 2, route: null}
])

// 限时限量打折
const ruleFormRef = ref<FormInstance>()
const ruleForm = reactive({
  name: '',
  type: type,
  activeBeginTime: '',
  activeEndTime: '',
  discount: '',
  activeGoodsType: 1,
  condition: 1,
  firActualPrice: '',
  firDiscountPrice: '',
  secActualPrice: '',
  secDiscountPrice: '',
  thiActualPrice: '',
  thiDiscountPrice: '',
  activityProductRefList: null
})

// 店铺优惠券
const ruleFormRef2 = ref<FormInstance>()
const ruleForm2 = reactive({
  name: '',
  type: type - 3,
  useRange: 1,
  activeBeginTime: '',
  activeEndTime: null,
  quota: '',
  astrict: '',
  total: '',
  useConditionType: 0,
  orderAmount: null,
  useTimeType: 1,
  useDays: null,
  validBeginTime: null,
  validEndTime: null,
  goodsList: [],
  userList: []
})

const dialogTableVisible = ref(false)
const showProductListVisible = ref(false)
const buyerInfoListVisible = ref(false)
const buyerInfoAdd = ref(false)
const multipleSelection = ref([])
const multipleSelectionSel = ref([])

const rules = reactive<FormRules>({
  name: [{required: true, message: '请输入活动名称', trigger: 'blur'}],
  activeBeginTime: [
    {
      required: true,
      message: '请选择活动开始时间',
      trigger: 'change'
    }
  ],
  activeEndTime: [
    {
      required: true,
      message: '请选择活动结束时间',
      trigger: 'change'
    }
  ],
  discount: [{required: true, message: '请输入折扣率', trigger: 'blur'}]
})

const rules2 = reactive<FormRules>({
  name: [{required: true, message: '请输入活动名称', trigger: 'blur'}],
  activeBeginTime: [
    {
      required: true,
      message: '请选择活动开始时间',
      trigger: 'change'
    }
  ],
  activeEndTime: [
    {
      required: true,
      message: '请选择活动结束时间',
      trigger: 'change'
    }
  ],
  discount: [{required: true, message: '请输入折扣率', trigger: 'blur'}],
  quota: [{required: true, message: '请输入面额', trigger: 'blur'}],
  astrict: [{required: true, message: '请输入没人限额', trigger: 'blur'}],
  total: [{required: true, message: '请输入发送总数量', trigger: 'blur'}]
})

const gridDataTable = ref()
const deleteTableFun = () => {
  multipleSelectionSel.value.forEach((element: any) => {
    gridDataSel.value = gridDataSel.value.filter(function (item: any) {
      return item.id !== element.id
    })
  })
  let ids = multipleSelectionSel.value.map(item=>item.id)??[]
  gridData.value.forEach(item=>{
    if(ids.includes(item.id)){
      gridDataTable.value.toggleRowSelection(item,false)
    }
  })
}
const addProducts = () => {
  dialogTableVisible.value = true
}
const showProductList = () => {
  showProductListVisible.value = true
}

const addBuyerList = () => {
  buyerInfoListVisible.value = true
  buyerInfoAdd.value = true
}
const showBuyerList = () => {
  buyerInfoListVisible.value = true
  buyerInfoAdd.value = false
}
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}

const handleBuyerListChange = (val) => {
  buyerListCheck.value = val
}

const handleSelectionChangeSel = (val) => {
  multipleSelectionSel.value = val
}

const psubmitForm = () => {
  dialogTableVisible.value = false
  gridDataSel.value = multipleSelection.value

}
const buyerSubmitForm = () => {
  buyerInfoListVisible.value = false
  buyerListCheckSel.value = buyerListCheck.value
}

const submitForm2 = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  const valid = await formEl.validate()
  if (!valid) return
  try {
    const goodsList: any = ref([])
    gridDataSel.value.forEach((element: any) => {
      goodsList.value.push(element.id)
    })
    ruleForm2.goodsList = goodsList.value
    const userList: any = ref([])
    buyerListCheckSel.value.forEach((element: any) => {
      userList.value.push(element.id)
    })
    ruleForm2.userList = userList.value
    await AliExpressApi.couponCreate(ruleForm2)
    ElNotification({
      title: '成功',
      message: '创建成功',
      type: 'success'
    })
    if (type == 4) {
      push({
        path: '/smtCoupon'
      })
    }
    if (type == 5) {
      push({
        path: '/smtCoupon/issueDiscountList'
      })
    }
    if (type == 6) {
      push({
        path: '/smtCoupon/secRobDiscountList'
      })
    }
    if (type == 7) {
      push({
        path: '/smtCoupon/personGasList'
      })
    }
  } catch {
  }
}

const submitForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  const valid = await formEl.validate()
  if (!valid) return
  try {
    const activityProductRefList: any = ref([])
    gridDataSel.value.forEach((element: any) => {
      activityProductRefList.value.push({
        goodsId: element.id,
        num: element.num ? element.num : 0,
        discount: element.discount ? element.discount : 0
      })
    })
    ruleForm.activityProductRefList = activityProductRefList.value
    // ruleForm.activityProductRefList = JSON.stringify(activityProductRefList.value)
    // console.log('submit!', activityProductRefList.value)
    console.log('submit!', ruleForm)

    await AliExpressApi.activityCreate(ruleForm)
    ElNotification({
      title: '成功',
      message: '创建成功',
      type: 'success'
    })
    if (type == 1) {
      push({
        path: '/smtMarketing'
      })
    }
    if (type == 2) {
      push({
        path: '/smtMarketing/shopDiscount'
      })
    }
    if (type == 3) {
      push({
        path: '/smtMarketing/fullSubList'
      })
    }
  } catch {
  }
}

const conditionChange = () => {
  // 如果选择单梯度 需要将多梯度填写的值清空 防止触发后台数据有效性校验
  if (ruleForm.condition == 2) {
    ruleForm.secActualPrice = null
    ruleForm.secDiscountPrice = null
    ruleForm.thiActualPrice = null
    ruleForm.thiDiscountPrice = null
  }
}

// const resetForm = (formEl: FormInstance | undefined) => {
//   if (!formEl) return
//   formEl.resetFields()
// }

// const options = Array.from({ length: 10000 }).map((_, idx) => ({
//   value: `${idx + 1}`,
//   label: `${idx + 1}`
// }))
// console.log('state', state)
// const pageTitle = ref<string>('')
// pageTitle.value = currentRoute.value?.meta.title as string

// const loading = ref(true) // 列表的加载中
// const total = ref(0) // 列表的总页数
// const list = ref([]) // 列表的数据
// const queryParams = reactive({
//   pageNo: 1,
//   pageSize: 10
//   // contactName: undefined,
//   // contactMobile: undefined,
//   // status: undefined,
//   // createTime: []
// })

/** 查询列表 */
// const getList = async () => {
//   loading.value = true
//   try {
//     const data = await TenantApi.getTenantPage(queryParams)
//     list.value = data.list
//     total.value = data.total
//   } finally {
//     loading.value = false
//   }
// }

/** 初始化 **/
// onMounted(async () => {
//   await getList()
// })

const backTo = (menu) => {
  if (menu?.route) {
    // replace({
    //   path: menu.route
    // })
    go(-1)
  }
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

.rowItem {
  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  height: 60px;
  align-items: center;
}

.pimg {
  width: 50px;
  height: 50px;
}

.pinput {
  width: 100px;
}

.row-bg {
  width: 100%;
  align-items: center;
  justify-content: space-between;
}

:deep(.el-form-item) {
  align-items: center;
}
</style>
