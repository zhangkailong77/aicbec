<template>
  <div class="box">
    <div class="box-header">
      <div class="box-header-left">
        <div class="div" v-for="(item, index) in gameTypes" :key="index">
          <div class="div-header">
            <img class="img" :src="item.img" />
            <span class="tit">{{ item.title }}</span>
          </div>
          <div class="div-foter">{{ item.count }}</div>
        </div>
      </div>
      <div class="box-header-right">
        <div class="box-header-right-tit"></div>
        <div class="box-header-content">
          <div class="head-div">
            <img class="head-img" :src="store.user.avatar" />
            <div class="camera" v-if="false">
              <img class="camera-img" src="@/assets/imgs/camera.png" />
            </div>
          </div>
          <div class="head-name">{{ store.user.nickname || '' }} ，早上好</div>
          <div class="head-date">{{dateTime()}}</div>
          <div class="head-tisp">人生总有起起落落，心灵鸡汤教会你如何在困境中保持信心，勇往直前。</div>
        </div>
      </div>
    </div>
    <div class="box-foter">
      <div class="box-foter-left">
        <div class="box-foter-banner-box">
          <div class="box-foter-title">
            <span>当前进行中</span>
          </div>
          <div class="box-foter-banner">
            <el-carousel :interval="5000" autoplay arrow="always" indicator-position="none">
              <el-carousel-item v-for="(item,index) in listCom(schedulesIng)" :key="index">
                <div class="el-carousel__item-box">
                  <div class="el-carousel__item-div" v-for="(its,indes) in item" :key="indes">
                    <div class="tit">{{ its.name }}</div>
                    <div :class="`${its.title==='评审中' ? 'div waring' : 'div'}`">{{ its.title }}</div>
                  </div>
                </div>
              </el-carousel-item>
            </el-carousel>
          </div>
        </div>
        <div class="box-foter-statistics">
          <div class="div system">
            <div class="div-header">
              <img class="imgs" src="@/assets/imgs/system-icon1.png" />
              <span class="txt">竞赛系统练习人数统计</span>
            </div>
            <div class="systemEcharts-div">
              <div ref="systemEcharts" style="width: 100%; height: 100%"></div>
            </div>
          </div>
          <div class="div daily">
            <div class="div-header">
              <img class="imgs" src="@/assets/imgs/system-icon2.png" />
              <span class="txt">每日竞赛练习人数统计</span>
            </div>
            <div class="dailyEcharts-div">
              <div ref="dailyEcharts" style="width: 100%; height: 100%"></div>
            </div>
          </div>
        </div>
      </div>
      <div class="box-foter-right">
        <div class="box-foter-header">
          <img class="images" src="@/assets/imgs/region.png" />
          <span>报名省份团队数量比例</span>
        </div>
        <div class="box-foter-box">
          <div class="left">
            <div class="tit">报名最多区域</div>
            <div class="area">{{ maxCount()?.province || '暂无' }}</div>
            <div class="number">
              <span>{{ maxCount()?.count || 0 }}</span>个
            </div>
          </div>
          <div class="team-box">
            <div ref="teamEcharts" style="width: 100%; height: 100%"></div>
          </div>
        </div>
        <div class="box-foter-box-foter">
          <div ref="mapEcharts" style='width: 100%;height: 400px;'></div>
        </div>
      </div>
    </div>
  </div>
</template>
<script lang="ts" setup>
import { teamsChart } from '@/api/race/teams/index'
import { page as schedulesPage, getIndexAll } from '@/api/race/schedules/index'
import { countsGet2, countsGet1 } from '@/api/race/counts/index'
import img1 from '@/assets/imgs/icon1.png'
import img2 from '@/assets/imgs/icon2.png'
import img3 from '@/assets/imgs/icon3.png'
import img4 from '@/assets/imgs/icon4.png'
import img5 from '@/assets/imgs/icon5.png'
import img6 from '@/assets/imgs/icon6.png'
import img7 from '@/assets/imgs/icon7.png'
import img8 from '@/assets/imgs/icon8.png'


import dayjs from 'dayjs';
import echarts from '@/plugins/echarts';

