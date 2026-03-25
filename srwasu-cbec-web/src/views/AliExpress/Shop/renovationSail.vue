<!--
 * @Author: zuoben 1214237256@qq.com
 * @Date: 2024-01-18 15:31:16
 * @LastEditors: zuoben 1214237256@qq.com
 * @LastEditTime: 2024-02-29 10:56:23
 * @FilePath: \srwasu-cbec-web\src\views\AliExpress\Shop\shopInforSail.vue
 * @Description: 店铺装修
-->
<template>
  <div>
    <el-card class="box-card">
      <div class="title-cls"> 店铺管理</div>
      <div>基本信息</div>
      <el-divider />

      <el-form label-width="120px">
        <el-form-item label="样式编辑">
          <el-row :gutter="12">
            <el-col
:span="12" :class="siteItemIsAcitive == 1 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(1, 0)">
              <el-card shadow="hover" class="imgcard">
                <img
                  src="data:image/png;base64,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"
                  alt="" class="image" />
              </el-card>
            </el-col>
            <el-col
:span="12" :class="siteItemIsAcitive == 2 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(2, 0)">
              <el-card shadow="hover" class="imgcard">
                <img
                  src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAFoAAABfCAYAAABoZdCxAAAOUklEQVR4Xu2dZ6sVOxSGx9479ooiiL2XD4L/wb+pv8H6SRBU7CD2LvZeL0/g3ay7bjLJzD575nh1g5xz9mSSlTdvVsuaccKxY8d+VX8/I0dgAkAfPXp05AP9yQMcP368+gt0Bwz4C3QHIDNEEdC/fv2qJkyY0JFI/89h/gLd0boWAR2TpZTlpe06mu9gmGHl4n77ye34VkAzSKmgqXY5wUYJvEBqK4MHGVlzfbUC+vPnz9WdO3eqb9++/QuPKVOmVAsXLqxevnwZrlmQ7eSmTp1arVmzppoxY0ZoUyLoWALflI1+bHs/AJeQrhXQr1+/rk6cOFF9/fq1mjhxYpCDwWbOnFmtXbu2unHjRvXx48ewyh7Inz9/VnPmzKmOHDkSFqVroAWKB6vpQjaVuzHQDADQZ86cqSZPnhz+adtMmzatWrp0afX8+fOwCKntRLtt27YFwLVIua3XFIg6Fg7bV5sdOBTQqAqA1sCohBUrVlRv374dfGe3lnQ7u2Djxo3VrFmzOgP6x48fQaXxj9/bfJB/0qRJ1cqVKwckKSVKY6Dp+NWrV4HRMaAXL14c9DcCAagHmkki8MGDB6v58+e3mW+re9hh165dC7Lxu/cYYgYutiuYD7KvXr16QJISho8J0Nr2MBqgb9++HUAW263A379/HwC9YMGCVqC1uQlwr1+/Xj158mQoRtPPvn37Aqub6PlGQMuQwGiMIeyUMWTyeBGs9K1btyoA1QJYVnMPC3L48OFgDLv6IM/Tp0+DfcEgt/0gPwYfkowcaDyKK1euVLh51rPAyC1btiyw5suXL8m5TJ8+vdq8eXPwUrr8yEYMO6ZUovTzyFQH7ABsywytLkLYlbZukP1dO0GsL/FFhwVoLO5HXgiFfdKnRPZGqkMdA/LNmzfDn1Z1jMVExnMfAAq51q1bF1RHk08roNFzp06dCuPgXbT5lLCgTb+jvAeZ2c0yhn6suligMdAM9unTp+AqYRiaBhpSH/z83XaDyLFhw4Yoo8ccaAzdvXv3ktFfnU+KbluyZEn14sWLgcFsulijZG2qb81JAcvcuXNH53VICJvrYOASZ5970W8Ykp07dwav5cOHD413RB8g+zEPHToU/OgSb0P3NlYd3AjQp0+fDgEJDE0B7fUw+o1/O3bsCIknVI/X8ZbdMY9Fk0uN6XdHKQlK+oUo7OY9e/aEVENnQAOydXNybCN1iqC7du0KURogxKLHXD9dXrfuJ/ISO1igS2UZitGATJRnDZxnlA1ohgXa9lU6wVg7C17Kc4jthN6ABmTLyJjLlgIa1cFWbMrosQC7Dui6BewN6GFUBwEPOrop0CVMzi1GE6BtX+MO6NREreoYJdC5xfCp21x7Xf9jgc4xNwVg7L6SSLV3oP328ulRTXi8MdouhHUlU67ebwU0iXMClraqo4l+LVUJOeaLSL0DLUH9lvRMJ1iB1QQs8qOtH44XMkw47lk5LND2fuRCvt78aAtUDGiEBQBlvhSwWPfOMmY8Ae31tmX08uXLx3dkOKzqaMJSsXCYxfN6XIwe90CL0W119LBAl3gXqTHE6N27dw+SSqXyDB2C1+U6vCoZNgTPTUoMVjt/rCY11pbhAC2iKHuXk0nXRwq0F6Ip0DawEEi5idkcBfc39VK4/927d8Fo62ACMun0nvF7SSrFGF0SGcoYxtKs2t5tA5LcYtRdB2AONciVIxueBoU+nCrxk5IKjrKUJi0dqzWjqetQUihmnWPbU7Ue6DiOwhDeH2f58Dj2d2xyKdeuLm8d09cwl7oVMZo5UrqGEadMgkQaif9Vq1aVYhzatQKa1b548eKgrqN0RCYGIzhzozTr/fv3Q/nNpeM2aedTvloM/YTlmzZtChVZdqFyRrYV0BiER48eRSt+6gwNwpCto0IJ1sDwOnbWRWxNwIu19cFRqYGkHSDPnj179EDrKCt2FJXaqjJmqApC8KtXr0ZVB+38pBXwyLhZNVE3Xt1i6D5b351bPN1jyw1Ko9FWjI5Vk+aE5DoMVsBCCN4m8W/HGcZYeu9E/dYBZyPDTtw7gD579uygbNfqp7rJY2CU68Dr4D4YpUc0LJPVJ4e3XsVYA6nF4meM3VJXtujSLxb3Mo4tcbNuIX2gm/mu01yHZbR373JAw2iSSkSGTAyg0fn0Y+upmRzg8B1+LZZf7pa2O6pL1wBPNdn8Lh3MIvI9hpeiSi8v7egDjwLZaWtP5pGDPgQ0svYeGYqh3nKLQQpY0NE2qYTLBJB2ggCAdwODeIKA3IKvPmXRHj58GEDiGgbK90GdIG4kffDYB23sh8V88OBBABIZuG6P15CDPgBY5QYe6JzH0dq9kzH0Z4Y5fxqgpaMFNMBQVBMDCRYySRhHgKBHMQQUfd2/fz+4jALag8Ri0YcWKwY0fXAfz9R4OZgT97PgSpP2DnTOIFodbZNKMLoJ0FYtCGgWgX8xNgI2i0XtdinQVt+zIwAaVdWpjhajfblBzCOwOjvGaIBpArR19egPoFEdqW3fhtHIZNWfZ3SnuQ7/sFCOzVz3Xoc8hiZAyx9nAa3qSDE6BbQWDJZKR6M6UrvCqo5Ogab2rk1dR0xHY5AA2+Y9AEKPZ7Dt582bF9rYjx5pAxzujfWhJ7DoA7UB+63PzGKzQ/leT5l5OfTMJN/3ojraAO1r72Amhsr6yvJh+Qk4TM4/Di2wMKYYQvQobXxUqT4Y1z/2JvVAHyxWqg/GokyX+Y5boG1wwURjZ4YKFGJRWUn0l2uTup6KDr0alNvK9+MWaAktneqPsurKfu0WzyV9Yr5sbgFK7IqVQerst9DRntFsW70JwU5cwOl0I/ZsIG0UyelBUQ+eoj3ur3u+EE/DtvELx/XedbTPUaSYEnPvuBfwlZnzDAJo3Csm6ovWAQZ1hI7W891eFuU62PKxp3npA7kwhlqIWB8YWsbvRXXIj/Zb1P8tdih7p1yHqkkBE7Bi4TMTw2MgfPYhOACRFwckokMfxjMu7h1Gjj54diYWsNCHQvBYKgAZFIJ3DrT1o22mq07vWUbXRYYApByDQnCb69B4sBkfWAFLzAcGaBsZ6tUVkpPFJ+iRL2+BZhzk6D0ylHtXanQA2j/Doj4UgiuQEBttrgNGa3fYgEVAA2IsMSWgWaxUCA7Q3M8YyiJaoAG715IwBRGxXLBnd2muQ2DHkkrWSPmkUhugkUmRIYugBdeuEaPHBdAxkL068e6dLTdgsWJMsuHzMNm7FKOVaybVys4S0D4xBcjjBuiYQfR+MAy0tXfKdbDdMWbyPLRlURu0f/PmTci80cZ+ZAxZJOWkpTpsH8ppe4NKG/p4/Phx0NH0wxj+uRxARg4WpnNj2DbXoaMsGUM9ECo/VUCyCPKNARwjFct14E2Qz5Y/bYEGGAGU6oNxSAHIfdNJj5dDO7TXIseYMYx9F/M6BEysTk6ZOmsA+U5925Spvrc/dd1m/GIRpvWfY9c1vhhN4v+3eaAz9fhbLJS26sIuYK6tVV12AbxKk5qJtfHRKozu9MwwlY+uc/XsmSF1HXpvXp0fHjOqlmGW4akFqfveM9gmtvzv/E2QtX///m5KwlJnhinABIxUB4y4e/du45IwO/EmCaHStiXxALZk69atIVJt8mlVQOOBtgLGhLVAA/aBAwcCm5VQTwGovupYLf2bmrSXLdbe2wCfb/EqJRbK50AfE6Bzg+i6rY/G68ATwAjqsDVmiFJ9l+jnujZ2TP0e09FeNv7eu3fvfyr+c/KMCdC5QQQW7hrJGeo6KNtFaFUi2aDH9sdW1UsJvWGS360qI5sGtbvEp0C9kWSx6SM2jtrq1aDswli5Qc6QjinQOR1ns3fyOrhHr3WzjBZQTJCAwfvZUgHsEgIN+dx+VwC+jqAEqF8wmyaNkYY+8NW5X0DbQvQSoo0caAu+Vx1KkwLiqNKkqlRSmtQX4bBARIZKkyoytD64IkNVKvV2woJQsfJXz/DSNCmMY1LKdQASmbe6SqVcuUGugCaW6xDYvdR1MDi5B17Hptca54yhtpZe9ROrvUtVKqluri6plCugKUmT1iWVegOa9OWFCxcCvgqhSzwH2gD6+vXrw8ur+J37UwU0JYwuSfwrp11XElbH6N6yd6gASnfrDjtTvrGSP+fPnx+8GCUHNEmfXJq0TnW0YbTV0b0wGhYj+KVLlwZv1LWBhXXTYioF5vB+/8uXLw+ARgVhhGJnhriDAB1Lk6KKyCUDMl6BN6jIIpBkDP25o4whi506d6QPndR3nial4h9gbGF3LkJkUngavHZej1ak0qSApMmxsOhwpUk1Dn2xCACkE277clmdcAtwLYglA22wOSyUbI7vw1ZRdQ70yZMnw8RVCe/Zm0qTIvT27dv/9b4OeS0CQMbT7w6lUm2a1CeMbDCiqDMmmw+zrf+tQMgHNsjTOdAk/uvKdmNqw/rResGgdkQu2Ml5NrHruT5z132fvQHtixzr0p0InQpYfPjqmZzrN8dYD2gdwLHo1DK7F0a3qSYtfV+HBbckxK1jfFPm1iWyegW6dCKxuo7Ue+9iQKfSpQImJUfOKyqVvxfVMWzFf+rFKKWTbqOzm9zj5ZA665XROUbpeirXEfMcfMCT889zqkPZviZg+ywfMvi37Zb2NybZu9LBvDHE1SvxOpqyPBWVlsqZsgm9qA5b11EKhC/bJeDwT7KWgtFHu87TpERj586dCyApbC7Z2gCLsLzvgv99SI8g9wFamzGZIzJv2bKlm8NZXLRnz54NzvpKhVa2jlfmsFixh3tK++qjnVTKokWLBuVp/kQnJVcrHc2ASnm2mXDTAKTNGKO6R+F50/9xozHQNg9RupreevtIcFSgjKLftoa2MdByk9qA7CdurXvbCYwCzLrIMDbvksi1FdBdTu7/MtZfoDtayQHQHY33Rw/zD7VLBYtY1jUeAAAAAElFTkSuQmCC"
                  alt="" class="image" />
              </el-card>
            </el-col>
          </el-row>
        </el-form-item>
        <el-form-item label="商铺配色">
          <el-row :gutter="12">
            <el-col
