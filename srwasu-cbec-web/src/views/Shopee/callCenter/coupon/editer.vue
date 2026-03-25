<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-21 17:48:22
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-19 20:21:33
 * @FilePath: editer.vue
 * @Descripttion: 
-->
<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-03-20 09:20:30
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-29 10:19:52
 * @FilePath: editer.vue
 * @Descripttion: 
-->
<template>
  <el-form :model="form" :label-width="200" size="large" :rules="rules">
    <div class="callcenter-coupon-detail">
      <header class="coupon-detail-title">
        <h1>{{ couponTitleCom() }}</h1>
      </header>
      <main class="coupon-detail-main">
        <section class="base-detail detail-header">
          <header class="title">基本详情</header>
          <main class="content">
            <div class="content-item">
              <el-form-item label="状态" props="type" v-if="!wayDisable">
                <span :class="['active', activeTypeCom(formDetail?.status)?.status]">
                  {{ activeTypeCom(formDetail?.status)?.title }}
                </span>
              </el-form-item>
              <el-form-item label="优惠券类型" props="type">
                <div class="coupon-item">
                  <span class="img">
                    <img :src="couponCom()?.record?.url" />
                  </span>

                  <span class="text">{{ couponCom()?.record?.title }}</span>
                  <div class="dui">
                    <div class="dui-l"></div>
                    <span class="dui-icon">
                      <el-icon color="#fff">
                        <Check />
                      </el-icon>
                    </span>
                  </div>
                </div>
              </el-form-item>
              <el-form-item label="优惠券名称" props="name">
                <el-input
                  v-model="form.name"
                  size="large"
                  placeholder="input"
                  :disabled="disabledCom('name')"
                />
                <p>优惠券名称不会向买家显示</p>
              </el-form-item>
              <el-form-item label="优惠码" props="code" v-if="codeCom()">
                <el-input
                  v-model="form.code"
                  placeholder="INPUT"
                  size="large"
                  maxlength="5"
                  :disabled="disabledCom('code')"
                  show-word-limit
                >
                  <template #prefix>
                    SOUT
                    <span class="input-sunf"></span>
                  </template>
                </el-input>
                <div class="tips">
                  <p>请输入英文字A-Z, 0-9, 最多输入五个字</p>
                  <p>您的完整优惠码是: SUNF</p>
                </div>
              </el-form-item>
              <el-form-item label="优惠券使用期限" props="useBeginTime">
                <el-space>
                  <el-date-picker
                    value-format="YYYY-MM-DD HH:mm:ss"
                    v-model="form.useBeginTime"
                    type="datetime"
                    :disabled="disabledCom('useBeginTime')"
                    placeholder="Select date and time"
                    :disabled-date="disabledDate"
                    @change="handlerTime('beginTime')"
                  />
                  <span class="time-line"></span>
                  <el-date-picker
                    value-format="YYYY-MM-DD HH:mm:ss"
                    v-model="form.useEndTime"
                    :disabled="disabledCom('useEndTime')"
                    type="datetime"
                    placeholder="Select date and time"
                    :disabled-date="disabledDate"
                    @change="handlerTime('endTime')"
                  />
                </el-space>
                <p v-if="checkCom()">
                  <el-checkbox
                    value-format="YYYY-MM-DD HH:mm:ss"
                    v-model="form.earlyFlag"
                    true-label="1"
                    false-label="0"
                    :disabled="disabledCom('earlyFlag')"
                    >提早显示优惠券</el-checkbox
                  >
                </p>
                <div v-if="form.earlyFlag == '1'">
                  <el-date-picker
                    value-format="YYYY-MM-DD HH:mm:ss"
                    v-model="form.earlyTime"
                    :disabled="disabledCom('earlyTime')"
                    type="datetime"
                    placeholder="Select date and time"
                  />
                  <p>Once voucher starts displaying, this section can no longer be edited</p>
                </div>
              </el-form-item>
              <!-- Target Buyer -->
              <el-form-item label="目标买家" v-if="targetBuyerCom()">
                <template #label>
                  <el-space>
                    <span>目标买家</span>
                    <el-tooltip class="box-item" effect="light" placement="top">
                      <template #content>
                        <div style="max-width: 328px; padding: 12px 0">
                          优惠券仅供目标买家查看及领取。
                        </div>
                      </template>
                      <el-icon size="14px" color="#909399">
                        <QuestionFilled />
                      </el-icon>
                    </el-tooltip>
                  </el-space>
                </template>
                <div class="buyser-box" v-if="couponCom()?.record?.type == 1">
                  <span>新买家</span>
                  <p class="text">尚未在您商店购物过的买家。</p>
                </div>
                <div class="buyser-box" v-if="couponCom()?.record?.type == 2">
                  <span>回购买家</span>
                  <p class="text">
                    <el-space>
                      <span>过去</span>
                      <el-select
                        v-model="targetBuyerDay"
                        style="width: 80px"
                        :disabled="disabledCom('targetBuyerDay')"
                      >
                        <el-option label="30" value="30" />
                        <el-option label="90" value="90" />
                        <el-option label="180" value="180" />
                        <el-option label="365" value="365" />
                      </el-select>
                      <span>天内在您商店购买过</span>
                      <el-select
                        v-model="targetNum"
                        style="width: 80px"
                        :disabled="disabledCom('targetNum')"
                      >
                        <el-option label="1" value="1" />
                        <el-option label="2" value="2" />
                      </el-select>
                      <span>次。</span>
                    </el-space>
                  </p>
                </div>
              </el-form-item>
            </div>
            <div class="content-item" v-if="imgCom()">
              <div class="img">
                <img :src="imgCom()?.url" />
              </div>
              <p> {{ imgCom()?.title }}</p>
            </div>
            <div class="content-item" v-else> </div>
          </main>
        </section>
        <section class="reward-settings detail-header">
          <header class="title">奖励设置</header>
          <main class="content">
            <div class="content-item">
              <el-form-item label="奖励类型" props="rewardType">
                <el-radio-group
                  v-model="form.rewardType"
                  size="large"
                  @change="rewardChange"
                  :disabled="disabledCom('rewardType')"
                >
                  <el-radio v-for="(item, index) in rewardTypeArr" :key="index" :label="item.type">
                    <el-space v-if="item.type == 1">
                      <span>Shopee币回扣</span>
                      <el-tooltip class="box-item" effect="light" placement="top">
                        <template #content>
                          <div style="max-width: 250px"
                            >买家使用Shopee币回扣优惠券并获得Shopee币作为回报。Shopee币成本将由您吸收。</div
                          >
                        </template>
                        <el-icon size="14px" color="#909399">
                          <QuestionFilled />
                        </el-icon>
                      </el-tooltip>
                    </el-space>
                    <span v-else>{{ item.text }}</span>
                  </el-radio>
                </el-radio-group>
              </el-form-item>
              <section class="section-switch" v-if="switchCom()">
                <span class="section-switch-left">
                  <span class="title">Shopee智能优惠券</span>
                  <el-tooltip class="box-item" effect="light" placement="top">
                    <template #content>
                      <div style="max-width: 250px"
                        >Shopee智能优惠券系统将根据与您相近的卖家数据以推荐您最佳的优惠券设置。该设置将为您提高优惠券的表现。</div
                      >
                    </template>
                    <el-icon size="14px" color="#909399">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </span>
                <el-switch
                  size="default"
                  :disabled="disabledCom('shopeeSwitch')"
                  v-model="shopeeSwitch"
                  class="ml-2"
                  style="

