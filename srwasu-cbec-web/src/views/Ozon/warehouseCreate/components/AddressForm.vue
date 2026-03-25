<template>
  <div>
    <div class="row-average">
      <el-form-item class="inline-item" prop="address.country">
        <OzonSelectWithSearch
          :disabled="disabled"
          v-model="localFormData.country"
          placeholder="国家"
          :asyncOptions="loadCountryOptions"
          @update:model-value="handleCountryUpdate"
          :style="{width:'100%'}"
        />
      </el-form-item>

      <el-form-item class="inline-item" prop="address.city">
        <OzonSelect
          v-model="localFormData.city"
          placeholder="城市"
          type="text"
          :disabled=" !(!disabled && localFormData?.country?.trim())"
          labelField="shortName"
          :style="{width:'100%'}"
          :options="cityOptions"
        >
          <template #option="{ option }">
            <div style="display: flex; flex-direction: column; gap: 4px; padding: 4px 0;">
              <span style=" font-size: 14px;font-weight: bold; line-height: 16px;">{{ option.shortName }}</span>
              <span style="font-size: 12px; line-height: 14px; color: #666;">{{ option.fullName }}</span>
            </div>
          </template>


        </OzonSelect>
      </el-form-item>
    </div>

    <el-form-item prop="address.street">
      <OzonInput
        v-model="localFormData.street"
        :disabled="disabled"
        type="text"
        placeholder="街道"
      />
    </el-form-item>

    <div class="row-average">
      <el-form-item class="inline-item" prop="address.zipcode">
        <OzonInput
          v-model="localFormData.zipcode"
          :disabled="disabled"
          type="text"
          placeholder="邮政编码"
        />
      </el-form-item>

      <!-- <el-form-item class="inline-item" prop="address.floor">
        <OzonInput
          v-model="localFormData.floor"
          :disabled="disabled"
          type="text"
          placeholder="楼(非必填)"
        />
      </el-form-item> -->

      <!-- <el-form-item class="inline-item" prop="address.building">
        <OzonInput
          v-model="localFormData.building"
          :disabled="disabled"
          type="text"
          placeholder="栋(非必填)"
        />
      </el-form-item>

      <el-form-item v-if="hasApartment" class="inline-item" prop="address.apartment">
        <OzonInput
          v-model="localFormData.apartment"
          :disabled="disabled"
          type="text"
          placeholder="公寓/办公室(非必填)"
        />
      </el-form-item> -->
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, defineProps, defineEmits } from 'vue';
import {OzonInput, OzonSelect, OzonSelectWithSearch} from "@/views/Ozon/components";
// import {searchCity} from "@/views/Ozon/warehouseCreate/common";

const props = defineProps({
  formData: {
    type: Object,
    required: true,
  },
  hasApartment:{
    type: Boolean,
    default: false,
  },
  disabled:{
    type:Boolean,
    required: false,
  },
});

const emit = defineEmits(['update:formData']);

// 使用 computed 创建本地副本
const localFormData = computed({
  get: () => props.formData,
  set: (value) => emit('update:formData', value),
});

function handleCountryUpdate(newValue: string) {
  localFormData.value.city = '';
}

const cityOptions = [
  { shortName: "厦门", fullName: "中国福建省厦门市" },
  { shortName: "深圳", fullName: "中国广东省深圳市" },
  { shortName: "杭州", fullName: "中国浙江省杭州市" },
  { shortName: "天津", fullName: "中国天津市" },
  { shortName: "广州", fullName: "中国广东省广州市" },
];

const loadCountryOptions = async (query: string) => {
  // 模拟异步加载选项
  return new Promise<{ label: string; id: number }[]>((resolve) => {
    setTimeout(() => {
      const allOptions = [
        { label: "中国", id: 1 },
      ];

      // 筛选出模糊匹配的选项
      const filteredOptions = allOptions.filter((option) =>
        option.label.toLowerCase().includes(query.toLowerCase())
      );

      resolve(filteredOptions);
    }, 500);
  });
};

</script>

<style scoped>
.row-average {
  display: flex;
  justify-content: space-between;
  gap: 25px;
}

.row-average .inline-item {
  flex: 1;
}
</style>
