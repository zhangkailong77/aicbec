<template>
  <div class="ReturnGoods">
    <div class="return-header">
      <div class="return-home" @click="home">首页</div>
      <span>></span>
      <div>退货信息</div>
    </div>
    <div class="return-container">
      <div class="return-titview">
        <div>退货设置</div>
      </div>
      <div class="return-set">常规设置</div>
      <div class="return-content">
        <div class="box">
          <div class="return-tit">电子邮件格式</div>
          <el-checkbox v-model="emailEnable">接受包含批准、关闭或回复链接的退货申请电子邮件</el-checkbox>
        </div>
        <div class="box">
          <div class="return-tit">默认的自动批准退货申请规则</div>
          <el-radio-group v-model="rule">
            <el-radio v-for="item in authTypeList" :key="item.id" :label="item.value">
              {{ item.value }}
            </el-radio>
          </el-radio-group>
        </div>
        <div class="box">
          <div class="return-tit">商品退货批准(ram)编号设置</div>
          <el-radio-group v-model="customRma">
            <el-radio v-for="item in authTypeLists" :key="item.id" :label="item.value">
              {{ item.value }}
            </el-radio>
          </el-radio-group>
        </div>
      </div>
      <div class="select-foter">
        <div @click="home">取消</div>
        <div @click="confirm">保存设置</div>
      </div>
    </div>
    <foter />
  </div>
</template>

<script lang="ts" setup name="">
import { ref, onMounted } from "vue"
import { useRouter, useRoute } from "vue-router"
import foter from "@/views/Amazon/foter/foter.vue"
import { getreturnInfo, returnUpdateSet, getSellerId, createUpdateSet } from '@/api/amazon/index.ts'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const emailEnable = ref()
const rule = ref('我希望批准每个退货申请')
const authTypeList = reactive([
  { id: 1, value: '我希望批准每个退货申请' },
  { id: 2, value: '我希望亚马逊自动批准符合的所有退货申请' },
  { id: 3, value: '我希望亚马逊自动批准所有退货申请' }
])

const customRma = ref()
const authTypeLists = reactive([
  { id: 1, value: '我想让亚马逊生成一个退货批准编号' },
  { id: 2, value: '我想自定义一个退货批准编号' }
])
const emailEnableRef = ref()
const ruleRef = ref()
const customRmaRef = ref()

const infoId = ref()

onMounted(async () => {
  const result = await getreturnInfo({ id: getSellerId() })
  if (result) {
    //电子邮件格式
    emailEnable.value = result.emailEnable == 1 ? true : false;

    //默认自动批准退货申请规则
    if (result.rule == 0) {
      rule.value = '我希望批准每个退货申请'
    } else if (result.rule == 1) {
      rule.value = '我希望亚马逊自动批准符合的所有退货申请'
    } else {
      rule.value = '我希望亚马逊自动批准所有退货申请'
    }

    //商品退货批准编号设置
    if (result.customRma == 0) {
      customRma.value = "我想让亚马逊生成一个退货批准编号"
    } else {
      customRma.value = "我想自定义一个退货批准编号"
    }

    infoId.value = result.id
  }


})

//保存设置
const confirm = async () => {
  emailEnableRef.value = emailEnable.value ? 1 : 0;

  if (rule.value == "我希望批准每个退货申请") {
    ruleRef.value = 0;
  } else if (rule.value == "我希望亚马逊自动批准符合的所有退货申请") {
    ruleRef.value = 1;
  } else {
    ruleRef.value = 2;
  }

  if (customRma.value == "我想让亚马逊生成一个退货批准编号") {
    customRmaRef.value = 0;
  } else {
    customRmaRef.value = 1;
  }

  let result

  if (infoId.value) {
    result = await returnUpdateSet({
      id: infoId.value,
      emailEnable: emailEnableRef.value,
      rule: ruleRef.value,
      customRma: customRmaRef.value,
    })
  } else {
    result = await createUpdateSet({
      sellerId: getSellerId(),
      emailEnable: emailEnableRef.value,
      rule: ruleRef.value,
      customRma: customRmaRef.value,
    })
  }

  if (result) {
    ElMessage.success({ message: '保存设置成功' })
    setTimeout(() => {
      router.go(-1)
    }, 500)
  }

}

const home = () => { router.go(-1) }

</script>

<style scoped>
.ReturnGoods {
  padding: 10px 20px;
}

.return-header {
  display: flex;
  align-items: center;
  font-size: 15px;
}

.return-home {
  font-weight: 600;
  cursor: pointer;
}

.return-header span {
  margin: 0 5px;
}

.return-container {
  width: 50%;
}

.return-titview {
  display: flex;
  padding: 10px 0;
  font-size: 13px;
  justify-content: space-between;
  border-bottom: 1px solid #ddd;
}

.return-set {
  margin-top: 20px;
  font-size: 13px;
}

.return-content {
  padding: 30px 30px 0;
  margin-top: 20px;
  border: 1px solid #ddd;
  border-radius: 5px;
}

.return-tit {
  font-size: 12px;
}

.box {
  margin-bottom: 30px;
}

.box .el-radio-group {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.select-foter {
  display: flex;
  margin-top: 30px;
  font-size: 12px;
}

.select-foter div {
  line-height: 30px;
  text-align: center;
  cursor: pointer;
  flex: 1;
}

.select-foter div:first-child {
  background: #e0e0e0;
}

.select-foter div:last-child {
  margin-left: 20px;
  background: #febd69;
}
</style>