--el-switch-on-color: #13ce66"
                />
              </section>

              <el-form-item label="折扣类型 | 优惠限额" props="rewardMoney">
                <el-input
                  v-model="form.rewardMoney"
                  size="large"
                  placeholder="请输入数字"
                  :disabled="disabledCom('rewardMoney')"
                  type="number"
                >
                  <template v-if="form.reward == '1'" #prefix>
                    RM
                    <span class="input-sunf"></span>
                  </template>
                  <template v-if="form.reward == '0'" #suffix>
                    <span class="input-sunf" style="margin-right: 5px"></span>
                    %{{ rewardTypeCom(form.rewardType) }}
                  </template>
                  <template #prepend>
                    <el-select
                      v-model="form.reward"
                      :disabled="disabledCom('reward')"
                      placeholder="Select"
                      style="width: 115px"
                    >
                      <el-option
                        :label="item.text"
                        :value="item.type"
                        v-for="(item, index) in discountTypeList"
                        :key="index"
                      />
                    </el-select>
                  </template>
                </el-input>
                <div class="tips" v-if="form.rewardType == 1 && form.reward == '0'">
                  <p>付款数额中的-% 将以Shopee币退还给买家。</p>
                  <p>Shopee币交换规则：RM1.00 = 100 Shopee币。</p>
                </div>
                <section class="message-menoy" v-if="shopeeSwitch && !form.rewardMoney">
                  <span class="message-menoy-left">
                    <el-space>
                      <span>建议金额: {{ messageMoneyCom(form.reward)?.limitText }}</span>
                      <el-tooltip class="box-item" effect="light" placement="top">
                        <template #content>
                          <div style="max-width: 250px"
                            >Shopee智能优惠券建议此设置以提高优惠券的表现</div
                          >
                        </template>
                        <el-icon size="14px" color="#909399">
                          <QuestionFilled />
                        </el-icon>
                      </el-tooltip>
                    </el-space>
                  </span>
                  <el-link
                    type="primary"
                    :underline="false"
                    @click="handlerMessage(messageMoneyCom(form.reward), 'limit')"
                  >
                    套用建议</el-link
                  >
                </section>
              </el-form-item>
              <el-form-item label="最高优惠金额" props="limitMax" v-if="form.reward == '0'">
                <template #label>
                  {{ form.rewardType == 0 ? '最高优惠金额' : '最高上限数额' }}
                </template>
                <el-radio-group
                  v-model="maxAmountCheck"
                  size="large"
                  :disabled="disabledCom('maxAmountCheck')"
                >
                  <el-radio label="1"> 设置金额 </el-radio>
                  <el-radio label="2"> 无限制</el-radio>
                </el-radio-group>

                <el-input
                  v-if="maxAmountCheck == '1'"
                  v-model="form.limitMax"
                  :disabled="disabledCom('limitMax')"
                  placeholder="请输入数字"
                  size="large"
                  type="number"
                >
                  <template #prefix>
                    RM
                    <span class="input-sunf"></span>
                  </template>
                </el-input>
                <section
                  class="message-menoy"
                  v-if="shopeeSwitch && maxAmountCheck == '1' && !form.limitMax"
                >
                  <span class="message-menoy-left">
                    <el-space>
                      <span>建议金额: {{ messageMoneyCom(form.reward)?.limit }}</span>
                      <el-tooltip class="box-item" effect="light" placement="top">
                        <template #content>
                          <div style="max-width: 250px"
                            >Shopee智能优惠券建议此设置以提高优惠券的表现</div
                          >
                        </template>
                        <el-icon size="14px" color="#909399">
                          <QuestionFilled />
                        </el-icon>
                      </el-tooltip>
                    </el-space>
                  </span>
                  <el-link
                    type="primary"
                    :underline="false"
                    @click="handlerMessage(messageMoneyCom(form.reward), 'limitMax')"
                  >
                    套用建议</el-link
                  >
                </section>
                <p v-if="form.rewardType == 1 && maxAmountCheck == '1'">
                  等于：<strong>- Shopee币</strong>
                </p>
              </el-form-item>
              <el-form-item label="最低消费金额" props="limitMin">
                <el-input
                  v-model="form.limitMin"
                  placeholder="请输入数字"
                  size="large"
                  :disabled="disabledCom('limitMin')"
                  type="number"
                >
                  <template #prefix>
                    RM
                    <span class="input-sunf"></span>
                  </template>
                </el-input>
                <section class="message-menoy" v-if="shopeeSwitch && !form.limitMin">
                  <span class="message-menoy-left">
                    <el-space>
                      <span>建议金额: {{ messageMoneyCom(form.reward)?.min }}</span>
                      <el-tooltip class="box-item" effect="light" placement="top">
                        <template #content>
                          <div style="max-width: 250px"
                            >Shopee智能优惠券建议此设置以提高优惠券的表现</div
                          >
                        </template>
                        <el-icon size="14px" color="#909399">
                          <QuestionFilled />
                        </el-icon>
                      </el-tooltip>
                    </el-space>
                  </span>
                  <el-link
                    type="primary"
                    :underline="false"
                    @click="handlerMessage(messageMoneyCom(form.reward), 'min')"
                  >
                    套用建议</el-link
                  >
                </section>
                <p class="message" v-if="form.limitMin > maxMoney"
                  >的最低消费金额 >2倍您的平均消费金额，请将最低消费金额降低至 ≤ {{ maxMoney }}</p
                >
              </el-form-item>
              <el-form-item label="可使用数量" props="count">
                <el-input
                  v-model="form.count"
                  size="large"
                  placeholder="请输入数字"
                  type="number"
                  :disabled="disabledCom('count')"
                />
                <p>买家最多可使用的优惠券数量</p>
              </el-form-item>
              <el-form-item label="每个买家的最大配额" props="quota" v-if="maxNumCom()">
                <template #label>
                  <el-space>
                    <span>每个买家的最大配额</span>
                    <el-tooltip class="box-item" effect="light" placement="top">
                      <template #content>
                        <div
                          style="
                            display: flex;
                            max-width: 328px;
                            padding: 12px 0;
                            flex-direction: column;
                            align-items: center;
                          "
                        >
                          <p
                            style="
                              font-size: 12px;
                              font-weight: 400;
                              line-height: 16px;
                              color: rgb(0 0 0 / 54%);
                            "
                            >这是您可以分配给一位买家的最大优惠券数量。</p
                          >
                          <span
                            style="
                              width: 100%;
                              margin: 24px 0 16px;
                              font-size: 14px;
                              font-weight: 500;
                              line-height: 16px;
                              color: rgb(0 0 0 / 87%);
                              text-align: center;
                            "
                            >每个买家的最大配额</span
                          >
                          <div style="width: 100%; padding: 18px 18px 10px">
                            <img
                              src="@/assets/imgs/shopee/coupon-detail-2.png"
                              style="width: 100%"
                            />
                          </div>
                        </div>
                      </template>
                      <el-icon size="14px" color="#909399">
                        <QuestionFilled />
                      </el-icon>
                    </el-tooltip>
                  </el-space>
                </template>
                <el-input v-model="form.quota" placeholder="请输入数字" type="number" :disabled="disabledCom('quota')" />
              </el-form-item>
            </div>
          </main>
        </section>
        <section class="coupon-display detail-header">
          <header class="title">优惠券显示&可套用的商品</header>
          <main class="content">
            <div class="content-item">
              <el-form-item label="优惠券显示设置" props="showType">
                <span v-if="couponShowSettingCom()">
                  <el-space>
                    <span>显示于全部页面</span>
                    <el-tooltip class="box-item" effect="light" placement="top">
                      <template #content>
                        <div style="max-width: 640px; padding: 24px">
                          <p
                            style="
                              margin-bottom: 24px;
                              font-size: 12px;
                              line-height: 18px;
                              color: #999;
                              text-align: center;
                            "
                            >优惠券将自动显示在商店主页，商品页面和购物车页面上。</p
                          >
                          <div style="display: flex; flex-wrap: nowrap; justify-content: center">
                            <div style="width: 170px; margin-right: 24px">
                              <p
                                style="
                                  margin-bottom: 16px;
                                  font-size: 14px;
                                  font-weight: 500;
                                  color: #333;
                                  text-align: center;
                                "
                                >商店主页</p
                              >
                              <img
                                src="@/assets/imgs/shopee/coupon-detail-3.png"
                                style="width: 100%"
                              />
                            </div>
                            <div style="width: 170px; margin-right: 24px">
                              <p
                                style="
                                  margin-bottom: 16px;
                                  font-size: 14px;
                                  font-weight: 500;
                                  color: #333;
                                  text-align: center;
                                "
                                >商品页面</p
                              >
                              <img
                                src="@/assets/imgs/shopee/coupon-detail-4.png"
                                style="width: 100%"
                              />
                            </div>
                            <div style="width: 170px; margin-right: 24px">
                              <p
                                style="
                                  margin-bottom: 16px;
                                  font-size: 14px;
                                  font-weight: 500;
                                  color: #333;
                                  text-align: center;
                                "
                                >购物车页面</p
                              >
                              <img
                                src="@/assets/imgs/shopee/coupon-detail-5.png"
                                style="width: 100%"
                              />
                            </div>
                          </div>
                        </div>
                      </template>
                      <el-icon size="14px" color="#909399">
                        <QuestionFilled />
                      </el-icon>
                    </el-tooltip>
                  </el-space>
                </span>
                <span v-else-if="couponCom()?.record?.type == 5">通过优惠码分享</span>
                <span v-else-if="couponCom()?.record?.type == 6">仅在Shopee直播显示</span>
                <el-radio-group
                  v-model="form.showType"
                  size="large"
                  :disabled="disabledCom('showType')"
                  v-else
                >
                  <el-space direction="vertical" alignment="normal">
                    <el-radio :label="0" :value="0">
                      <el-space>
                        <span>显示于全部页面</span>
                        <el-tooltip class="box-item" effect="light" placement="top">
                          <template #content>
                            <div style="max-width: 640px; padding: 24px">
                              <p
                                style="
                                  margin-bottom: 24px;
                                  font-size: 12px;
                                  line-height: 18px;
                                  color: #999;
                                  text-align: center;
                                "
                                >优惠券将自动显示在商店主页，商品页面和购物车页面上。</p
                              >
                              <div
                                style="display: flex; flex-wrap: nowrap; justify-content: center"
                              >
                                <div style="width: 170px; margin-right: 24px">
                                  <p
                                    style="
                                      margin-bottom: 16px;
                                      font-size: 14px;
                                      font-weight: 500;
                                      color: #333;
                                      text-align: center;
                                    "
                                    >商店主页</p
                                  >
                                  <img
                                    src="@/assets/imgs/shopee/coupon-detail-3.png"
                                    style="width: 100%"
                                  />
                                </div>
                                <div style="width: 170px; margin-right: 24px">
                                  <p
                                    style="
                                      margin-bottom: 16px;
                                      font-size: 14px;
                                      font-weight: 500;
                                      color: #333;
                                      text-align: center;
                                    "
                                    >商品页面</p
                                  >
                                  <img
                                    src="@/assets/imgs/shopee/coupon-detail-4.png"
                                    style="width: 100%"
                                  />
                                </div>
                                <div style="width: 170px; margin-right: 24px">
                                  <p
                                    style="
                                      margin-bottom: 16px;
                                      font-size: 14px;
                                      font-weight: 500;
                                      color: #333;
                                      text-align: center;
                                    "
                                    >购物车页面</p
                                  >
                                  <img
                                    src="@/assets/imgs/shopee/coupon-detail-5.png"
                                    style="width: 100%"
                                  />
                                </div>
                              </div>
                            </div>
                          </template>
                          <el-icon size="14px" color="#909399">
                            <QuestionFilled />
                          </el-icon>
                        </el-tooltip>
                      </el-space>
                    </el-radio>
                    <el-radio :label="1" :value="1">
                      <el-space>
                        <span>不要显示</span>
                        <el-tooltip class="box-item" effect="light" placement="top">
                          <template #content>
                            <div style="max-width: 250px"
                              >只可通过优惠券代码来领取的商品优惠券将被存为非公开优惠券</div
                            >
                          </template>
                          <el-icon size="14px" color="#909399">
                            <QuestionFilled />
                          </el-icon>
                        </el-tooltip>
                      </el-space>
                    </el-radio>

                    <p>您的优惠券不会显示在任何页面上但您可以与用户分享优惠券代码。</p>
                  </el-space>
                </el-radio-group>
              </el-form-item>
              <!-- <el-form-item label="优惠商品" props="goodsType" v-if="goodsTypeCom()">
                <el-radio-group v-model="form.goodsType" :disabled="disabledCom('goodsType')">
                  <el-space direction="vertical" alignment="normal">
                    <el-radio label="1">
                      <section class="coupon-display-box">
                        <p class="all-text">全部商品</p>
                        <p class="all-desc"
                          >按照您所在国家/地区的法规，所选商品中的部分商品属于禁止促销的分类。<el-link
                            type="primary"
                            :underline="false"
                            >了解更多</el-link
                          ></p
                        >
                      </section>
                    </el-radio>
                    <el-radio label="2">
                      <section class="coupon-display-box">
                        <p class="all-text">指定商品</p>
                      </section>
                    </el-radio>
                  </el-space>
                </el-radio-group>
              </el-form-item> -->

              <el-form-item label="优惠商品" props="discountProducts">
                <section class="coupon-display-box" v-if="tableCom()">
                  <p class="all-text">全部商品</p>
                  <p class="all-desc"
                    >按照您所在国家/地区的法规，所选商品中的部分商品属于禁止促销的分类。<el-link
                      type="primary"
                      :underline="false"
                      >了解更多</el-link
                    ></p
                  >
                </section>
                <section class="coupon-display-box" v-else>
                  <header class="header">
                    <div class="left" v-if="tableData.length > 0">
                      <span>{{ tableData.length }}个</span>
                      <span>已选商品</span>
                    </div>
                    <el-button
                      plain
                      color="#ee4d2d"
                      :disabled="disabledCom('addGoods')"
                      :icon="Plus"
                      size="large"
                      @click="handlerAdd"
                      >添加商品</el-button
                    >
                  </header>
                  <main class="content-table" v-if="tableData.length > 0">
                    <el-table :data="tableData" style="max-width: 100%" fit>
                      <el-table-column prop="name" label="商品" width="330">
                        <template #default="{ row }">
                          <div class="system-box">
                            <imgPrivew :url="row.color" v-if="row.color"/>

                            <span class="system-title">{{ row.goodName }}</span>
                          </div>
                        </template>
                      </el-table-column>
                      <el-table-column prop="price" label="原价" width="320">
                        <template #default="{ row }">
                          <span>RM{{ numCom(row.price, 0.9) }}-RM{{ numCom(row.price) }}</span>
                        </template>
                      </el-table-column>
                      <el-table-column prop="amount" label="库存" width="180">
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
                      <el-table-column label="操作" width="180">
                        <template #default="{ $index }">
                          <el-button
                            :icon="Delete"
                            circle
                            @click="handlerDel($index)"
                            :disabled="disabledCom('delGoods')"
                          />
                        </template>
                      </el-table-column>
                    </el-table>
                  </main>
                </section>
              </el-form-item>
            </div>
          </main>
        </section>
      </main>
      <el-affix position="bottom" :offset="0" @change="changeAffix">
        <footer :class="['submit-btn', affix ? 'sunmit-shadow' : '']">
          <el-button v-if="wayCom() == 'detail'" @click="router.go(-1)">返回列表页面</el-button>
          <span v-else>
            <el-button @click="router.go(-1)">取消</el-button>
            <el-button color="#ee4d2d" @click="handlerSubmit">确认</el-button>
          </span>
        </footer>
      </el-affix>
      <addGoods v-model:visiable="visiable" @submit="goodsSubmit" />
      <dialogTips v-model:visiable="timeVisiable" v-if="timeVisiable" @callback="reload"/>
    </div>
  </el-form>
