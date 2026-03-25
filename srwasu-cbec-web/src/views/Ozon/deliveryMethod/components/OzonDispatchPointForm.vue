<template>
  <div>
    <ElForm :model="formData" :rules="formRules" ref="formRef" class="container">
      <div class="dispatch-point-container">
        <h3>请选择发运点</h3>
        <OzonSearch
          placeholder="地址"
          class="m-b-10 search-input"
          :model-value="searchKeyword"
          :search="handleSearch"
          :search-on-change="true"
          :style="{ height: '46px' }"
          @clear="handleClear"
        />
        <h3 v-if="filteredPoints.length === 0" class="no-results">未找到任何内容</h3>
        <ElScrollbar class="address-scrollbar">
          <div
            v-for="point in filteredPoints"
            :key="point.id"
            :class="{ active: selectedPointId === point.id }"
            class="interact-card m-b-10 font-bold font-17"
            :style="{ padding: '15px', borderRadius: '10px' }"
            @click="handleAddressSelect(point)"
          >
            {{ point.address }}
          </div>
        </ElScrollbar>
      </div>

      <div class="dispatch-time-container">
        <h3>请指出您方便运送订单的时间。</h3>
        <NoDataCard
          v-if="selectedPointId === null"
          :image="emptyImage"
          :title="'请选择发运点'"
          :description="'我们将为您提供您需要转移配送的时间选项'"
          image-width="120px"
          image-height="120px"
          :style="{ height: 'auto', backgroundColor: 'transparent', fontSize: '15px', paddingTop: '80px' }"
        />
        <div v-show="selectedPointId !== null">
          <el-alert
            class="tip-card-info m-b-10"
            :closable="true"
            :style="{ width: '100%', }"
          >
            <p class="text-15">
              请关注“来自我的仓库的订单”部分中的“发货日期”字段。您将考虑已设置的备货时间来发运订单
            </p>
            <p class="font-bold text-16 color-deep-blue">了解有关备货的详细信息</p>
          </el-alert>
          <el-form-item prop="time">
            <OzonSelectWithSearch
              placeholder="发运时间"
              :options="timeOptions"
              type="text"
              v-model="formData.time"
              @select="handleTimeSelect"
              :is-fixed-option="true"
              :is-auto-clear-search-keyword="true"
              :min-query-length="0"
              :style="{ width: '420px' }"
            />
          </el-form-item>
        </div>
      </div>
    </ElForm>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { OzonSearch, OzonSelectWithSearch } from '@/views/Ozon/components/index'
import { ozonDispatchPoints } from '@/views/Ozon/deliveryMethod/common'
import emptyImage from "@/assets/imgs/ozon/hand-pointing-left.png";
import {NoDataCard} from "@/views/Ozon/warehouse/components";
import {ElForm} from "element-plus";

const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
})

const emit = defineEmits<{
  (e: 'update:modelValue', value: { id: number,name: string; address: string; time: string }): void
}>()


const formData = ref({
  time: props.modelValue.time,
});

const formRules = ref({
  time: [
    { required: true, message: '请选择发运时间', trigger: 'blur' },
  ],
});

const formRef = ref<InstanceType<typeof ElForm> | null>(null);

const searchKeyword = ref('')

const addressPoints = ref(ozonDispatchPoints)

const filteredPoints = computed(() => {
  if (!searchKeyword.value) return addressPoints.value
  return addressPoints.value.filter((point) =>
    point.address.toLowerCase().includes(searchKeyword.value.toLowerCase())
  )
})

const selectedPointId=ref(props.modelValue.id)

const handleAddressSelect = (point) => {
  selectedPointId.value = point.id;
  emit('update:modelValue', {
    id: point.id,
    name: point.name,
    address: point.address,
    time: selectedTime.value
  })
}

const handleSearch = (keyword: string) => {
  searchKeyword.value = keyword
}

const handleClear = () => {
  searchKeyword.value = ''
}

const generateTimeOptions = () => {
  const options = []
  for (let hour = 0; hour <= 17; hour++) {
    for (let minute of [0, 30]) {
      const time = `${String(hour).padStart(2, '0')}:${String(minute).padStart(2, '0')}`
      options.push(time)
    }
  }
  return options
}

const timeOptions = computed(() => generateTimeOptions())

const selectedTime = ref(props.modelValue.time)
const handleTimeSelect = (value: string) => {
  selectedTime.value = value.label;
  emit('update:modelValue', {
    ...props.modelValue,
    time: value.label
  });
};

const validate = async () => {
  if(!props.modelValue.id){
    throw new Error('请选择发运点');
  }
  try {
    await formRef.value?.validate();
    return true;
  } catch (error) {
    throw new Error('请选择发运时间');
  }
};

defineExpose({ validate });
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.container {
  display: flex;
  gap: 30px;
  font-family: sans-serif;
}

.dispatch-point-container {
  flex: 1;
  max-width: 32%;
}

.dispatch-time-container {
  flex: 1;
}

.address-scrollbar {
  height: 600px;
  border-top: 1px solid #ddd;
  border-bottom: 1px solid #ddd;
  border-radius: 4px;
  padding: 10px;
  margin-bottom: 50px;
}

.no-results {
  text-align: center;
  margin-top: 20px;
}
</style>
