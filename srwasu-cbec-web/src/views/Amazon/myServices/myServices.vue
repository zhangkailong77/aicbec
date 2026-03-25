import { text } from 'node:stream/consumers';
<template>
  <div class="contract">
    <div class="el-breadcrumb">
      <span class="el-breadcrumb__item">
        <span class="el-breadcrumb__inner is-link" @click="home">首页</span>
        <span class="el-breadcrumb_arrow">></span>
      </span>
      <span class="el-breadcrumb__item">
        <span class="el-breadcrumb__inner">我的服务</span>
      </span>
    </div>
    <div class="sellerService">
      <div class="seller_content">
        <div class="sellet_left">
          <p class="sellet_left_p">我的服务</p>
          <p class="sellet_left_p">您已注册</p>
          <div class="sellet_left_box">
            <div class="sellet_left_div">
              <div class="open_shop">
                <div class="open_title">我要开店</div>
                <div class="open_content">
                  <div>专业</div>
                  <div>(Amazon.sg)</div>
                  <div>您的销售计划更改将反映到下一个计费周期中。</div>
                </div>
              </div>
            </div>
            <div class="sellet_left_div">
              <div class="open_shop">
                <div class="open_title">亚马逊物流</div>
                <div class="open_content">
                  <div>您已注册</div>
                  <div>(Amazon.sg)</div>
                </div>
              </div>
            </div>
          </div>
          <div class="open_btn">
            <div class="open_cancel" @click="home">返回首页</div>
          </div>
        </div>
      </div>
    </div>
    <foter />
  </div>
</template>

<script lang="ts" setup>
import foter from '@/views/Amazon/foter/foter.vue'
import { useRouter } from 'vue-router'
const router = useRouter()

const home = () => {
  router.go(-1)
}
</script>

<style scoped>
.contract {
  width: 100%;
  height: 100vh;
  padding: 30px;
  margin: 0 auto;
  margin-top: 0.4rem;
  overflow-y: scroll;
  font-size: 15px;
  background: #fff;
}

.is-link {
  cursor: pointer;
}

.el-breadcrumb_arrow {
  margin: 0 5px;
}

.el-breadcrumb__inner.is-link {
  font-weight: 700;
  color: #303133;
  text-decoration: none;
  transition: color 0.2s cubic-bezier(0.645, 0.045, 0.355, 1);
}

.contract .sellerService {
  display: grid;
  padding: 30px;
  -ms-grid-columns: 50% 50%;
  grid-template-columns: 50% 50%;
}

.sellet_left {
  overflow: hidden;
}

.sellet_left_p {
  padding-bottom: 10px;
  font-size: 18px;
  font-weight: 600;
  border-bottom: 1px solid #ddd;
}

.sellet_left_box {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
}

.sellet_left_div {
  display: flex;
  justify-content: flex-end;
  width: 100%;
  border-bottom: 1px solid #ddd;
}

.open_shop {
  display: flex;
  width: 50%;
  padding: 20px 30px;
}

.open_title {
  width: 100px;
  margin-right: 20px;
  font-size: 18px;
  font-weight: 600;
}

.open_content {
  font-size: 18px;
}

.open_btn .open_cancel {
  width: 40%;
  height: 50px;
  margin: 30px 0 0 20px;
  font-size: 20px;
  line-height: 50px;
  text-align: center;
  background: #e0e0e0;
}

/* .contract .logistisc {
  padding: 0.25rem 0.5rem 0.25rem 0.3rem;
}

.contract .logistisc .logistiscTitle {
  display: flexbox;
  display: flex;
  -ms-flex-pack: justify;
  justify-content: space-between;
  -ms-flex-align: center;
  align-items: center;
  height: 35px;
}

.contract .logistisc .logistiscTitle .options {
  display: grid;
  -ms-grid-columns: (1.3rem) [5];
  grid-template-columns: repeat(5, 1.3rem);
  color: #666;
}

.contract .logistisc .logistiscTitle .options div {
  text-align: center;
  cursor: pointer;
  border-left: 1px solid #e5e5e5;
}

.contract .logistisc .logistiscTitle .options .blod {
  color: #000;
}

.contract .modalmain3 {
  padding: 0 1rem;
}

.contract .modalmain3 .btns {
  display: flexbox;
  display: flex;
  margin-top: 0.3rem;
  margin-bottom: 0.2rem;
  font-family: 'Source Han Sans CN';
  font-size: 0.12rem;
  font-weight: 400;
  line-height: 0.32rem;
  text-align: center;
  cursor: pointer;
}

.contract .modalmain3 .btns .btn1 {
  width: 1.5rem;
  height: 0.32rem;
  margin-right: 0.2rem;
  color: #f5f7fa;
  background: #00a5be;
  border-radius: 0.16rem;
}

.contract .modalmain3 .btns .btn2 {
  width: 2rem;
  height: 0.32rem;
  line-height: 0.3rem;
  color: #ff6e01;
  background: #fff;
  border: 1px solid #ff6e01;
  border-radius: 0.16rem;
}

.contract .modalmain3 .btns .btn3 {
  cursor: pointer;
}

.contract .modalmain3 .table {
  padding-bottom: 0.15rem;
}

.contract .modalmain3 .table .has-gutter {
  font-family: 'Source Han Sans CN';
  font-size: 0.14rem;
  font-weight: 400;
  color: #666;
}

.contract .modalmain3 .table .el-table__body-wrapper {
  padding-bottom: 0.2rem;
  font-family: 'Source Han Sans CN';
  font-size: 0.12rem;
  font-weight: 400;
  color: #333;
}

.contract .modalmain3 .table .btn {
  display: flexbox;
  display: flex;
  color: #ff6e01;
}

.contract .modalmain3 .table .btn div {
  margin-right: 0.23rem;
  cursor: pointer;
}

.contract .modalmain3 .el-dialog__footer {
  text-align: left;
}

.contract .modalmain3 .el-button {
  border-radius: 0.2rem;
}

.contract .modalmain3 .el-dialog__wrapper {
  top: 20%;
}

.el-pagination.is-background .el-pager li:not(.disabled).active {
  color: #000;
  background-color: #fcb65b;
}

.el-table::before {
  width: 0;
} */
</style>
