<template>
  <div class="">
    <div class="visuali-header">
      <div class="div" style="margin-right: 25px;">
        <div class="div-header div-head1"></div>
        <div class="div-content">
          <div class="tit">花费</div>
          <div class="fot">
            $<span class="span1">17.55</span>
            <span class="span2">总计</span>
          </div>
        </div>
      </div>
      <div class="div" style="margin-right: 25px;">
        <div class="div-header div-head2"></div>
        <div class="div-content">
          <div class="tit">销售额</div>
          <div class="fot">
            $<span class="span1">17.55</span>
            <span class="span2">总计</span>
          </div>
        </div>
      </div>
      <div class="div" style="margin-right: 25px;">
        <div class="div-header div-head3"></div>
        <div class="div-content">
          <div class="tit">花费</div>
          <div class="fot">
            <span class="span1">17.55%</span>
            <span class="span2">总计</span>
          </div>
        </div>
      </div>
      <div class="div">
        <div class="div-header div-head4"></div>
        <div class="div-content">
          <div class="tit">花费</div>
          <div class="fot">
            <span class="span1">17.55</span>
            <span class="span2">总计</span>
          </div>
        </div>
      </div>
    </div>
    <div class="myEcharts-div">
      <div ref="myEcharts" style="width: 100%; height: 100%"></div>
    </div>
    
  </div>
</template>

<script lang="ts" setup>
import echarts from '@/plugins/echarts';
import {onMounted } from "vue";
const myEcharts = ref(null)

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
    },{
      data: [50, 80, 100, 150, 100, 90, 150,200],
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
.visuali-header{
  display: flex;
  padding: 10px 20px;
  justify-content: space-between;
  margin-top: 30px;
}

.visuali-header .div{
  flex: 1;
}

.div-header{
  width: 100%;
  height: 6px;
  border-radius: 3px;
}

.div-head1{
  background: #008296;
}

.div-head2{
  background: #5f8fb2;
}

.div-head3{
  background: #c0804a;
}

.div-head4{
  background: #316167;
}

.div-content{
  padding: 20px;
}

.div-content .tit{
  font-size: 20px;
  font-weight: 700;
  color: #333;
}

.div-content .fot{
  margin-top: 20px;
}

.div-content .fot .span1{
  font-size: 30px;
}

.div-content .fot .span2{
  margin-left: 10px;
  font-weight: 700;
}

.myEcharts-div{
  width: 100%;
  height: 500px;
}
</style>