:span="2" :class="siteColorIsAcitive == 1 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 1)">
              <el-card shadow="hover" class="imgcard" style="background-color: #f7f7f7">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 2 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 2)">
              <el-card shadow="hover" class="imgcard" style="background-color: #40b1b6">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 3 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 3)">
              <el-card shadow="hover" class="imgcard" style="background-color: #ed3d3d">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 4 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 4)">
              <el-card shadow="hover" class="imgcard" style="background-color: #ce723f">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 5 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 5)">
              <el-card shadow="hover" class="imgcard" style="background-color: #87bb00">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 6 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 6)">
              <el-card shadow="hover" class="imgcard" style="background-color: #7ab3f0">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 7 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 7)">
              <el-card shadow="hover" class="imgcard" style="background-color: #02b5ff">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 8 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 8)">
              <el-card shadow="hover" class="imgcard" style="background-color: #e860a2">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 9 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 9)">
              <el-card shadow="hover" class="imgcard" style="background-color: #b8d368">&nbsp;</el-card>
            </el-col>
            <el-col
:span="2" :class="siteColorIsAcitive == 10 ? 'siteItem siteItemIsAcitive' : 'siteItem'"
              @click="siteItemFun(0, 10)">
              <el-card shadow="hover" class="imgcard" style="background-color: #aa498c">&nbsp;</el-card>
            </el-col>
          </el-row>
        </el-form-item>
        <el-form-item label="商铺预览">
          <el-row :gutter="12" class="shopSite" @click="dialogTableVisible = true">
            <el-col :span="24">
              <el-card shadow="hover" class="imgcard1">
                <img :src="webImg" alt="" />
              </el-card>
            </el-col>
          </el-row>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm()"> 保存 </el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>

  <el-dialog v-model="dialogTableVisible" width="70%">
    <el-row class="shopSite">
      <el-col :span="24">
        <div class="imgcard2" :style="'background-color:' + siteColorArr[siteColorIsAcitive - 1]">
          <img :src="webImg" alt="" />
        </div>
      </el-col>
    </el-row>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref } from 'vue'
