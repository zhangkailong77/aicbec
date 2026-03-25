<!--
 * @Author: DaiJiaMing 852863600@qq.com
 * @Date: 2024-04-17 16:48:27
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @LastEditTime: 2024-04-23 16:38:23
 * @FilePath: warehouse.vue
 * @Descripttion: 
-->

<template>
  <div class="view-wrap">
    <div class="flex-box hover-pointer" @click="goBack">
      <el-icon color="#0000008c">
        <ArrowLeft />
      </el-icon>
      <span class="color-c">Account Settings</span>
    </div>
    <div class="color-b font-b m-b-20" style="font-size: 28px">Warehouse Settings</div>

    <el-card shadow="never">
      <div class="flex-box flex-jc-sb m-b-30">
        <div class="font-20 color-b font-b">Pickup Warehouse</div>
        <el-button color="#eee" :disabled="pickupList.length" @click="openDialog('pickup', undefined)">Add Pickup
          Warehouse</el-button>
      </div>
      <div class="table-wrap">
        <el-table :data="pickupList" :header-cell-style="{ background: '#f5f5f5' }" max-height="50vh">
          <el-table-column label="Warehouse name/code" show-overflow-tooltip width="300px">
            <template #default="scope">
              <div class="font-b color-b">{{ scope.row.wname }}</div>
              <div class="font-12 font-b color-c">Warehouse Code: {{ scope.row.wcode || '--' }}</div>
              <el-tag>Default warehouse</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="Address" show-overflow-tooltip width="300px">
            <template #default="scope">
              <div class="font-b-500 color-b">{{ scope.row.address1 || '--' }}</div>
              <div class="font-b-500 color-b">{{ scope.row.address2 || '--' }}</div>
              <div class="font-b-500 color-b">Postcode: --</div>
            </template>
          </el-table-column>
          <el-table-column label="Contact" show-overflow-tooltip width="200px">
            <template #default="scope">
              <div class="font-b-500 color-b">{{ scope.row.phone }}</div>
              <div class="font-b-500 color-b">{{ scope.row.name }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="Region" label="Region" show-overflow-tooltip>
            <template #default>
              <el-tag type="info">Malaysia</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="Status" label="Status" show-overflow-tooltip>
            <template #default>
              <el-tag type="success">Open</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="Actions" show-overflow-tooltip>
            <template #default="{ row }">
              <div class="font-b color-g hover-pointer" @click="openDialog('pickup', row)">Edit</div>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>

    <div style="height: 20px"></div>

    <el-card shadow="never">
      <div class="flex-box flex-jc-sb m-b-30">
        <div class="font-20 color-b font-b">Return Warehouse</div>
        <el-button color="#eee" :disabled="returnList.length" @click="openDialog('return', undefined)">Add Return
          Warehouse</el-button>
      </div>
      <div class="table-wrap">
        <el-table :data="returnList" :header-cell-style="{ background: '#f5f5f5' }" max-height="50vh">
          <el-table-column label="Warehouse name/code" show-overflow-tooltip width="300px">
            <template #default="scope">
              <div class="font-b color-b">{{ scope.row.wname }}</div>
              <div class="font-12 font-b color-c">Warehouse Code: {{ scope.row.wcode || '--' }}</div>
              <!-- <el-tag type="">{{ scope.row.type }}</el-tag> -->
            </template>
          </el-table-column>
          <el-table-column label="Address" show-overflow-tooltip width="300px">
            <template #default="scope">
              <div class="font-b-500 color-b">{{ scope.row.address1 || '--' }}</div>
              <div class="font-b-500 color-b">{{ scope.row.address2 || '--' }}</div>
              <div class="font-b-500 color-b">Postcode: --</div>
            </template>
          </el-table-column>
          <el-table-column label="Contact" show-overflow-tooltip width="200px">
            <template #default="scope">
              <div class="font-b-500 color-b">{{ scope.row.phone }}</div>
              <div class="font-b-500 color-b">{{ scope.row.name }}</div>
            </template>
          </el-table-column>
          <el-table-column prop="Region" label="Region" show-overflow-tooltip>
            <template #default>
              <el-tag type="info">Malaysia</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="Status" label="Status" show-overflow-tooltip>
            <template #default>
              <el-tag type="success">Open</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="Actions" show-overflow-tooltip>
            <template #default="{ row }">
              <div class="font-b color-g hover-pointer" @click="openDialog('return', row)">Edit</div>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>

  </div>

  <el-dialog
v-model="dialogVisible" align-center
    :title="warehouseType == 'pickup' ? 'Pickup Warehouse Address' : 'Return Warehouse Address'">
    <el-row>
      <div class="tips-box flex-box m-b-20" style="width: 100%">
        <el-icon color="#337ff8">
          <WarningFilled />
        </el-icon>
        <div class="m-l-20 font-14 color-b font-b-500">
          To ensure the logistics efficiency, please fill in the accurate warehouse address carefully.
        </div>
      </div>
      <el-form ref="formRef" :model="form" :rules="rules" label-position="top" hide-required-asterisk>
        <el-row :gutter="10">
          <el-col :span="24">
            <el-form-item label="Warehouse Name" prop="wname">
              <el-input v-model="form.wname" placeholder="please enter warehouse name" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="Contact Person" prop="name">
              <el-input v-model="form.name" placeholder="please enter contact person" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="Phone Number" prop="phone">
              <el-input v-model="form.phone" placeholder="please enter phone number" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="Address" prop="address1">
              <template #label>
                <div class="flex-box">
                  <div class="m-r-5">Address</div>
                  <el-tooltip
                    content="To ensure that the logistics service runs smoothly, please enter the full, accurate address."
                    placement="top-start">
                    <el-icon color="#0000008c">
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                </div>
              </template>
              <el-input v-model="form.address1" placeholder="please enter address" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="" prop="address2">
              <el-input v-model="form.address2" placeholder="please enter area" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-row>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button color="#009995" @click="formCheck(formRef)">Save</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from 'vue'
import { reqAddRess, addAddRess, updateAddRess } from '@/api/tiktok/account'
import { useRouter } from 'vue-router';
const $router = useRouter()

onMounted(() => {
  getAddressList(0)
  getAddressList(1)
})

const params = reactive<any>({
  pageNo: 1,
  pageSize: 10
})
const pickupList = ref([])
const returnList = ref([])
const getAddressList = async (type) => {
  params.type = type
  const res = await reqAddRess(params)
  type == 0 ? pickupList.value = res.list : returnList.value = res.list
}

let warehouseType = ref('')
let dialogVisible = ref(false)
const formRef = ref()
let form = reactive<any>({
  wname: '',
  name: '',
  phone: '',
  address1: '',
  address2: '',
})
const rules = {
  wname: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  name: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  phone: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  address1: [{ required: true, message: 'This field is required', trigger: 'blur' }],
  address2: [{ required: true, message: 'This field is required', trigger: 'blur' }],
}

const openDialog = (type, row) => {
  warehouseType.value = type
  formRef.value?.clearValidate()
  const obj = row || {
    wname: '',
    name: '',
    phone: '',
    address1: '',
    address2: '',
  }
  Object.assign(form, obj)
  dialogVisible.value = true
}

const formCheck = async (formRef) => {
  if (!formRef) return
  await formRef.validate(async (valid) => {
    if (valid) {
      if (form.id) {
        await updateAddRess(form)
      } else {
        warehouseType.value == 'pickup' ? form.type = 0 : form.type = 1
        await addAddRess(form)
      }
      dialogVisible.value = false
      ElMessage.success('Success')
      warehouseType.value == 'pickup' ? getAddressList(0) : getAddressList(1)
    }
  })
}

const goBack = () => {
  $router.push('/account/settings')
}

</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.tips-box {
  padding: 10px 15px;
  background-color: #e1ecfe;
  border-radius: 10px;
}
</style>
