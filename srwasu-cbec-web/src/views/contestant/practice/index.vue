<!--
 * @Author: lijiangdong
 * @Date: 2024-02-20 16:16:37
 * @LastEditTime: 2024-05-09 09:20:00
 * @LastEditors: maxing m1785110838@163.com
 * @FilePath: index.vue
 * @Description: 竞赛练习
-->

<template>
  <div class="page">
    <el-breadcrumb :separator-icon="ArrowRight" v-if="hide">
      <el-breadcrumb-item :to="{ path: '/contestant/index' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>竞赛练习</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-item">
      <div class="title-left flex pt-10px pb-20px justify-between items-center">
        <div class="flex items-center">
          <img width="25" height="25" src="@/assets/imgs/contestant/lx_icon.png" />
          <h2 style="margin: 0" class="pl-10px">竞赛练习</h2>
        </div>
        <el-button type="primary" link @click="downloadPracticeMaterial">
          <el-icon class="mr-5px"><Download /></el-icon>
          下载竞赛练习资料包
        </el-button>
      </div>
      <el-row :gutter="20">
        <el-col
:span="12" :class="`${index > 1 ? 'mt-20px' : ''}${item.stop ? ' not-open' : ''}`"
          v-for="(item, index) in menuList" :key="index">
          <div class="item">
            <div v-if="item.stop" class="item-tag">暂未开放</div>
            <img class="item-img" :src="item.img" />
            <div class="item-bottom flex items-center justify-between">
              <div class="bottom-context">
                <div class="text-18px font-bold">{{ item.title }}</div>
                <div class="text-14px pt-4px bottom-text">{{ item.describe }}</div>
              </div>
              
              <div v-if="item.stop" class="sub-btn btn-stop">进入练习</div>
              <div v-else class="button-container">
                <!-- <div class="sub-btn" @click="reset(item)">重置平台</div> -->
                <div class="sub-btn" @click="navTo(item)">进入练习</div>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ArrowRight, Download } from '@element-plus/icons-vue'
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

import { getTeamInfo as getTeamInfoApi } from '@/api/race/teamMenbers/index'
import { countsPage, countsCreate } from '@/api/race/counts/index'

import shopeeImg from '@/assets/imgs/contestant/test_img2.png'
import b2bImg from '@/assets/imgs/contestant/test_img5.jpg'
import lazadaImg from '@/assets/imgs/contestant/test_img6.jpg'
import tiktokImg from '@/assets/imgs/contestant/test_img1.png'
import expressImg from '@/assets/imgs/contestant/test_img3.png'
import amazonImg from '@/assets/imgs/contestant/test_img4.png'
import ozonImg from '@/assets/imgs/contestant/test_img9.png'
import router from '@/router'
import { uploadImgs, sellerInfoGet,sellerAmazonInfoGet,sellerOzonInfoGet,sellerInfoDeleted,sellerInfoAmazonDeleted,sellerInfoOzonDeleted } from '@/api/B2B/attestation/index'

const acount = ref(0)
const noPractice = ref(true)

const hide = ref(false)

async function getTeamInfo() {
  const res = await getTeamInfoApi()
  console.log(res)
  if (res && res.schedules) {
    // 判断竞赛是否开启
    const startTime = new Date(res.schedules.startTime).getTime()
    const endTime = new Date(res.schedules.endTime).getTime()
    const nowTime = new Date().getTime()
    if (nowTime > startTime && nowTime < endTime) {
      menuList.value.forEach((item) => {
        item.stop = true
      })
    }

    if (res && res.teamMenbers && res.teamMenbers.length > 0) {
      res.teamMenbers.forEach((item) => {
        if (item.type === 1) {
          acount.value = item.phone
        }
      })

      getCounts()
    }
  }
}

async function getCounts() {
  let createTime = [];
  let date = new Date(); // 确保 date 是一个 Date 对象

  // 获取今日日期 yyyy-MM-dd
  let day = String(date.getDate()).padStart(2, '0');
  let month = String(date.getMonth() + 1).padStart(2, '0'); // 月份从0开始，需要加1
  let year = date.getFullYear();

  let formattedDate = `${year}-${month}-${day}`;

  createTime.push(`${formattedDate} 00:00:00`);
  createTime.push(`${formattedDate} 23:59:59`);

  const res = await countsPage({
    pageNo: 1,
    pageSize: 10,
    acount: acount.value,
    createTime: createTime
  })
  console.log(res)
  if (res && res.list && res.list.length > 0) {
    noPractice.value = false
  }
}

async function createCounts() {
  const res = await countsCreate({
    acount: acount.value
  })
  console.log(res)
}

onMounted(() => {
  const userInfo = localStorage.getItem('user')
  if (userInfo) {
    const user = JSON.parse(userInfo)
    const userV = JSON.parse(user.v)
    const roles = userV.roles
    console.log('用户信息', userV.roles)
    let flag = false
    for (let i = 0; i < roles.length; i++) {
      if (roles[i] === 'duiyuan') {
        flag = true
      }
    }

    if (!flag) {
      hide.value = true
      menuList.value.forEach((item) => {
        item.stop = false
      })
    } else {
      getTeamInfo()
    }
  }
})