import * as AliExpressApi from '@/api/aliExpress/shop'
import { ElNotification } from 'element-plus'

import webImg from '@/assets/imgs/aliExpress/web.png'

const dialogTableVisible = ref(false)
const siteItemIsAcitive = ref(1)
const siteColorIsAcitive = ref(1)
const siteColorArr = ref([
  '#f7f7f7',
  '#40b1b6',
  '#ed3d3d',
  '#ce723f',
  '#87bb00',
  '#7ab3f0',
  '#02b5ff',
  '#e860a2',
  '#b8d368',
  '#aa498c'
])

const siteItemFun = (type, color) => {
  if (type != 0) {
    siteItemIsAcitive.value = type
  }
  if (color != 0) {
    siteColorIsAcitive.value = color
  }
}

const form: any = ref();

onMounted(async () => {
  let data = await AliExpressApi.getStoreInfo();
  // form.value = await AliExpressApi.getStoreInfo()

  if (data) {
    form.value = await AliExpressApi.getStoreInfo()
    siteItemIsAcitive.value = form.value.storeStyle;
    siteColorIsAcitive.value = form.value.storeColorMatching;
  }
  // console.log(form.value)
})


const submitForm = async () => {
  form.value.storeStyle = siteItemIsAcitive.value;
  form.value.storeColorMatching = siteColorIsAcitive.value;
  console.log(form.value)

  await AliExpressApi.sellerCreate(form.value);
  ElNotification({
    title: '成功',
    message: '店铺装修保存成功',
    type: 'success'
  })
}
</script>

