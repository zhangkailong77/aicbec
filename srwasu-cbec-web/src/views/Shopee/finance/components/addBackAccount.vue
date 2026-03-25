<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-08 10:20:45
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-10 10:57:25
 * @FilePath: addBackAccount.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogFormVisible" title="银行账号" width="auto" align-center>
    <div class="content">
      <el-form :model="form" ref="formRef" style="width: 600px" v-if="!edit" label-position="top">
        <el-row>
          <el-col :span="12">
            <el-form-item label="银行账户名">
              <span> {{ form.bankCount }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="银行名称">
              <span> {{ form.bankName }}</span>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="银行账号">
              <span>**** {{ bankNumCom(form.bankNum) }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="24" v-if="data?.flag == 0">
            <el-form-item label="">
              <el-checkbox v-model="form.flag" :true-label="1" :label="1" :false-label="0"
                >设为预设</el-checkbox
              >
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <el-form
        :model="form"
        ref="formRef"
        label-width="200px"
        style="width: 600px"
        hide-required-asterisk
        v-else
      >
        <el-form-item label="银行账户名">
          <el-input
            v-model="form.bankCount"
            placeholder="请输入"
            :maxlength="64"
            show-word-limit
            style="width: 288px"
          />
        </el-form-item>
        <el-form-item label="银行名称">
          <el-select v-model="form.bankName" style="width: 288px">
            <el-option
              :label="item"
              :value="item"
              v-for="(item, index) in banckList"
              :key="index"
            />
          </el-select>
        </el-form-item>
        <el-form-item
          label="银行账号"
          prop="bankNum"
          :rules="[
            {
              required: true,
              message: '银行账户不正确',
              trigger: 'blur',
              pattern: /^[1-9]\d{9,29}$/
            }
          ]"
        >
          <el-input v-model="form.bankNum" style="width: 288px" />
        </el-form-item>

        <el-form-item label="">
          <el-checkbox v-model="form.flag" :true-label="1" :label="1" :false-label="0"
            >设置为默认银行账户</el-checkbox
          >
        </el-form-item>
      </el-form>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <div class="footer-left">
          <el-button type="flag" @click="handlerDelete" v-if="!edit">删除</el-button>
        </div>
        <div class="footer-right">
          <el-button @click="dialogFormVisible = false">关闭</el-button>
          <el-button
            color="#ee4d2d"
            @click="handlerOk"
            :disabled="!edit && form.flag== 0"
            v-if="!data?.flag"
          >
            存储
          </el-button>
        </div>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { banckList } from '../common'
import { bankCreate ,bankUpdate,bankDelete} from '@/api/shopee/finance/bankAccount'
const emit = defineEmits(['update:visiable', 'submit'])
const props = withDefaults(
  defineProps<{
    visiable: boolean
    data: { bankName: string; bankCount: string; bankNum: string; flag: number;id?:number } | undefined
    edit: boolean
  }>(),
  {
    edit: false,
    visiable: false,
    data: undefined
  }
)

const formRef = ref()
const form = reactive({
  bankCount: '',
  bankName: '',
  bankNum: '',
  money: 5000,
  flag: 0
})
const dialogFormVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => props.visiable
})
const bankNumCom = computed(() => {
  return (str) => {
    return (str && str.substr(-4)) || ''
  }
})
const handlerOk = () => {
  if (!formRef.value) return
  formRef.value.validate(async (valid) => {
    if (valid) {
      let str = '创建'
      let idStr = props.data?.id
      if (idStr) {
        await bankUpdate({id:idStr,...form})
        dialogFormVisible.value = false
        str = '修改'
      } else {
        await bankCreate(form)
        dialogFormVisible.value = false
        str = '创建'
      }
      ElMessage.success(`银行账号${str}成功`)
      emit('submit', true)
    } else {
      return false
    }
  })

  
}
const handlerDelete =async () => {
  if(props.data?.id){
    await bankDelete({id:props.data?.id})
    dialogFormVisible.value = false
    ElMessage.success(`银行账号删除成功`)
    emit('submit', true)
  }
}
onMounted(() => {
  nextTick(() => {
    if (props.data) {
      for (let key in form) {
        form[key] = props.data[key]
      }
    }
  })
})
</script>

<style lang="scss" scoped>
.content {
  > p {
    margin-bottom: 24px;
    font-size: 16px;
    color: #595959;
  }

  .forget {
    margin-top: 16px;
    font-size: 15px;
    color: #ff5722;
    text-align: right;
    cursor: pointer;
  }

  .password-input {
    display: flex;
    justify-content: center;

    .block {
      display: flex;
      width: 66px;
      height: 40px;
      margin: 0;
      font-size: 20px;
      background: #fdfdfd;
      border: 1px solid rgb(0 0 0 / 14%);
      border-right: none;
      border-radius: 0;
      box-shadow: none;
      box-sizing: border-box;
      transition: border 0.25s ease;
      justify-content: center;
      align-items: center;

      .passcode {
        width: 10px;
        height: 10px;
        background: #000;
        border-radius: 50%;
      }

      &:nth-last-of-type(1) {
        border-right: 1px solid rgb(0 0 0 / 14%);
      }
    }

    .active {
      border-right: 1px solid #00bfa5;
      border-color: #00bfa5;

      &:nth-last-of-type(1) {
        border-right: 1px solid #00bfa5;
      }
    }
  }
}

.dialog-footer {
  display: flex;
  width: 100%;
  justify-content: space-between;
  align-items: center;
}
</style>
