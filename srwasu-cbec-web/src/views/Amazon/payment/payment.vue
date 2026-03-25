<template>
  <div class="payment">
    <div class="payment-tit">付款</div>
    <div class="payment-content">
      <div class="tit">预计转账日期：2018年5月28日*。但是,如果您的可用余额为0.00,则不会在次日期进行转账。</div>
      <div class="tisp">*转账最多需要3-5个工作日即可完成。请以实际转账金额为准。有关向您转账的日期的更多信息，请参阅帮助页面</div>
      <div class="paymentBtnBox">
        <div class="paymentBtn">申请转账</div>
      </div>
      <div class="paymentBox paymentTit">
        <div class="txt">结算日期</div>
        <div>
          <el-select
            class="select"
            v-model="value"
            placeholder="12月4,2017 19:47 GMT -0800-5月23日，2018 02: 37 gmt-0700（未结）"
            size="large"
          >
            <el-option
              v-for="item in options"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
          <div class="select-tisp">前一结算</div>
        </div>
      </div>
      <div class="paymentBox">
        <div class="txt">本期期初余额是多少？</div>
        <div class="box">
          <div>期初余额</div>
          <div>转入</div>
          <div class="box-right">
            <div class="box-right-head">-US$39.99</div>
            <div class="box-right-foter">
              <span>小计</span>
              <span>-US$39.99</span>
            </div>
          </div>
        </div>
      </div>

      <div class="paymentBox">
        <div class="txt">在此结算周期发生了哪些款项？</div>
        <div class="box">
          <div>向亚马逊支付的款项</div>
          <div>卖家再次付款</div>
          <div class="box-right">
            <div class="box-right-head">-US$39.99</div>
            <div class="box-right-foter">
              <span>小计</span>
              <span>-US$39.99</span>
            </div>
          </div>
        </div>
      </div>

      <div class="paymentBox">
        <div class="txt"></div>
        <div class="box">
          <div>订单</div>
          <div class="box-tit">
            <span>商品价格</span>
            <span>促销返点</span>
            <span>亚马逊所收费用</span>
          </div>
          <div class="box-right">
            <div class="box-right-head">-US$39.99</div>
            <div class="box-right-foter">
              <span>小计</span>
              <span>-US$39.99</span>
            </div>
          </div>
        </div>
      </div>

      <div class="paymentBox">
        <div class="txt"></div>
        <div class="box">
          <div>退款</div>
          <div class="box-tit">
            <span>商品价格</span>
          </div>
          <div class="box-right">
            <div class="box-right-head">-US$39.99</div>
            <div class="box-right-foter">
              <span>小计</span>
              <span>-US$39.99</span>
            </div>
          </div>
        </div>
      </div>

      <div class="paymentBox">
        <div class="txt"></div>
        <div class="box">
          <div>预留金额</div>
          <div class="box-tit">
            <span>预留金额</span>
          </div>
          <div class="box-right">
            <div class="box-right-head">-US$39.99</div>
            <div class="box-right-foter">
              <span>小计</span>
              <span>-US$39.99</span>
            </div>
          </div>
        </div>
      </div>

      <div class="paymentBox">
        <div class="txt">结算金额是多少？</div>
        <div class="box">
          <div>期末金额</div>
          <div>总金额</div>
          <div class="box-right">
            <div class="box-right-head" style="color: #000;">-US$39.99</div>
          </div>
        </div>
      </div>

      <div class="paymentBox">
        <div class="txt">您何时收到转账？</div>
        <div class="box" style="border-bottom: none">
          <div>转账金额 预计转账日期为：2018年5月28日*</div>
          <div class="box-right">
            <div class="box-right-head" style="color: #000;border-bottom: none">-US$39.99</div>
          </div>
        </div>
      </div>

      <div class="paymentBox">
        <div class="txt"></div>
        <div class="box-btn">
          <div class="box-btn-txt">*转账最多需要3-5个工作日即可完成，当前显示的金额为预计金额，实际转账金额可能根据您的卖家账户中的新活动（包括商品享销售额、</div>
          <div class="box-right-btn" style="flex: none;">申请转账</div>
        </div>
      </div>

    </div>
  </div>
</template>

<script lang="ts" setup name="Payment">
import { ref } from "vue"
const value = ref('')

const options = [
  {
    value: 'Option1',
    label: '12月4,2017 19:47 GMT -0800-5月23日，2018 02: 37 gmt-0700（未结）',
  }
]

</script>

<style scoped >
.payment{
  padding: 30px 50px;
}

.payment-tit{
  font-size: 13px;
  font-weight: 600;
}

.payment-content{
  margin-top: 20px;
}

.payment-content .tit{
  font-size: 16px;
  font-weight: 600;
}

.payment-content .tisp{
  font-size: 15px;
  color: #666;
}

.paymentBtnBox{
  display: flex;
  flex-direction: row;
  justify-content: flex-end;
}

.paymentBtn{
  width: 100px;
  height: 30px;
  line-height: 30px;
  text-align: center;
  background: #f7c24e;
  border: 1px solid #797979;
  border-radius: 3px;
}

.paymentBox{
  display: flex;
  flex-direction: row;
}

.paymentBox div{
  flex: 1;
}

.paymentBox .txt{
  font-size: 13px;
}

.select{
  width: 100%;
}

.select-tisp{
  font-size: 12px;
  color: #64a8ef;
}

.paymentTit{
  margin-block: 20px;
}

.paymentBox .box{
  display: flex;
  margin-top: 15px;
  border-bottom: 1px solid #e5e5e5;
}

.box-tit{
  display: flex;
  flex-direction: column;
}

.box-right{
  display: flex;
  flex-direction: column;
  align-items: flex-end;
  justify-content: flex-end;
}

.box-right div{
  width: 100%;
  padding: 10px 0;
  text-align: right;
}

.box-right-head{
  color: #ff5e5e;
  border-bottom: 1px solid #e5e5e5;
}

.box-right-foter{
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: space-between;
}

.box-btn{
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: space-between;
}

.box-right-div{
  display: flex;
  width: 100px;
  flex-direction: row;
  align-items: center;
  justify-content: flex-end;
}

.box-btn-txt{
  font-size: 13px;
}

.box-right-btn{
  width: 100px;
  height: 30px;
  margin-left: 200px;
  line-height: 30px;
  text-align: center;
  background: #f7c24e;
  border: 1px solid #797979;
  border-radius: 3px;
}
</style>