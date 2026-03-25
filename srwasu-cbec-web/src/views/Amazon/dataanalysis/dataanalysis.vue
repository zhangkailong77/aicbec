<template>
  <div>
    <div class="data-timer">
      <span class="tit">统计时间：</span>
      <el-date-picker
        v-model="value2"
        type="month"
        placeholder="选择月"
      />
      <div class="update">更新</div>
    </div>
    <div class="data-header">
      <div class="div">
        <div class="tit">起草订单个数</div>
        <div class="cont">21</div>
        <div class="fot">
          环比上周：<span>+10.53%</span>
        </div>
      </div>
      <div class="div">
        <div class="tit">起草订单金额(美元)</div>
        <div class="cont">0</div>
        <div class="fot">
          环比上周：<span>+10.53%</span>
        </div>
      </div>
      <div class="div">
        <div class="tit">支付订单个数</div>
        <div class="cont">0</div>
        <div class="fot">
          环比上周：<span>+10.53%</span>
        </div>
      </div>
      <div class="div">
        <div class="tit">支付订单金额(美元)</div>
        <div class="cont">0</div>
        <div class="fot">
          环比上周：<span>+10.53%</span>
        </div>
      </div>
      <div class="div">
        <div class="tit">比单价(美元)</div>
        <div class="cont">0</div>
        <div class="fot">
          环比上周：<span>+10.53%</span>
        </div>
      </div>
      <div class="div">
        <div class="tit">支付买家人数</div>
        <div class="cont">0</div>
        <div class="fot">
          环比上周：<span>+10.53%</span>
        </div>
      </div>
    </div>
    <div class="myEcharts-div">
      <div ref="myEcharts" style="width: 100%; height: 100%"></div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import echarts from '@/plugins/echarts';
import {onMounted } from "vue";
const myEcharts = ref(null)

const value2 = ref('')

const option = {
  xAxis: {
    type: 'category',
    data: [
      '2023年6月1日', '2023年7月1日', 
      '2023年8月1日', '2023年9月1日', 
      '2023年10月1日','2023年11月1日', 
      '2023年12月1日','2024年1月1日']
  },
  yAxis: {
    type: 'value'
  },
  series: [
    {
      data: [150, 230, 224, 218, 135, 147, 260,200],
      type: 'line',
      symbol: 'none'
    },{
      data: [100, 200, 150, 220, 130, 140, 250,150],
      type: 'line',
      symbol: 'none'
    },{
      data: [80, 100, 90, 200, 110, 100, 200,260],
      type: 'line',
      symbol: 'none'
    }
  ]
};

onMounted(()=>{
  const echart =  echarts.init(myEcharts.value)
  echart.setOption(option)
})

</script>

<style scoped >

.data-timer{
  display: flex;
  align-items: center;
  justify-content: flex-end;
}

.data-timer .tit{
  font-size: 13px;
}

.data-timer .update{
  width: 50px;
  height: 30px;
  margin-left: 10px;
  font-size: 12px;
  line-height: 30px;
  text-align: center;
  background: #f7c24e;
  border-radius: 3px;
}

.data-header{
  display: flex;
  justify-content: space-between;
  margin-top: 30px;
  
}

.data-header .div{
  padding: 30px 20px;
  margin-right: 20px;
  border: 1px solid #d1d1d1;
  flex: 1;
}

.data-header .div:last-child{
  margin-right: 0;
}

.data-header .div .tit{
  font-size: 15px;
  color: #666;
}

.data-header .div .cont{
  margin: 20px 0;
  font-size: 35px;
  font-weight: 700;
  color: #333;
}

.data-header .div .fot{
  font-size: 15px;
  font-weight: 500;
  color: #666;
}

.data-header .div .fot span{
  color: #ff3f3f;
}

.myEcharts-div{
  width: 100%;
  height: 500px;
}
</style>