</template>

<script setup lang="ts">
import { couponCreate, couponGet } from '@/api/shopee/callCenter/coupon'
import { activityGoodsCreate } from '@/api/shopee/callCenter/discount'
import imgPrivew from '../components/imgPrivew.vue'
import imgA from '@//assets/imgs/shopee/coupon-detail-1.png'
import imgC from '@//assets/imgs/shopee/coupon-detail-6.png'
import dialogTips from '../components/dialogTips.vue'
import dayjs from 'dayjs'
import { ElMessage } from 'element-plus'

import { couponRecord, tableState } from '../common'
import addGoods from '../components/addGoods.vue'
import { QuestionFilled, Plus, Delete, Check } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
// data
const timeVisiable = ref(false)

const couponForm = ref({})
let maxMoney = 441.35
const form = reactive({
  type: '1',
  name: '',
  code: '',
  useBeginTime: '',
  useEndTime: '',
  earlyFlag: '0',
  earlyTime: '',
  rewardType: 0,
  reward: '0',
  rewardMoney: '',
  limitMin: '',
  limitMax: '',
  count: '',
  quota: '',
  showType: 0,
  couponGoodsIds: '',
  shopParam: ''
})
const targetBuyerDay = ref('30')
const targetNum = ref('2')
const visiable = ref(false)
const activeId = ref('')
const affix = ref(true)
const tableData = ref([])
const discountTypeArr = [
  {
    text: '折扣',
    type: 0
  },
  {
    text: '折扣金额',
    type: 1
  }
]
const rewardTypeArr = [
  {
    text: '折扣',
    type: 0
  },
  {
    text: 'Shopee币回扣',
    type: 1
  }
]