import provinces from "../province"
import mapJson from "../map.json"
import { useUserStore } from '@/store/modules/user'
const store = useUserStore()
const dailyEcharts = ref(null)
const systemEcharts = ref(null)
const teamEcharts = ref(null)
const mapEcharts = ref(null)
const personData = ref([])
const gameTypes = ref([{
  img: img1,
  title: '赛程数量',
  count: ''
}, {
  img: img2,
  title: '参赛院校数量',
  count: ''
}, {
  img: img3,
  title: '评委专家库人数',
  count: ''
}, {
  img: img4,
  title: '团队数量',
  count: ''
}, {
  img: img5,
  title: '总参赛人数',
  count: ''
}, {
  img: img6,
  title: '累计方案作品产生量',
  count: ''
}, {
  img: img7,
  title: '累计直播作品产生量',
  count: ''
}, {
  img: img8,
  title: '竞赛训练总人次数',
  count: ''
}])
const schedulesIng = ref([])
//竞赛系统练习人数统计
const system = {
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      label: {
        backgroundColor: '#6a7985'
      }
    }
  },
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  },
  xAxis: [
    {
      type: 'category',
      boundaryGap: false,
      data: ['1', '2', '3', '4', '5', '6', '7', '8', '9', '10', '11', '12']
    }
  ],
  yAxis: [
    {
      type: 'value'
    }
  ],
  series: [
    {
      name: '练习总人数',
      type: 'line',
      stack: 'Total',
      smooth: true,
      lineStyle: {
        width: 0
      },
      showSymbol: false,
      areaStyle: {
        opacity: 0.8,
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          {
            offset: 0,
            color: '#F0923A'
          },
          {
            offset: 0.5,
            color: '#F0923A'
          }, {
            offset: 1,
            color: '#fff'
          }
        ])
      },
      emphasis: {
        focus: 'series'
      },
      data: [140, 232, 101, 264, 90, 340, 250, 140, 232, 101, 264, 90, 340, 250]
    }
  ]
};


