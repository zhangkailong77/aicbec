<!--
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-04-08 10:20:45
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-04-10 10:57:08
 * @FilePath: passwordPin.vue
 * @Descripttion: 
-->
<template>
  <el-dialog v-model="dialogFormVisible" title="输入卖家余额PIN码" width="500" align-center>
    <div class="content">
      <p>请输入卖家余额PIN码以继续。</p>
      <div class="password-input">
        <div
          v-for="(item, index) in password"
          :class="['block', { active: activeCom(index) }]"
          :key="index"
        >
          <div class="passcode" v-if="item"></div>
        </div>
      </div>
      <section class="forget"><span>忘记密码</span></section>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取消</el-button>
        <el-button color="#ee4d2d" @click="handlerOk" :disabled="!disabledOkCom()">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
const emit = defineEmits(['update:visiable', 'submit'])
const props = defineProps<{
  visiable: boolean
}>()

const password = reactive(['', '', '', '', '', ''])

const dialogFormVisible = computed({
  set: (val) => {
    emit('update:visiable', val)
  },
  get: () => {
    if (props.visiable) {
      password.map((itc) => {
        itc = ''
      })
    }
    return props.visiable
  }
})
const activeCom = computed(() => {
  return (i) => {
    let content: string[] = []
    password.map((itc) => {
      if (itc) {
        content.push(itc)
      }
    })
    return content.length == i
  }
})
const passwordCom = computed(() => {
  return () => {
    let content: string[] = []
    password.map((itc) => {
      if (itc) {
        content.push(itc)
      }
    })
    return content.length
  }
})

const disabledOkCom = computed(() => {
  return () => {
    return password.every((itc) => itc)
  }
})
const handlerOk = () => {
  dialogFormVisible.value = false
  emit('submit', true)
}
onMounted(() => {
  document.addEventListener('keydown', function (event) {
    const reg = /\d/
    // 处理按键按下的逻辑
    if (event.key == 'Backspace') {
      password[passwordCom.value() - 1] = ''
    } else if (event.location == 0 && !disabledOkCom.value() && reg.test(event.key)) {
      password[passwordCom.value()] = event.key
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
</style>