const menuList = ref([
  {
    id: 1,
    title: '【Shopee竞赛单元】',
    describe:
      'Shopee是一家面向亚洲市场的知名电商平台，提供广泛的商品种类，包括服装、家居用品、美妆产品、电子设备等，致力于连接全球供应商与消费者，为用户提供便捷的购物体验。',
    img: shopeeImg,
    url: '/shopeeLogin',
    stop: false
  },
  // {
  //   id: 3,
  //   title: '【Express速卖通竞赛单元】',
  //   describe:
  //     '速卖通是阿里巴巴集团旗下的一个面向全球消费者的在线零售服务平台，侧重于小额零售交易。',
  //   img: expressImg,
  //   url: '/smtAccount',
  //   stop: false
  // },
  {
    id: 4,
    title: '【Amazon亚马逊竞赛单元】',
    describe:
      '亚马逊以其强大的物流系统、客户服务以及Prime会员服务著称，为全球的消费者提供便捷的在线购物体验。',
    img: amazonImg,
    url: '/amazon',
    stop: false
  },
  // {
  //   id: 7,
  //   title: '【Ozon 竞赛单元】',
  //   describe:
  //     'Ozon Seller 中国是一个为中国卖家提供销售俄罗斯市场的平台。了解如何注册、上传商品、运送货物、收款和推广您的商品，以及Ozon的佣金和服务。',
  //   img: ozonImg,
  //   url: '/ozonLogin/login',
  //   stop: false
  // }
])

const navTo = async (item) => {
  localStorage.removeItem('orderList')
  localStorage.removeItem('orderList1')
  if (noPractice.value) {
    await createCounts()
  }

  localStorage.setItem('gourl', 'contestantPractice')
  let data = await sellerInfoGet()
  if (data.list.length > 0 && item?.url == '/shopeeLogin') {
    return '/shopee' && router.push('/shopee')
  }
  console.log(item?.url)
  return item?.url && router.push(item?.url)
  // return null;
}
const reset = async (item) => {
  console.log(item)
  // 显示确认框
  try {
    await ElMessageBox.confirm(
      '确定要重置平台吗？该操作不可撤销。',
      '重置确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
    );
    if(item.id==1){
    let data = await sellerInfoGet();
    console.log(data);
    if (data.list.length === 0) {
      ElMessage.error("未有信息");
      return;
    }
    console.log(data.list[0].id);
    // await sellerInfoDeleted(data.list[0].id);
    ElMessage.success("信息已删除");
  }else if(item.id==3){
    ElMessage.success("速卖通无重置");
}else if(item.id==4){
  let data = await sellerAmazonInfoGet();
    console.log(data);
    if (data.list.length === 0) {
      ElMessage.error("未有信息");
      return;
    }

    await sellerInfoAmazonDeleted(data.list[0].id);
    ElMessage.success("信息已删除");
}else if(item.id==7){
  let data = await sellerOzonInfoGet();
    console.log(data);
    if (data.list.length === 0) {
      ElMessage.error("未有信息");
      return;
    }

    await sellerInfoOzonDeleted(data.list[0].id);
    ElMessage.success("信息已删除");
}


  } catch (error) {
    ElMessage.info("已取消重置");
  }
};

// 下载竞赛练习资料包
const downloadPracticeMaterial = () => {
  const downloadUrl = 'https://cbec2025.oss-cn-beijing.aliyuncs.com/AI+跨境电商”创新应用大赛练习资料包.rar'; 
  if (downloadUrl) {
    window.open(downloadUrl, '_blank');
  } else {
    ElMessage.info('下载链接暂未配置，请联系管理员');
  }
};
</script>

<style lang="scss" scoped>
.page {
  position: relative;
  width: 100%;
  height: 100%;
  min-width: 1200px;
  padding: 20px;
  background-color: #f4f5f7;
  box-sizing: border-box;
}

.page-item {
  padding: 20px;
  margin-top: 20px;
  overflow: hidden;
  background-color: #fff;
  border-radius: 12px;
}

.item {
  position: relative;
  height: 360px;
  overflow: hidden;
  border: 1px solid #d8d8d8;
  border-radius: 8px;

  .item-img {
    width: 100%;
    height: 270px;
    object-fit: cover;
  }

  .item-bottom {
    height: 90px;
    padding: 0 24px;

    .bottom-context {
      width: 90%;
      padding-right: 20px;
      box-sizing: border-box;

      .bottom-text {
        display: -webkit-box;
        overflow: hidden;
        text-overflow: ellipsis;
        -webkit-box-orient: vertical;
        -webkit-line-clamp: 2;
      }
    }
  }

  .item-tag {
    position: absolute;
    top: 9px;
    left: -41px;
    display: flex;
    width: 140px;
    height: 30px;
    color: #fff;
    background: rgb(73 73 73);
    align-items: center;
    justify-content: center;
    transform: rotate(-40deg);
  }

  .sub-btn {
    display: flex;
    width: 120px;
    height: 40px;
    font-size: 15px;
    font-weight: 400;
    color: #fff;
    cursor: pointer;
    background: #e77323;
    border-radius: 4px;
    align-items: center;
    justify-content: center;
    transition: all 0.2s;

    &:hover {
      background: #e78b4e;
    }
  }

  .btn-stop {
    cursor: not-allowed;
  }
}

.not-open {
  .sub-btn {
    filter: grayscale(100%);
  }
}
.button-container {
  display: flex;
  gap: 10px; /* 按钮之间的间距 */
}
</style>