//每日竞赛练习人数统计
const Daily = {
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow'
    }
  },
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  },
  xAxis: [
    {
      type: 'category',
      data: [],
      axisTick: {
        alignWithLabel: true
      }
    }
  ],
  yAxis: [
    {
      type: 'value'
    }
  ],
  series: [
    {
      name: '练习总人数',
      type: 'bar',
      barWidth: '30%',
      data: [10, 52, 200, 334, 390, 330, 220],
      itemStyle: {
        color: '#1EB1C8'
      }
    }
  ]
};
const dateTime = computed(()=> {
  return () => {
    return dayjs().format('YYYY-MM-DD')
  }
})
//报名省份团队数量比例  teamsNumber
const teamsNumber = reactive({
  series: [
    {
      type: 'pie',
      radius: ['100%', '70%'],
      label: {
        show: false,
        position: 'center',
        // formatter: '{percent|{d}}% \n {name|{b}}  ',
        formatter: '{percent|{d}}% \n {active|报名占比}  ',
        // formatter: '{d}%'+ '\n' + '共发布活动',
        rich: {
          name: {
            color: '#2892E8',
            lineHeight: 28,
            fontSize: 15,
            fontWeight: 'bold'
          }
        }
      },
      emphasis: {
        label: {
          show: true,
          fontSize: 14,
          fontWeight: 'bold'
        }
      },
      labelLine: {
        show: false
      },
      data: [
        { value: 2048, name: '名称安安' },
        { value: 735, name: 'Direct' },
        { value: 580, name: 'Email' }
      ]
    }
  ]
})
// 团队数量统计
const maxCount = computed(() => {
  return () => {
    let newArr = personData.value.sort((a, b) => b.count - a.count)
    return newArr[0]

  }
})
const raceCount = computed(() => {
  return (arr) => {
    const currentTime = dayjs().valueOf()
    let raceArr = []
    arr.map(itc => {
      // 竞赛时间
      let startTime = dayjs(itc.startTime).valueOf();
      let endTime = dayjs(itc.endTime).valueOf();
      let pendTime = dayjs(itc.pendTime).valueOf();

      console.log(itc.startTime ,itc.endTime,dayjs(currentTime).format('YYYY-MM-DD HH:mm:ss') ,currentTime >= startTime && currentTime <= endTime)
      if (currentTime >= startTime && currentTime <= endTime) {
        raceArr.push({ title: '竞赛进行', ...itc })
      }else if(currentTime >=startTime && currentTime<=pendTime){
        raceArr.push({ title: '评审中', ...itc })

      }
    })
    return raceArr
  }
})
const listCom = computed(()=> {
  return arr => {
    const arrList = [];
    console.log(arr)
    arr.map((itc,index) => {
     if((index) % 4 == 0){
      arrList.push([itc])
     }else{
      arrList[arrList.length-1].push(itc)
     }
    })
    console.log(arrList,'arrList0---',arr)
      return arrList
  }
})
const schedulesFun = async () => {
  const { list } = await schedulesPage({ pageNo: 1, pageSize: 100 })
  schedulesIng.value = raceCount.value(list)
}
const getIndexAllFun = async () => {
  const res = await getIndexAll()
  gameTypes.value.map((itc, index) => {
    itc.count = res[index][index] || ''
  })
}
// 按日
const countsDay = async () => {
  const res = await countsGet2()
  let xAxis = []
  let xData = []
  const now = dayjs().daysInMonth();
  for (let i = 1; i <= now; i++) {
    xAxis.push(i)
  }
  let arrData = []
  res.map((itc, index) => {
    let nows = dayjs(itc.day)
    if (nows.month() == dayjs().month()) {
      if (itc.count) {
        arrData.push({ id: nows.format('DD') * 1, value: itc.count })
      }
    }
  })
  console.log(arrData,'arrData----数据---value')
   xAxis.map(itc => {
    let index = arrData.findIndex(itv => itv.id == itc)
    if (index != -1) {
      xData.push(arrData[index].value)
    } else {
      xData.push(0)
    }
  })
  console.log(xData,'xData----数据---value')

  Daily.xAxis[0].data = xAxis
  Daily.series[0].data = xData
}
// 按月
const countsMonth = async () => {
  const res = await countsGet1()
  console.log(res, 'res----1')
  let xAxis = ['1', '2', '3', '4', '5', '6', '7', '8', '9', '10', '11', '12']
  let xData = []
  res.map((itc, index) => {
    let now = dayjs(itc.month).valueOf()
    const startOfYear = dayjs().startOf('year').valueOf();
    const endOfYear = dayjs().endOf('year').valueOf();
    if (now >= startOfYear && now <= endOfYear) {
      xData.push({ id: dayjs(itc.month).format('MM') * 1, value: itc.count || 0 })
    }
  })
  let newData = []
  xAxis.map(itc => {
    let index = xData.findIndex(itv => itc == itv.id)
    if (index != -1) {
      newData.push(xData[index].value)
    } else {
      newData.push(0)

    }

  })
  console.log(newData)
  system.series[0].data = newData


}
onMounted(async () => {
  await schedulesFun()
  await getIndexAllFun()
  await countsDay()
  await countsMonth()
  const res = await teamsChart()
  personData.value = res
  console.log(res)
  const systemEchart = echarts.init(systemEcharts.value) //竞赛系统练习人数统计
  systemEchart.setOption(system)

  const dailyEchart = echarts.init(dailyEcharts.value) //每日竞赛练习人数统计
  dailyEchart.setOption(Daily)

  const teamEchart = echarts.init(teamEcharts.value) //报名省份团队数量比例

  teamsNumber.series[0].data = personData.value.map(itc => {
    return {
      name: itc.province,
      value: itc.count
    }
  })
 
  teamEchart.setOption(teamsNumber)
  console.log("team"+teamEchart)

  for (var i = 0; i < provinces.length; i++) {
    let index = personData.value.findIndex(itc => itc.province == provinces[i].label)
    if (index != -1) {
      provinces[i].value = personData.value[index].count
    } else {
      provinces[i].value = 0
    }
  }

  console.log('provinces', provinces)

  const mapEchart = echarts.init(mapEcharts.value)

  loadMap(mapJson, "china"); //初始化全国地图

  function loadMap(mapCode, name) {
    echarts.registerMap(name, mapCode);
    var option = {
      tooltip: {
        show: true,
        formatter: function (params) {
          console.log(params,'hhhhhhhhhhh')
          if (params.data) return params.data["label"] + "：" + params.data["value"];
        },
      },
      visualMap: {
        show: false,
        type: "continuous",
        text: ["", ""],
        showLabel: true,
        left: "5",
        min: 0,
        max: maxCount.value()?.count || 100,
        inRange: {
          color: ["#edfbfb", "#b7d6f3", "#40a9ed", "#3598c1", "#215096"],
        },
        splitNumber: 0,
      },
      series: [
        {
          zoom: 1.25,
          name: "MAP",
          type: "map",
          mapType: name,
          selectedMode: "false", //是否允许选中多个区域
          itemStyle: {
            borderWidth: 0.3,
          },
          label: {
            normal: {
              show: true,
            },
            emphasis: {
              show: true,
            },
          },
          data: provinces,
        },
      ],
    };
    mapEchart.setOption(option);
  }
})

