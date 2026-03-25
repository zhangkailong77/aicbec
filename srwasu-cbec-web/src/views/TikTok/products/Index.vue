<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-02-05 17:18:23
 * @LastEditors: zuoben 1214237256@qq.com
 * @Reference: 
-->
<template>
  <div>
    <el-row :gutter="20" class="el-row-mt">
      <el-col :span="18">
        <el-card>
          <template #header>
            <span class="card-header">Action Needed</span>
          </template>
          <el-row :gutter="20" class="item">
            <el-col :span="6">
              <div class="grid-content ep-bg-purple">
                <div>To Ship</div>
                <div>159</div>
                <div>View</div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="grid-content ep-bg-purple">
                <div>Pending Return/Refund</div>
                <div>4</div>
                <div>View</div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="grid-content ep-bg-purple">
                <div>Rejected Products</div>
                <div>1</div>
                <div>Check</div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="grid-content ep-bg-purple">
                <div>Unreplied negative reviews</div>
                <div>1092</div>
                <div>Reply Now</div>
              </div>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="6">
              <div class="grid-content ep-bg-purple">
                <div>Creator Messages</div>
                <div>62</div>
                <div>Reply</div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="grid-content ep-bg-purple">
                <div>Out of Stock SKUs</div>
                <div>8</div>
                <div>View</div>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <template #header>
            <span>SouthOcean</span>
          </template>
          <div class="body-class">
            <img :src="webImg" />
            <div class="footer">Learn More ></div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" class="el-row-mt">
      <el-col :span="18">
        <el-card>
          <template #header>
            <div class="card-header">Shop insights</div>
            <div class="card-header-right">
              <span>Updated Jan 20,8:00 (GMT+08:00)</span>
              <el-radio-group v-model="radio1">
                <el-radio-button label="Today" />
                <el-radio-button label="Last 7 days" />
                <el-radio-button label="Last 28 days" />
              </el-radio-group>
            </div>
          </template>
          <el-row :gutter="20" class="item">
            <el-col :span="6">
              <div class="grid-content ep-bg-purple-two">
                <div>
                  Visitors<el-icon>
                    <QuestionFilled />
                  </el-icon>
                </div>
                <div>20.91K</div>
                <div>
                  <el-icon> <Bottom /> </el-icon>20.74%
                </div>
                <div>
                  See more
                  <el-icon>
                    <ArrowRightBold />
                  </el-icon>
                </div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="grid-content ep-bg-purple-two">
                <div>
                  ltems sold<el-icon>
                    <QuestionFilled />
                  </el-icon>
                </div>
                <div>1.31K</div>
                <div>
                  <el-icon> <Bottom /> </el-icon>15.63%
                </div>
                <div>
                  See more
                  <el-icon>
                    <ArrowRightBold />
                  </el-icon>
                </div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="grid-content ep-bg-purple-two">
                <div>
                  Revenue<el-icon>
                    <QuestionFilled />
                  </el-icon>
                </div>
                <div>RM134,309.44</div>
                <div>
                  <el-icon> <Bottom /> </el-icon>14.09%
                </div>
                <div>
                  See more
                  <el-icon>
                    <ArrowRightBold />
                  </el-icon>
                </div>
              </div>
            </el-col>
            <el-col :span="6">
              <div class="grid-content ep-bg-purple-two">
                <div>
                  LIVE revenue<el-icon>
                    <QuestionFilled />
                  </el-icon>
                </div>
                <div>RM115,258.69</div>
                <div>
                  <el-icon> <Bottom /> </el-icon>17.42%
                </div>
                <div>
                  See more
                  <el-icon>
                    <ArrowRightBold />
                  </el-icon>
                </div>
              </div>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <div class="customize">
              <el-icon>
                <Edit />
              </el-icon>
              &nbsp;&nbsp;Customize Insights
            </div>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" class="el-row-mt">
      <el-col :span="18">
        <img class="banner" :src="bannerImg" />
      </el-col>
    </el-row>
  </div>
</template>

<script lang="ts" setup>
import webImg from "@/assets/imgs/tiktok/1707120455016.jpg";
import bannerImg from "@/assets/imgs/tiktok/1707122694241.jpg";
import { QuestionFilled, Bottom, ArrowRightBold, Edit } from "@element-plus/icons-vue";

defineOptions({ name: "AccountInfo" });

const radio1 = ref("Today");
</script>

<style scoped lang="less">
.body-class {
  text-align: center;
}

.body-class img {
  width: 100%;
}

.grid-content {
  background-color: #f2f2f2;
  padding: 15px;
  border-radius: 10px;
}

.ep-bg-purple:nth-child(1) {
  // font-size: 24px;
}

.ep-bg-purple div:nth-child(1) {
  font-size: 14px;
  color: #969696;
}

.ep-bg-purple div:nth-child(2) {
  font-size: 20px;
  font-weight: bold;
  color: #000;
  line-height: 50px;
}

.ep-bg-purple div:nth-child(3) {
  font-size: 14px;
  color: #000;
  width: 90%;
  height: 25px;
  background-color: white;
  border: #d4d4d4 1px solid;
  border-radius: 5px;
  margin: auto;
  margin-top: 30px;

  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}

.item {
  margin-bottom: 20px;
}

.footer {
  text-align: left;
  color: #969696;
}

.banner {
  width: 100%;
}

.el-row-mt {
  margin-bottom: 20px;
}

.ep-bg-purple-two div:nth-child(1) {
  display: flex;
  align-items: center;
  color: #696969;
  font-weight: bold;
}

.ep-bg-purple-two div:nth-child(2) {
  font-size: 20px;
  font-weight: bold;
  color: #000;
  line-height: 50px;
}

.ep-bg-purple-two div:nth-child(3) {
  font-size: 12px;
  font-weight: bold;
  color: #d22b4e;
  line-height: 30px;
}

.ep-bg-purple-two div:nth-child(4) {
  color: #696969;
  line-height: 30px;
  font-weight: bold;
  display: flex;
  align-items: center;
}

.card-header {
  font-weight: bold;
}

.card-header-right {
  display: flex;
  align-items: center;

  span {
    color: #bfbfbf;
    margin-right: 5px;
  }
}

:deep(.el-card__header) {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.customize {
  width: 100%;
  height: 30px;
  margin-top: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #696969;
}
</style>
