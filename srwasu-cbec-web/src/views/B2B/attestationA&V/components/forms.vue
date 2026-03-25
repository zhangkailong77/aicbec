<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-03-12 18:01:34
 * @FilePath: forms.vue
 * @Descripttion: 
-->

<template>
  <div class="form">
    <header>实地认证进展</header>
    <main>
      <section class="header-title">已认证的企业信息如下</section>
      <section class="form-main">
        <section class="form-item">
          <div class="form-item-title">企业工商注册信息</div>
          <div class="form-items-box">
            <div class="form-items-item">
              <label class="form-label">公司中文名称</label>
              <span class="form-content">{{ data?.enterpriseRegName }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label">公司类型</label>
              <span class="form-content">{{ data?.companyType  }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">法定代表人姓名</label>
              <span class="form-content">{{ data?.legalPerson }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">注册地址</label>
              <span class="form-content">{{ data?.regCountry }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">注册资本</label>
              <span class="form-content">{{ data?.regCapitalMoney }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">成立年份</label>
              <span class="form-content">{{ timeFomart(data?.licenseStartTime) }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">营业期限</label>
              <span class="form-content">{{`${timeFomart(data?.licenseStartTime)}~${ timeFomart(data?.licenseEnTime) == '2099-01-01' ? '长期' :timeFomart(data?.licenseEnTime)}`}}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">经营范围</label>
              <span class="form-content" style="line-height: 1.5"
                >其他纸制品制造；纸和纸板容器制造；塑料薄膜制造；塑料板、管、型材制造；塑料丝、绳及编织品制造；泡沫塑料制造；塑料人造革、合成革制造；塑料包装箱及容器制造；日用塑料制品制造；塑料零件制造；其他塑料制品制造；服装批发；纺织品、针织品及原料批发；厨房、卫生间用具及日用杂货批发</span
              >
            </div>
            <div class="form-items-item">
              <label class="form-label required">企业营业执照注册号/统一社会信用代码</label>
              <span class="form-content">92441813MA30R7498P</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">工商状态</label>
              <span class="form-content">{{ onlineState(data) }}</span>
            </div>
            <div class="form-items-item form-image-item">
              <label class="form-label required">企业营业执照</label>
              <span class="form-content">
                <el-image
                v-for="(item,index) in srcList"
                :key="index"
                  style="width: 90px; height: 90px"
                  :src="item.url"
                  :zoom-rate="1.2"
                  :max-scale="7"
                  :min-scale="0.2"
                  :preview-src-list="[item.url]"
                  :initial-index="4"
                  fit="cover"
                />
              </span>
            </div>
          </div>
        </section>
        <section class="form-item">
          <div class="form-item-title">企业经营信息</div>
          <div class="form-items-box">
            <div class="form-items-item">
              <label class="form-label required">企业类型</label>
              <span class="form-content">贸易</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">公司经营地址（中文）</label>
              <span class="form-content">{{ data?.businessAddress }}</span>
            </div>
          </div>
        </section>
        <section class="form-item">
          <div class="form-item-title">企业英文信息</div>
          <div class="form-items-box">
            <div class="form-items-item">
              <label class="form-label required">公司名称（英文） </label>
              <span class="form-content"> {{ data?.enterpriseRegEnglishName }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">公司注册地址（英文）</label>
              <span class="form-content">{{ data?.addressEnglish }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">公司经营地址（英文）</label>
              <span class="form-content"
                >{{ data?.businessAddressEnglish }}</span
              >
            </div>
          </div>
        </section>
        <section class="form-item">
          <div class="form-item-title">认证人信息</div>
          <div class="form-items-box">
            <div class="form-items-item">
              <label class="form-label required">认证人姓名（中）</label>
              <span class="form-content"> {{ data?.certifierName }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">认证人职位（中文）</label>
              <span class="form-content"> {{ data?.certifierPosition }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">认证人部门（中文）</label>
              <span class="form-content">{{ data?.department }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">认证人手机号</label>
              <span class="form-content">{{ data?.certifierPhone }}</span>
            </div>
            <div class="form-items-item">
              <label class="form-label required">认证人邮箱</label>
              <span class="form-content"> {{ data?.certifierEmail }}</span>
            </div>
          </div>
        </section>
      </section>
    </main>
    <section style="width: 100%; height: 32px"></section>
    <footer>
      <div class="footer-box">
        <div
          >若您有认证信息发生变化，请点击此处开始认证变更线上流程。请注意：信息变更前请准备好相关材料，信息提交后审核工作日为2～4个工作日</div
        >
        <el-button type="primary" @click="handlerEditer">发起变更</el-button>
      </div>
    </footer>
  </div>
</template>

<script lang="ts" setup name="forms">
import dayjs from 'dayjs';
import { get,FormFace } from '@/api/B2B/attestation/index'
const emits = defineEmits(['update:view'])
// data

const srcList = ref<{url:string;name:string}[]>([]) 
const data = ref<FormFace>()
const timeFomart = computed(()=>{
  return times => {
    return times ? dayjs(times).format('YYYY-MM-DD') : ''
  } 
})
const onlineState = computed(()=> {
  return item => {
    if(item?.licenseEnTime && item?.licenseStartTime){
      let time = dayjs().valueOf()
      let endTime =dayjs(item?.licenseEnTime).valueOf()
      if(time > endTime){
            return '不在营（歇业）'
      }else{
        return '在营（开业）'
      }

    }else{
        return '不存在'
    }
  }
})
const handlerEditer = () => {
  emits('update:view', 'formEditer')
}
  const initData = async () => {
      const res = await get()
      if(res?.businessLicenseImg){
        let imgs = res.businessLicenseImg.split(',')
      
        srcList.value = imgs.map(itc => {
          return {
            name:itc.split('/')[itc.split('/').length - 1],
            url:itc
          }
        })
        console.log(srcList.value)
        
      }
      data.value = res
  }
onMounted(()=>{
  initData()
})

</script>

<style scoped lang="less">
.form {
  width: 100%;
  header {
    font-size: 24px;
    font-weight: 700;
    padding-bottom: 27px;
  }
  main {
    background-color: #fff;
    box-shadow: 0 0 9px rgba(0, 0, 0, 0.1);
    padding-bottom: 27px;
    .header-title {
      font-size: 18px;

      font-weight: 400;
      color: #333;
      box-sizing: border-box;
      padding: 30px;
      border-radius: 8px 8px 0 0;
      box-shadow: 0 0 9px rgba(0, 0, 0, 0.1);
    }
    .form-main {
      width: 100%;
      .form-item {
        .form-item-title {
          box-sizing: border-box;
          margin: 39px 0;
          font-weight: 600;
          font-size: 14px;
          padding-left: 31px;
        }
        .form-items-box {
          font-size: 12px;
          .form-items-item {
            width: 100%;
            height: 40px;
            line-height: 40px;

            display: flex;
            align-items: center;
            .form-label {
              box-sizing: border-box;
              padding-right: 12px;
              width: 260px;
              text-align: right;
              color: #606266;
            }
            .required {
              &::before {
                content: '*';
                color: #f56c6c;
                margin-right: 4px;
              }
            }
            .form-content {
              color: #333;
              width: 545px;
              display: flex;
            }
          }
          .form-image-item {
            height: 100px;
          }
        }
      }
    }
  }
  footer {
    font-size: 12px;
    width: 100%;
    background-color: #fff;
    border-radius: 5px;
    box-shadow: 0 0 9px rgba(0, 0, 0, 0.1);
    box-sizing: border-box;
    padding: 30px;
    .footer-box {
      height: 28px;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
  }
}
</style>