</script>

<style scoped>
div {
  box-sizing: border-box;

}

.box {
  padding: 20px;
  box-sizing: border-box;
}

.box-header {
  display: grid;
  width: 100%;
  grid-template-columns: 1fr 400px;
}

.box-header-left {
  display: grid;
  grid-template-columns: repeat(4, 25%);
  grid-gap: 16px;
  margin-right: 60px;
}

.box-header-left .div {
  padding: 22px;
  cursor: pointer;
  background: #fff;
  border-radius: 12px;
  box-sizing: border-box;
}

.div-header {
  display: flex;
  align-items: center;
}

.div-header .img {
  width: 44px;
  height: 44px;
  margin-right: 16px;
}

.div-header .tit {
  font-family: "Source Han Sans";
  font-size: 16px;
  font-weight: 600;
  line-height: 28px;
  color: #000;
  background-clip: text;
}

.div-foter {
  margin-top: 17px;
  font-family: Inter;
  font-size: 26px;
  font-weight: 600;
  line-height: 28px;
  color: #000;
}

.box-header-right {
  padding: 20px;
  background: url("@/assets/imgs/account-icon.png");
  background-size: cover;
  border-radius: 24px;
  box-sizing: border-box;
  flex: 1;
}

.box-header-right-tit {
  display: flex;
  height: 21px;
  font-family: "Source Han Sans";
  font-size: 13px;
  font-weight: 400;
  line-height: 21px;
  color: #FFF;
  justify-content: flex-end;
}

.box-header-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  margin-top: 15px;
  text-align: center;
}

.head-div {
  position: relative;
  width: 60px;
  height: 60px;
  background: #3353D0;
  border-radius: 100%;
}

.head-div .head-img {
  width: 100%;
  height: 100%;
}

.camera {
  position: absolute;
  right: -5px;
  bottom: -5px;
  display: flex;
  width: 20px;
  height: 20px;
  background: #4769F0;
  border-radius: 100%;
  align-items: center;
  justify-content: center;
}

.camera .camera-img {
  width: 12px;
  height: 10px;
}

.head-name,
.head-date,
.head-tisp {
  margin-top: 10px;
  color: #fff;
}

.head-tisp {
  margin-top: 11px;
  opacity: .7;
}

.box-foter {
  display: grid;
  margin-top: 16px;
  grid-template-columns: 1fr 400px;
}

.box-foter-left {
  margin-right: 16px;
}

.box-foter-banner-box {
  position: relative;
  width: 100%;
  height: 174px;
  background: url("@/assets/imgs/banner.png");
  background-size: 100% 100%;
}

.box-foter-title {
  position: absolute;
  top: 0;
  left: 0;
  width: 130px;
  height: 38px;
  font-family: DOUYU;
  font-size: 16px;
  font-weight: 600;
  line-height: 38px;
  color: #FFF;
  text-align: center;
  background: #3353D0;
  border-radius: 10px 0 30px;
}

.box-foter-title span {
  display: inline-block;
  transform: skewX(-20deg);
}

.box-foter-banner {
  position: absolute;
  top: 50px;
  left: -20px;
  width: 70%;
  height: 120px;
}

.box-foter-banner .el-carousel {
  height: 120px;
}

.box-foter-banner ::v-deep .el-carousel__container {
  height: 100% !important;
}

.box-foter-banner ::v-deep .el-carousel__item {
  width: 90% !important;
  padding: 0 40px 0 100px;
}