<style scoped lang="less">
.wrap {
  background: #fff;
}

.main-content {
  padding-left: 60px;
  padding-bottom: 20px;
  font-size: 14px;
  color: #363636;

  .main-content-line {
    margin-bottom: 20px;
    font-weight: 700;
    font-size: 14px;
    display: flex;

    >div:nth-child(1) {
      width: 120px;
      text-align: right;
      min-width: 96px;
    }
  }
}

.title-cls {
  color: #000;
  font-weight: bold;
  margin-bottom: 20px;
  padding: 20px 10px;
}

.main-content2 {
  display: flex;
  align-items: center;
  justify-content: center;
}

.text-box {
  margin-left: 15px;
  font-size: 22px;
  font-weight: 700;
  color: #333;
}

.do-cls {
  color: #4297b2;
  font-size: 28px;
}

.image {
  width: 100%;
  display: block;
}

:deep(.imgcard .el-card__body) {
  padding: 0;
  width: 70px;
}

:deep(.imgcard1 .el-card__body) {
  padding: 0;
  width: 270px;
  height: 180px;
}

.siteItem {
  cursor: pointer;
}

//hover 时放大
.siteItem:hover {
  animation: move 0.3s ease-in-out forwards;
}

/* 鼠标离开时执行的CSS代码 */
.siteItem:not(:hover) {
  animation: move1 0.3s ease-in-out forwards;
}

@keyframes move {
  0% {
    transform: scale(1);
  }

  100% {
    transform: scale(1.15);
  }
}

@keyframes move1 {
  0% {
    transform: scale(1.15);
  }

  100% {
    transform: scale(1);
  }
}

.imgcard1 img {
  width: 100%;
}

.imgcard2 {
  // background-color: #000;
  text-align: center;
}

.imgcard2 img {
  width: 92%;
  padding-top: 20px;
}

.siteItemIsAcitive {
  transform: scale(1.2) !important;
}
</style>