const shopeeSwitch = ref(false)
const discountTypeList = ref<
  {
    text: string
    type: number | string
  }[]
>([])

const maxAmountCheck = ref('1')

const rules = ref({
  name: [{ required: true, message: '此栏目不可为空', trigger: 'change' }],
  code: [{ required: true, message: '此栏目不可为空', trigger: 'change' }]
})
const formDetail = ref()
// computed
// 禁用字段
const activeTypeCom = computed(() => {
  return (type) => {
    return tableState.find((itc) => itc.type == type)
  }
})
const disabledCom = computed(() => {
  return (record) => {
    let all = [
      'name',
      'code',
      'useBeginTime',
      'useEndTime',
      'earlyFlag',
      'earlyTime',
      'targetBuyerDay',
      'targetNum',
      'shopParam',
      'rewardType',
      'shopeeSwitch',
      'rewardMoney',
      'reward',
      'maxAmountCheck',
      'limitMax',
      'limitMin',
      'count',
      'quota',
      'showType',
      'goodsType',
      'addGoods',
      'delGoods'
    ]
    let arrs: string[] = []
    const { way } = route.query
    if (way == 'create') {
      arrs = []
    } else if (way == 'detail') {
      arrs = all
    } else if (way == 'copy') {
      arrs = []
    } else if (way == 'edit') {
      arrs = [
        'code',
        'useBeginTime',
        'earlyFlag',
        'rewardType',
        'rewardMoney',
        'reward',
        'limitMin',
        'quota'
      ]
    }

    return arrs.includes(record)
  }
})
const imgComs = computed(() => {
  return (str) => {
    return str.split(',')
  }
})
const messageMoneyCom = computed(() => {
  return (record) => {
    const discount = {
      limit: '20',
      limitText: '20',
      min: '50000.00'
    }
    const discountMoney = {
      limit: '7.00',
      limitText: 'RM7.00',
      min: '599.00'
    }
    if (record == 0) {
      return discount
    } else if (record == 1) {
      return discountMoney
    } else {
      return {}
    }
  }
})
const imgCom = computed(() => {
  return () => {
    const { type } = route.query
    const strArr = [
      '买家可以使用此优惠券购买商店中的所有商品。',
      '买家可以使用此优惠券购买商店中的特定商品。',
      '买家仅可以将此优惠券使用在从Shopee直播中添加的商品。'
    ]
    let obj: { url: string; title: string } | undefined = {
      url: imgA,
      title: ''
    }
    switch (Number(type)) {
      case 0:
        obj.title = strArr[1]
        break
      case 5:
        obj = undefined
        break
      case 6:
        obj.url = imgC
        obj.title = strArr[2]
        break
      default:
        obj.title = strArr[0]

        break
    }

    return obj
  }
})
// 优惠商品单选
const goodsTypeCom = computed(() => {
  return () => {
    let arr = [5, 6]
    const { type } = route.query
    return arr.includes(Number(type))
  }
})
// 优惠码
const codeCom = computed(() => {
  return () => {
    let arr = [0, 1, 2, 5, 3]
    const { type } = route.query
    return arr.includes(Number(type))
  }
})
// 提早显示优惠券
const checkCom = computed(() => {
  return () => {
    let arr = [0, 1, 2, 6, 3]
    const { type } = route.query
    return arr.includes(Number(type))
  }
})
// switch切换显隐
const switchCom = computed(() => {
  return () => {
    let arr = [1, 2, 5, 3]
    const { type } = route.query
    return arr.includes(Number(type)) && form.rewardType == 0
  }
})
const tableCom = computed(() => {
  return () => {
    let arr = [1, 2, 3]
    const { type } = route.query
    return arr.includes(Number(type))
  }
})
const rewardTypeCom = computed(() => {
  return (type) => {
    let index = rewardTypeArr.findIndex((itc) => itc.type == type)
    if (index == -1) {
      return ''
    }
    return rewardTypeArr[index]?.text || ''
  }
})

