<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-22 14:06:21
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->
<template>
  <div class="address-wrap">
    <div class="page-title flex-box flex-jc-sb">
      <div class="title-wrap">
        <div class="title-info font-20 m-b-10" style="font-weight: 500">我的地址</div>
        <!-- <div class="title-tips font-14 color-666" style="font-weight: 500;">管理您的运费及快递取货地址</div> -->
      </div>
      <div class="title-btn">
        <el-button size="large" color="#ed4d2d" :icon="Plus" @click="openAddressDialog"
          >新增地址</el-button
        >
      </div>
    </div>

    <div class="list-wrap">
      <div class="list-empty" v-if="!addressList.length">
        数据为空， <span style="color: #ed4d2d" @click="openAddressDialog">添加地址</span>
      </div>

      <template v-else>
        <div class="list-items" v-for="(item, index) in addressList" :key="item.id">
          <div class="item-name">地址 {{ index + 1 }}</div>
          <div class="item-content">
            <div class="content-info">
              <div class="info-item">
                <div class="info-label font-b">姓名</div>
                <div class="info-value">
                  {{ item.name }}
                  <span>
                    <el-tag
                      style="margin-right: 10px"
                      type="info"
                      color="#e8f9f6"
                      v-if="item.flag1 == 1"
                      >预设地址</el-tag
                    >
                    <el-tag style="margin-right: 10px" type="danger" v-if="item.flag2 == 1"
                      >取货地址</el-tag
                    >
                    <el-tag style="margin-right: 10px" type="warning" v-if="item.flag3 == 1"
                      >退货地址</el-tag
                    >
                  </span>
                </div>
              </div>
              <div class="info-item">
                <div class="info-label font-b">电话号码</div>
                <div class="info-value">{{ item.phone }}</div>
              </div>
              <div class="info-item">
                <div class="info-label font-b">收件地址</div>
                <div class="info-value">{{ item.address }}</div>
              </div>
            </div>

            <div class="content-btn">
              <div class="m-b-10" @click="editDaaress(item)">编辑</div>
              <div v-if="addressList.length > 1" @click="deleteDaaress(item)">删除</div>
            </div>
          </div>
        </div>
      </template>
    </div>

    <el-dialog v-model="isDialogShow" title="新增地址" width="30%">
      <el-form
        ref="addressFormRef"
        :model="addressForm"
        :rules="addressFormRules"
        label-width="auto"
      >
        <el-form-item label="姓名：" prop="name">
          <el-input v-model="addressForm.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="联系电话：" prop="phone">
          <el-input v-model="addressForm.phone" placeholder="请输入电话" />
        </el-form-item>
        <el-form-item label="城市/地区：" prop="area">
          <el-input v-model="addressForm.area" placeholder="请输入城市/地区，如：xx省xx市" />
        </el-form-item>
        <el-form-item label="详细地址：" prop="address">
          <el-input
            v-model="addressForm.address"
            type="textarea"
            :rows="3"
            placeholder="请输入详细地址"
          />
        </el-form-item>
        <el-form-item label="邮政编码：" prop="postalCode">
          <el-input v-model="addressForm.postalCode" placeholder="请输入邮政编码，如：100000" />
        </el-form-item>
        <el-form-item label="退货地址：">
          <!-- <el-select v-model="addressForm.flag3" placeholder="请选择是否为退货地址" style="width: 100%">
            <el-option label="是" :value="true" />
            <el-option label="否" :value="false" />
          </el-select> -->

          <el-checkbox
            v-model="addressForm.flag1"
            :true-label="1"
            :false-label="0"
            label="Set As Default Address"
            size="large"
            @change="handlerConfim(1, $event)"
          />
          <el-checkbox
            v-model="addressForm.flag2"
            :true-label="1"
            :false-label="0"
            label="Set As Pickup Address"
            size="large"
            @change="handlerConfim(2, $event)"
          />
          <el-checkbox
            v-model="addressForm.flag3"
            @change="handlerConfim(3, $event)"
            :true-label="1"
            :false-label="0"
            label="Set As Return Address"
            size="large"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="isDialogShow = false"> 取消 </el-button>
          <el-button @click="addAddress" type="danger"> 确定 </el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts" setup>
import { ElNotification } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { ref, reactive, onMounted, nextTick } from 'vue'
import {
  reqAddress,
  reqAddAddress,
  reqDeleteAddress,
  reqGetAddress,
  reqUpdateAddress
} from '@/api/shopee/setting'

