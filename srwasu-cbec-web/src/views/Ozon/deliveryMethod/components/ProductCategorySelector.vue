<template>
  <div class="category-selector">
    <h3>您要发运哪些商品</h3>
    <div
      v-for="item in sortedCategories"
      :key="item.category_id"
      class="category-item"
      :class="{ 'is-selected': item.category_id === modelValue }"
      @click.prevent="handleSelect(item)"
    >
      <label>
        <input
          type="radio"
          name="productCategory"
          :value="item.category_id"
          :checked="item.category_id === modelValue"
        />
        <span class="custom-radio"></span>
        <span class="label-text">{{ item.category_name }}</span>
      </label>
      <div class="range-info">
        <span>{{ formatRangeInfo(item) }}</span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { defineProps, computed } from 'vue';
import {OzonPostalServiceCategoryVO, OzonProviderTemplateVO} from '@/api/ozon/warehouse';

// 定义 props
const props = defineProps({
  categories: {
    type: Array as PropType<OzonPostalServiceCategoryVO[]>,
    required: true,
  },
  modelValue: {
    type: Number,
    required: true,
  },
  onSelectCategory: {
    type: Function as PropType<(carrier: OzonProviderTemplateVO) => void>,
    default: () => {},
    required: true,
  },
});

// 定义 emit
const emit = defineEmits<{
  (e: 'update:modelValue', value: number): void;
}>();

// 处理选择事件
const handleSelect = (item) => {
  emit('update:modelValue', item.category_id);
  if (props.onSelectCategory) {
    props.onSelectCategory(item);
  }
};

// 根据 category_list_number 对 categories 进行排序
const sortedCategories = computed(() => {
  return [...props.categories].sort((a, b) => a.category_list_number - b.category_list_number);
});

// 格式化重量范围
const formatWeightRange = (item: OzonPostalServiceCategoryVO) => {
  const { weight_min, weight_max } = item;
  if (!weight_min.valid && !weight_max.valid) return '';

  const formatWeight = (weight: number) => {
    return weight >= 1000 ? `${(weight / 1000).toFixed(0)} 公斤` : `${weight} 克`;
  };

  if (!weight_min.valid) return `至 ${formatWeight(weight_max.value)}`;
  if (!weight_max.valid) return `${formatWeight(weight_min.value)}起`;
  return `${formatWeight(weight_min.value)} – ${formatWeight(weight_max.value)}`;
};

// 格式化价格范围
const formatPriceRange = (item: OzonPostalServiceCategoryVO) => {
  const { price_min, price_max } = item;
  if (!price_min || !price_max || price_max.units === null) return '';

  const minPrice = price_min.units;
  const maxPrice = price_max.units;

  if (maxPrice === null) return `${minPrice} ₽起`;
  return `${minPrice} – ${maxPrice} ₽`;
};

// 组合重量范围和价格范围
const formatRangeInfo = (item: OzonPostalServiceCategoryVO) => {
  const weightRange = formatWeightRange(item);
  const priceRange = formatPriceRange(item);

  if (weightRange && priceRange) {
    return `${weightRange} • ${priceRange}`;
  } else if (weightRange) {
    return weightRange;
  } else if (priceRange) {
    return priceRange;
  } else {
    return '';
  }
};
</script>

<style scoped>
.category-selector {
  width: 384px;
}

.category-item {
  margin: 18px 0;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  user-select: none;
}

label {
  display: flex;
  align-items: center;
  cursor: pointer;
}

input[type='radio'] {
  display: none;
}

.custom-radio {
  width: 16px;
  height: 16px;
  border: 2px solid #999;
  border-radius: 50%;
  margin-right: 12px;
  position: relative;
  transition: all 0.3s ease;
}

input[type='radio']:checked + .custom-radio {
  border-color: #3e67ff;
  background-color: #3e67ff;
}

input[type='radio']:checked + .custom-radio::after {
  content: '';
  width: 8px;
  height: 8px;
  background-color: #ffffff;
  border-radius: 50%;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.label-text {
  font-size: 1em;
  color: #333;
  margin-bottom: 3px;
}

.range-info {
  color: #999;
  font-size: 0.8em;
  margin-left: 32px;
}
</style>