const couponCom = computed(() => {
  return () => {
    const newArr = [...couponRecord.conversionRateList, ...couponRecord.conversionRateBList]
    const { way, type } = route.query
    let obj = newArr.find((itc) => itc.type == type)
    if (type == 3) {
      obj.title = '店铺优惠券'
    }
    return { type: way, record: obj }
  }
})
const typeCom = computed(() => {
  return () => {
    return route.query?.type
  }
})
const wayCom = computed(() => {
  return () => {
    return route.query?.way
  }
})
const wayDisable = computed(() => {
  return () => {
    return route.query?.way == 'detail'
  }
})
const couponTitleCom = computed(() => {
  return () => {
    const { way } = route.query
    let title = ''
    if (way == 'create') {
      // 创建
      title = '创建新优惠券'
    } else if (way == 'edit' || way == 'detail') {
      // 编辑 && 详情
      title = '优惠券详情'
    } else if (way == 'copy') {
      // 复制
      title = '创建新优惠券'
    }
    return title
  }
})

const targetBuyerCom = computed(() => {
  return () => {
    let arr = [1, 2]
    const { type } = route.query
    return arr.includes(Number(type))
  }
})
// 每个买家的最大配额
const maxNumCom = computed(() => {
  return () => {
    let arr = [0, 5, 3]
    const { type } = route.query
    return arr.includes(Number(type))
  }
})
// 优惠券显示设置
const couponShowSettingCom = computed(() => {
  return () => {
    let arr = [1, 2]
    const { type } = route.query
    return arr.includes(Number(type))
  }
})
const numCom = computed(() => {
  return (str, tax = 1) => {
    return ((str * 100 * tax) / 100).toFixed(2)
  }
})
// function
const rewardChange = () => {
  if (form.rewardType == 0) {
    discountTypeList.value = discountTypeArr
  } else if (form.rewardType == 1) {
    discountTypeList.value = [discountTypeArr[0]]
  }
  form.reward = discountTypeList.value[0]?.type
}
const changeAffix = (flag) => {
  affix.value = flag
}
const handlerAdd = () => {
  visiable.value = true
}
const handlerMessage = (record, type) => {
  if (type == 'limit') {
    form.rewardMoney = record.limit
  } else if (type == 'min') {
    form.limitMin = record.min
  } else if (type == 'limitMax') {
    form.limitMax = record.limit
  }
}
const handlerTime = (record) => {
  if (form.beginTime && form.endTime) {
    let currentTime = dayjs().valueOf()
    let start = dayjs(form.beginTime).valueOf()
    let end = dayjs(form.endTime).valueOf()

    if (record == 'beginTime') {
      if (start >= end) {
        form.beginTime = ''
        return ElMessage.error('开始时间不能大于结束时间')
      }
    } else if (endTime == 'endTime') {
      if (start >= end) {
        form.endTime = ''
        return ElMessage.error('结束时间不能小于开始时间')
      }
    }
  }
}
const handlerDel = (index) => {
  tableData.value.splice(index, 1)
}

