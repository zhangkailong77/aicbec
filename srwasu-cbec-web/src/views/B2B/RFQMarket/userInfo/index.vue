<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-01-26 17:04:03
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-02-06 14:59:45
 * @FilePath: index.vue
 * @Descripttion: 
-->
<template>
  <LayoutHeader :maxHeight="false">
    <div class="user-info">
      <div class="user-info-box">
        <h3 class="title">管理个人信息</h3>
        <section class="form-box">
          <el-form
            ref="ruleFormRef"
            :model="ruleForm"
            status-icon
            :rules="rules"
            label-width="120px"
            class="demo-ruleForm"
            label-suffix=":"
          >
            <el-form-item label="账号" prop="accout">
              <span v-if="readonly">{{ ruleForm.accout }}</span>
              <el-input v-model="ruleForm.accout" disabled v-else />
            </el-form-item>
            <el-form-item label="用户姓名" prop="username">
              <span v-if="readonly">{{ ruleForm.username }}</span>
              <el-input v-model="ruleForm.username" v-else />
            </el-form-item>
            <el-form-item label="性别" prop="sex">
              <span v-if="readonly">{{ ruleForm.sex }}</span>
              <el-radio-group v-model="ruleForm.sex" v-else>
                <el-radio label="男">男</el-radio>
                <el-radio label="女">女</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="邮箱" prop="email">
              <span v-if="readonly">{{ ruleForm.email }}</span>
              <el-input v-model="ruleForm.email" v-else />
            </el-form-item>
            <el-form-item label="备用邮箱" prop="email2">
              <span v-if="readonly">{{ ruleForm.email2 }}</span>
              <el-input v-model="ruleForm.email2" v-else />
            </el-form-item>
            <el-form-item label="联系地址" prop="address">
              <span v-if="readonly">{{ ruleForm.address }}</span>
              <el-space :size="10" v-else>
                <el-input v-model="ruleForm.address" />
                <el-input v-model="ruleForm.address" />

                <el-input v-model="ruleForm.address" />
              </el-space>
            </el-form-item>
            <el-form-item label="邮编" prop="zipCode">
              <span v-if="readonly">{{ ruleForm.zipCode }}</span>
              <el-input v-model="ruleForm.zipCode" v-else />
            </el-form-item>
            <el-form-item label="电话" prop="tel">
              <span v-if="readonly">{{ ruleForm.tel }}</span>
              <el-input v-model="ruleForm.tel" v-else />
            </el-form-item>
            <el-form-item label="传真" prop="fax">
              <span v-if="readonly">{{ ruleForm.fax }}</span>
              <el-input v-model="ruleForm.fax" v-else />
            </el-form-item>
            <el-form-item label="联系手机" prop="phone">
              <span v-if="readonly">{{ ruleForm.phone }}</span>
              <el-input v-model="ruleForm.phone" v-else />
            </el-form-item>
            <el-form-item label="部门" prop="deptment">
              <span v-if="readonly">{{ ruleForm.deptment }}</span>
              <el-input v-model="ruleForm.deptment" v-else />
            </el-form-item>
            <el-form-item label="职位" prop="position">
              <span v-if="readonly">{{ ruleForm.position }}</span>
              <el-input v-model="ruleForm.position" v-else />
            </el-form-item>

            <el-form-item>
              <el-button type="warning" @click="editeForm" plain v-if="readonly">编辑</el-button>
              <el-space :size="10" v-else>
                <el-button type="success" @click="submitForm">提交</el-button>
                <el-button type="danger" plain @click="backForm">返回</el-button>
              </el-space>
            </el-form-item>
          </el-form>
        </section>
      </div>
    </div>
  </LayoutHeader>
</template>
<script lang="ts" setup>
import LayoutHeader from '../../components/LayoutHeader.vue'
import type { FormInstance, FormRules } from 'element-plus'

interface FormDataFace {
  accout: string
  username: string
  sex: string
  email: string
  email2: string
  address: string
  zipCode: string
  tel: string
  fax: string
  phone: string
  deptment: string
  position: string
}
const readonly = ref<boolean>(true)
const ruleFormRef = ref<FormInstance>()
const ruleForm = reactive<FormDataFace>({
  accout: '18642852565',
  username: '德古拉',
  sex: '男',
  email: '850490791@qq.com',
  email2: '1205285738@qq.com',
  address: 'china henan zhoukou shenqiu',
  zipCode: '400336',
  tel: '12345678901',
  fax: '',
  phone: '18642852565',
  deptment: '',
  position: ''
})
const rules = reactive<FormRules<typeof ruleForm>>({})

const editeForm = () => {
  readonly.value = false
}
const submitForm = () => {
  readonly.value = true
}
const backForm = () => {
  readonly.value = true
}
</script>
<style lang="less" scoped>
div {
  box-sizing: border-box;
}
.user-info {
  width: 100%;
  background-color: #fff;
  .user-info-box {
    width: 962px;
    // height: 472px;
    margin: 0 auto;
    .title {
      font-size: 20px;
      padding: 30px;
      border-bottom: 2px solid #000;
      margin: 0;
    }
    .form-box {
      padding-top: 30px;
      width: 700px;
      margin: auto;
    }
  }
}
</style>