.box-foter-banner ::v-deep .el-carousel__item-box {
  display: flex;
  display: grid;
  height: 100%;
  grid-template-columns: repeat(2, 1fr);
  grid-gap: 14px;
}

.box-foter-banner ::v-deep .el-carousel__item-div {
  display: flex;
  height: 50px;
  padding: 15px;
  background: #F5F8FC;
  border-radius: 6px;
  align-items: center;
  justify-content: space-between;
}

.box-foter-banner ::v-deep .el-carousel__item-div .tit {
  font-family: "Source Han Sans";
  font-size: 14px;
  font-weight: 400;
  line-height: 16px;
  color: #000;
}

.box-foter-banner ::v-deep .el-carousel__item-div .div {
  width: 73px;
  height: 24px;
  font-family: "HarmonyOS Sans SC";
  font-size: 14px;
  font-weight: 400;
  line-height: 24px;
  color: #25B359;
  text-align: center;
  background: rgb(37 179 89 / 15%);
  border-radius: 4px;
}

.box-foter-banner ::v-deep .el-carousel__item-div .div.waring {
  width: 73px;
  height: 24px;
  font-family: "HarmonyOS Sans SC";
  font-size: 14px;
  font-weight: 400;
  line-height: 24px;
  color: #f98a03;
  text-align: center;
  background: rgb(249 138 3/ 15%);
  border-radius: 4px;
}

.box-foter-banner ::v-deep .el-carousel__container .el-carousel__arrow {
  width: 24px;
  height: 24px;
  color: #3353D0;
  background: #EAEFFA;
  border-radius: 3px;
  box-shadow: 0 0 6px 0 rgb(51 83 208 / 50%);
}

.box-foter-banner ::v-deep .el-carousel__arrow--left {
  margin-left: 30px;
}

.box-foter-banner ::v-deep .el-carousel__arrow--right {
  margin-right: 40px;
}

.box-foter-statistics {
  display: grid;
  margin-top: 16px;
  grid-template-columns: repeat(2, 1fr);
  grid-gap: 14px;
}

.box-foter-statistics .div {
  height: 432px;
  padding: 20px;
  background: #fff;
  border-radius: 12px;
  box-sizing: border-box;
}

.box-foter-statistics .div .div-header .imgs {
  width: 32px;
  height: 32px;
  margin-right: 7px;
}

.box-foter-statistics .div .div-header .txt {
  font-family: "Source Han Sans";
  font-size: 16px;
  font-weight: 600;
  line-height: 28px;
  color: #3D3D3D;
  background-clip: text;
}

.box-foter-right {
  padding: 24px 22px 0;
  background: #fff;
  border-radius: 12px;
  box-sizing: border-box;
}

.dailyEcharts-div,
.systemEcharts-div {
  width: 100%;
  height: 350px;
}

.box-foter-header {
  display: flex;
  align-items: center;
}

.box-foter-header .images {
  width: 32px;
  height: 32px;
  margin-right: 7px;
}

.box-foter-header span {
  font-family: "Source Han Sans";
  font-size: 16px;
  font-weight: 600;
  line-height: 28px;
  color: #3D3D3D;
  background-clip: text;
}

.box-foter-box {
  display: flex;
  padding: 22px 30px;
  margin-top: 26px;
  background: #F5F7FA;
  border-radius: 12px;
  box-sizing: border-box;
  align-items: center;
  justify-content: space-between;
}

.box-foter-box .left .tit,
.box-foter-box .left .number {
  font-family: "PingFang SC";
  font-size: 14px;
  font-weight: 500;
  line-height: 22px;
  color: #4E5969;
}

.box-foter-box .left .area {
  margin-top: 10px;
  font-family: "PingFang SC";
  font-size: 20px;
  font-weight: 500;
  line-height: 28px;
  color: #1D2129;
}

.box-foter-box .left .number {
  margin-top: 10px;
}

.box-foter-box .left .number span {
  font-family: "PingFang SC";
  font-size: 28px;
  font-weight: 500;
  color: #1D2129;
}

.box-foter-box .team-box {
  width: 98px;
  height: 99px;
}

.box-foter-box-foter {
  width: 100%;
  margin-top: 0;
  box-sizing: border-box;
}
</style>