const handlerSubmit = async () => {
  const { type } = route.query
  let ids = tableData.value.map((itc) => {
    return itc.id
  })
  form.type = type
  form.shopParam =
    (type == '2' &&
      targetBuyerDay.value &&
      targetNum.value &&
      `${targetBuyerDay.value},${targetNum.value}`) ||
    ''
  form.couponGoodsIds = ids.join(',')
  activeId.value = await couponCreate(form)
  tableData.value.map((itc) => {
    itc.activityId = activeId.value
  })
  await activityGoodsCreate(tableData.value)
  timeVisiable.value = true
}
// 禁用时间
const disabledDate = (date) => {
  
  return false;
}
const goodsSubmit = (record) => {
  let arr = record.map((itc, index) => {
    return {
      activityId: '',
      color: itc.productImg,
      goodName: itc.productName,
      actualPrice: itc.price,
      price: itc.price,
      rate: 0,
      amount: itc.commodityNum,
      promotionAmount: '',
      flag: 0,
      buyFlag: 0,
      buyLimit: 0,
      specifications: '',
      rateMoney: ''
    }
  })
  tableData.value.push(...arr)
}
onBeforeMount(() => {
  couponForm.value = {
    type: route.query.way,
    record: ''
  }
})
const reload = () => {
  router.replace(`/shopee/callCenter/coupon/couponEditer?way=detail&id=${activeId.value}&type=${route.query.type}`)
}
// 初始化数据
const initData = (data) => {
  formDetail.value = data
  // 商品数据
  tableData.value = data?.goods || []
  // 表单数据
  for (let key in form) {
    if (key == 'limitMax') {
      if (data[key]) {
        maxAmountCheck.value = '1'
        form[key] = data[key]
      } else {
        maxAmountCheck.value = '2'
      }
    } else {
      form[key] = data[key]
    }
  }
}
onMounted(async () => {
  // 初始化列表
  rewardChange()
  if (wayDisable.value()) {
    const res = await couponGet({ id: route.query.id })
    console.log(res, 'couponCom--res')
    initData(res)
  }
})
onMounted(() => {})
</script>