let addressForm = ref({
  id: '',
  name: '',
  phone: '',
  area: '',
  address: '',
  postalCode: '',
  flag1: 0,
  flag2: 0,
  flag3: 0
})
let addressFormRef = ref()
const addressFormRules = {
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入电话', trigger: 'blur' }],
  area: [{ required: true, message: '请输入城市/地区', trigger: 'blur' }],
  address: [{ required: true, message: '请输入详细地址', trigger: 'blur' }],
  postalCode: [{ required: true, message: '请输入邮政编码', trigger: 'blur' }]
}
let isDialogShow = ref(false)
let isDialogShow1 = ref(false)

const isCheckAddress = computed(() => {
  return (index) => {
    return addressList.value.findIndex((itc) => itc['flag' + index] == 1)
  }
})
onMounted(() => {
  getAddressList()
})

const addressList: any = ref([])
const getAddressList = async () => {
  const res = await reqAddress({ paheNo: 1, pageSize: 10 })
  addressList.value = res.list.reverse() || []
}

const openAddressDialog = () => {
  Object.assign(addressForm.value, {
    id: '',
    name: '',
    phone: '',
    area: '',
    address: '',
    postalCode: '',
    flag1: 0,
    flag2: 0,
    flag3: 0
  })
  isDialogShow.value = true
  nextTick(() => {
    addressFormRef.value.clearValidate()
  })
}

const addAddress = () => {
  addressFormRef.value.validate(async (rule) => {
    if (!rule) return
    // if (addressList.value.length) await deleteDaaress(addressList.value[0])
    console.log(addressForm.value)
    if (addressForm.value.id) {
      await reqUpdateAddress(addressForm.value)
    } else {
      await reqAddAddress(addressForm.value)
    }
    ElNotification({
      message: '操作成功',
      type: 'success'
    })
    isDialogShow.value = false
    await getAddressList()
  })
}
const handlerConfim = (type, val) => {
  if (val == 0) {
    addressForm.value['flag' + type] = 1
    if (isCheckAddress.value(type) != -1) {
      ElMessageBox.confirm('是否取消当前默认地址', '提示', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'info'
      })
        .then(() => {
          addressForm.value['flag' + type] = 0
        })
        .catch(() => {
          addressForm.value['flag' + type] = 1
        })
    }else{
      addressForm.value['flag' + type] = 0
    }
  } else {
    addressForm.value['flag' + type] = 0
    if (isCheckAddress.value(type) != -1) {
      ElMessageBox.confirm('当前地址已有默认值确认修改当前默认地址', '提示', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'info'
      })
        .then(() => {
          addressForm.value['flag' + type] = 1
        })
        .catch(() => {
          addressForm.value['flag' + type] = 0
        })
    }else{
      addressForm.value['flag' + type] = 1
    }
  }
}
const editDaaress = async (item) => {
  addressForm.value.id = item.id
  let data = await reqGetAddress(item.id)
  console.log(data)
  addressForm.value = data
  isDialogShow.value = true
  nextTick(() => {
    addressFormRef.value.clearValidate()
  })
}

const deleteDaaress = async (item) => {
  await reqDeleteAddress(item.id)
  ElNotification({
    message: '操作成功',
    type: 'success'
  })
  await getAddressList()
}
</script>

<style scoped lang="scss">
.list-wrap {
  margin: 40px 0;
  font-size: 14px;

  .list-empty {
    width: 100%;
    height: 500px;
    font-size: 26px;
    line-height: 300px;
    color: #333;
    text-align: center;
    cursor: pointer;
  }

  .list-items {
    margin-bottom: 20px;

    .item-name {
      margin-bottom: 20px;
      font-weight: 500;
      color: #333;
    }

    .item-content {
      display: flex;
      align-items: flex-start;
      padding: 20px;
      background-color: #fff;
      border-radius: 10px;
      justify-content: space-between;

      .content-info {
        flex: 1;
        font-weight: 500;

        .info-item {
          display: flex;
          align-items: center;
          margin-bottom: 20px;

          .info-label {
            width: 100px;
            font-weight: 500;
            color: #666;
          }

          .info-value {
            flex: 1;
            margin-right: 20px;
            font-weight: 500;
            color: #333;
          }
        }
      }

      .content-btn {
        width: max-content;
        color: #025efd;
        cursor: pointer;
      }
    }
  }
}
</style>
