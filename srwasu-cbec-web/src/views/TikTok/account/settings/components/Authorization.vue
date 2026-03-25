<!--
 * @Description: 
 * @Author: M_Joe
 * @Date: 2024-01-09 09:50:29
 * @LastEditTime: 2024-04-18 17:57:00
 * @LastEditors: DaiJiaMing 852863600@qq.com
 * @Reference: 
-->
<template>
  <el-dialog v-model="showBrandDialog" align-center title="Select your type of authorization">
    <div class="flex-box flex-al-s flex-jc-sb">
      <div class="flex-1 authorization-type">
        <div
:class="actionIndex === index ? 'type-item action-type-item' : 'type-item'"
          v-for="(item, index) in authorizationList" :key="index" @click="change(item, index)">
          <div class="item-title">{{ item.label }}</div>
          <div class="item-tips">{{ item.tip }}</div>
        </div>
      </div>
      <div style="width: 2px;height: 480px;margin: 0 20px;background-color: #e5e5e5;"></div>
      <div class="flex-1 font-14 color-c font-b-500">
        <div class="m-b-20">Please prepare following documents before adding trademark information:</div>
        <div class="flex-box flex-al-s">
          <el-icon color="#0000008c" size="16" class="m-r-10">
            <Tickets />
          </el-icon>
          <div class="font-14 color-c font-b-500">
            <div class="m-b-10">
              <div v-if="actionIndex === 0">Trademark registration certificate</div>
              <div v-if="actionIndex === 1">National Exclusive 1st Level Authorized Document (Your document may look
                different from our sample)</div>
              <div v-if="actionIndex === 2 || actionIndex === 3 || actionIndex === 4" class="m-b-10">
                <div>1st level authorized document (Your document may look different from our sample)</div>
                <div class="font-14 color-g font-b hover-pointer">View sample</div>
              </div>
              <div v-if="actionIndex === 3 || actionIndex === 4" class="m-b-10">
                <div>2nd level authorized document (Your document may look different from our sample)</div>
                <div class="font-14 color-g font-b hover-pointer">View sample</div>
              </div>
              <div v-if="actionIndex === 4">
                <div>3rd Level Authorized Document (Your document may look different from our sample)</div>
                <div class="font-14 color-g font-b hover-pointer">View sample</div>
              </div>
              <div v-if="actionIndex === 5">
                <div>proof of purchase can be an invoice or receipt. (Your document may look different from our sample)
                </div>
                <div style="margin: 30px 0">「only for cb seller」</div>
                <div>For sellers who have the right to sell products by proof of purchase, those products need to be
                  shipped from outside Mainland China.</div>
              </div>

            </div>
            <div
class="font-14 color-g font-b hover-pointer"
              v-if="actionIndex === 0 || actionIndex === 1 || actionIndex === 5">View sample</div>
          </div>
        </div>
      </div>
    </div>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="showBrandDialog = false">Cancel</el-button>
        <el-button color="#009995" @click="goPage('/account/settings/qualification/addBrand', actionAuthorization)"> OK
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { ref, reactive, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router';
const $router = useRouter()
const $route = useRoute()
const props = defineProps({ modelValue: Boolean })
const emit = defineEmits(['update:modelValue'])

const showBrandDialog = computed({
  set: (val) => {
    emit('update:modelValue', val)
  },
  get: () => {
    return props.modelValue
  }
})

const authorizationList = [
  { label: 'Trademark owner', value: 'owner', tip: 'You have applied for or acquired a trademark through the relevant authorities.' },
  { label: 'National Exclusive 1st Level Authorized Seller', value: 'national', tip: 'You do not own the trademark, but received exclusive distribution rights authorization from the trademark owner.' },
  { label: '1st level authorized seller', value: 'first', tip: 'You do not own the trademark but have been authorized by the trademark owner to sell its products.' },
  { label: '2nd level authorized seller', value: 'second', tip: 'You do not own the trademark but have been authorized by an authorized seller to sell its products.' },
  { label: '3rd Level Authorized Seller', value: 'third', tip: 'You do not own the trademark but have been authorized by the trademark owner to sell its products.' },
  { label: 'Proof of Purchase Seller', value: 'receipt', tip: 'You purchased the products directly from the brand principle or authorized distributor, and you are able to provide proof of purchase to justify.' },
]
let actionIndex = ref(0)
let actionAuthorization = ref({})
actionAuthorization.value = authorizationList[0]
const change = (item, index) => {
  actionAuthorization.value = item
  actionIndex.value = index
}

const goPage = (path, params) => {
  $router.push({
    path,
    query: params ? { type: params.value } : {}
  })
}
</script>

<style scoped lang="scss">
@import url('@/views/TikTok/tiktok.scss');

.authorization-type {

  .type-item {
    position: relative;
    padding: 10px;
    margin-bottom: 20px;
    cursor: pointer;
    border: 1px solid #e5e5e5;
    border-radius: 5px;

    .item-title {
      margin-bottom: 10px;
      font-size: 14px;
      font-weight: 500;
      color: #000000eb;
    }

    .item-tips {
      display: none;
    }

    &::before {
      position: absolute;
      top: 15px;
      right: 10px;
      padding: 5px;
      border: 1px solid #e5e5e5;
      border-radius: 50%;
      content: '';
    }
  }

  .action-type-item {
    background-color: #d9f0ef;
    border: 1px solid #009995;

    .item-title {
      font-weight: bold;
      color: #009995;
    }

    .item-tips {
      display: block;
      color: #0000008c;
    }

    &::before {
      position: absolute;
      top: 15px;
      right: 10px;
      padding: 2px;
      border: 5px solid #009995;
      border-radius: 50%;
      content: '';
    }
  }
}
</style>