<style lang="scss" scoped>
* {
  box-sizing: border-box;
}

p {
  padding: 0;
  margin: 0;
}

.callcenter-coupon-detail {
  display: flex;
  width: 1264px;
  min-height: calc((100vh - 75px) - 72px);
  margin: 0 auto;
  flex-direction: column;

  .buyser-box {
    font-size: 14px;

    span {
      color: #333;
    }

    .text {
      font-size: 14px !important;
      color: #666 !important;
    }
  }

  .submit-btn {
    display: flex;
    justify-content: flex-end;
    padding: 16px 0;
    align-items: center;
  }

  .sunmit-shadow {
    background-color: #fff;
    box-shadow:
      0 0 16px 0 rgb(0 0 0 / 10%),
      0 2px 4px 0 rgb(0 0 0 / 10%);
  }

  .section-switch {
    display: flex;
    width: 100%;
    height: 36px;
    padding: 10px 12px;
    margin-bottom: 24px;
    background: #f6f6f6;
    justify-content: space-between;
    align-items: center;

    .section-switch-left {
      .title {
        padding-right: 4px;
      }
    }
  }

  .message-menoy {
    display: flex;
    width: 100%;
    justify-content: space-between;
    align-items: center;

    .message-menoy-left {
      font-size: 12px;
      color: #999;
    }
  }

  .coupon-type {
    margin-left: 6px;
    color: #666;
    background-color: #eee;
    border-style: none;
    border-radius: 2px;
  }

  .success {
    color: #5c7;
    background-color: #eaf9ef;
  }

  .coupon-detail-title {
    display: flex;
    align-items: center;

    h1 {
      margin: 24px 0;
      font-size: 24px;
      font-weight: 500;
      line-height: 26px;
    }
  }

  .coupon-detail-main {
    position: relative;
    padding: 24px;
    margin-bottom: 16px;
    background-color: #fff;
    border-radius: 4px;
    box-shadow: 0 1px 4px 0 rgb(0 0 0 / 12%);

    .detail-header {
      margin-bottom: 24px;
      font-size: 18px;
      font-weight: 500;
      line-height: 20px;
      color: #333;
    }

    .base-detail {
      .content {
        display: flex;

        .active {
          position: relative;
          display: inline-block;
          height: 18px;
          padding: 0 4px;
          margin-left: 8px;
          font-size: 12px;
          font-weight: 500;
          line-height: 18px;
          vertical-align: middle;
          background-color: #fff;
          border: 1px solid transparent;
          border-right: 0;
          border-bottom-left-radius: 2px;
          border-top-left-radius: 2px;
          box-sizing: border-box;
        }

        .default {
          color: #666;
          background-color: #eee;
        }

        .danger {
          color: #ee4d2d;
          background-color: #fff1f0;
        }

        .success {
          color: #5c7;
          background-color: #eaf9ef;
        }

        .content-item {
          flex: 1;

          &:nth-of-type(1) {
            .coupon-item {
              position: relative;
              display: flex;
              width: auto;
              height: 64px;
              padding: 12px 28px 12px 12px;
              margin: 0 16px 16px 0;
              overflow: hidden;
              cursor: pointer;
              border: 1px solid #e5e5e5;
              border: none;
              border-radius: 4px;
              box-shadow: 0 0 17px 0 #e2e2e2;
              align-items: center;

              .img {
                width: 24px;
                height: 24px;
                margin: 8px 16px 8px 8px;
                fill: #ee4d2d;
              }

              .dui {
                position: absolute;
                top: 0;
                right: 0;
                width: 28px;
                height: 28px;
                background-color: #ee4d2d;
                border-top-right-radius: 4px;

                .dui-icon {
                  position: absolute;
                  top: 40%;
                  right: -20%;
                  transform: translate(-50%, -50%);
                }

                .dui-l {
                  position: absolute;
                  width: 0;
                  height: 0;
                  border-top: 28px solid transparent;
                  border-left: 28px solid #fff;
                }
              }
            }

            p {
              padding-top: 4px;
              font-size: 12px;
              line-height: 16px;
              color: #666;
            }

            .time-line {
              position: relative;
              display: inline-block;
              width: 20px;
              height: 32px;

              &::before {
                position: absolute;
                top: 50%;
                left: 50%;
                width: 16px;
                height: 1px;
                background-color: #bababa;
                content: '';
                transform: translate(-50%, -50%);
              }
            }

            .input-sunf {
              display: inline-block;
              width: 1px;
              height: calc(100% - 14px);
              margin-left: 8px;
              vertical-align: middle;
              background: #eee;
            }

            .tips {
              margin-top: 4px;
              font-size: 12px;
              color: #666;

              p {
                padding-top: 0;
              }
            }
          }

          &:nth-of-type(2) {
            display: flex;
            flex-direction: column;
            align-items: center;

            .img {
              width: 300px;
              height: 304px;

              img {
                width: 100%;
              }
            }

            p {
              margin-top: 16px;
              font-size: 12px;
              line-height: 1.6;
              color: #666;
            }
          }
        }
      }
    }

    .reward-settings {
      .content {
        .content-item {
          flex: 1;

          p {
            padding-top: 4px;
            font-size: 12px;
            line-height: 16px;
            color: #666;
          }

          .time-line {
            position: relative;
            display: inline-block;
            width: 20px;
            height: 32px;

            &::before {
              position: absolute;
              top: 50%;
              left: 50%;
              width: 16px;
              height: 1px;
              background-color: #bababa;
              content: '';
              transform: translate(-50%, -50%);
            }
          }

          .input-sunf {
            display: inline-block;
            width: 1px;
            height: calc(100% - 14px);
            margin-left: 8px;
            vertical-align: middle;
            background: #eee;
          }

          .tips {
            margin-top: 4px;
            font-size: 12px;
            color: #666;

            p {
              padding-top: 0;
            }
          }

          :deep(.el-input-group__prepend) {
            background-color: #fff;
          }
        }
      }
    }

    .coupon-display {
      .content {
        .content-item {
          flex: 1;

          p {
            padding-top: 4px;
            font-size: 12px;
            line-height: 16px;
            color: #666;
          }

          .time-line {
            position: relative;
            display: inline-block;
            width: 20px;
            height: 32px;

            &::before {
              position: absolute;
              top: 50%;
              left: 50%;
              width: 16px;
              height: 1px;
              background-color: #bababa;
              content: '';
              transform: translate(-50%, -50%);
            }
          }

          .input-sunf {
            display: inline-block;
            width: 1px;
            height: calc(100% - 14px);
            margin-left: 8px;
            vertical-align: middle;
            background: #eee;
          }

          .tips {
            margin-top: 4px;
            font-size: 12px;
            color: #666;

            p {
              padding-top: 0;
            }
          }

          /* :deep(.el-input-group__prepend) {
            background-color: #fff;
          }
*/
          .coupon-display-box {
            width: 100%;

            .all-text {
              font-size: 14px;
              color: #333;
            }

            .all-desc {
              font-size: 12px;
              line-height: 14px;
              color: #c19416;
            }

            .header {
              display: flex;
              align-items: flex-end;
              justify-content: space-between;

              .left {
                color: #999;

                span {
                  &:nth-of-type(1) {
                    font-weight: 500;
                    color: #3f3f3f;
                  }
                }
              }
            }

            .content-table {
              margin-top: 16px;
              vertical-align: middle;

              :deep(.el-table th.el-table__cell) {
                font-size: 14px;
                font-weight: 400;
                background-color: #f5f5f5;
              }

              .system-box {
                display: flex;
                overflow: scroll-x;

                .system-item {
                  width: 32px;
                  height: 32px;

                  img {
                    width: 100%;
                    max-height: 100%;
                  }
                }

                .system-title {
                  width: 250px;
                  margin-left: 8px;
                  overflow: hidden;
                  text-overflow: ellipsis;
                  white-space: nowrap;
                }
              }
            }
          }
        }
      }
    }
  }

  .message {
    font-size: 12px;
    line-height: 16px;
    color: #ffbf00 !important;
  }
}
</style>
