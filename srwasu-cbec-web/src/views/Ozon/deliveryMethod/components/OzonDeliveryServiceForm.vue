<template>
  <div v-if="isEditMode">
    <div class="tip-card-warn" :style="{ width: '100%', padding: '10px 0' }">
      <p class="m-l-10 text-15">您无法在此步骤中更改设置。对于其他更改，请转到另一个步骤</p>
    </div>
    <div :style="{ width: '800px' }" class="p-t-20">
      <h3 class="p-t-20 p-b-20">请选择承运商服务</h3>
      <div class="carrier-item interact-card" :class="{ active: selectedTemplate.template_id == props.modelValue.template_id }">
        <div class="carrier-header">
          <strong>{{ selectedTemplate.provider_name }}</strong>
        </div>
        <div class="carrier-desc">
          <span>{{ selectedTemplate.template_name }}</span>
        </div>
        <div class="attribute-container">
          <span class="attribute-item" v-if="selectedTemplate?.weight_type === 1">
            <svg>
              <use :href="`${icons}#icon-delivery-1`" />
            </svg>
            <span class="tag-label">体积重量</span>
          </span>
          <span class="attribute-item" v-if="selectedTemplate?.weight_type === 2">
            <svg>
              <use :href="`${icons}#icon-delivery-1`" />
            </svg>
            <span class="tag-label">物理重量</span>
          </span>
          <span class="attribute-item" v-if="selectedTemplate?.drop_off_in_your_city">
            <svg>
              <use :href="`${icons}#icon-delivery`" />
            </svg>
            <span class="tag-label">您所在城市的Drop-off投递点</span>
          </span>
          <span class="attribute-item" v-if="selectedTemplate?.has_battery">
            <svg>
              <use :href="`${icons}#icon-delivery-2`" />
            </svg>
            <span class="tag-label">运输电池</span>
          </span>
          <span class="attribute-item" v-if="selectedTemplate.has_battery !== undefined && !selectedTemplate?.has_battery">
            <svg>
              <use :href="`${icons}#icon-delivery-3`" />
            </svg>
            <span class="tag-label">不运输电池</span>
          </span>
        </div>
        <div class="limit-container">
          <span>限制:</span>
          <span class="limit-weight" v-if="selectedTemplate.weightLimit">{{ selectedTemplate.weightLimit }}</span>
          <span class="limit-price" v-if="selectedTemplate.priceLimit">{{ selectedTemplate.priceLimit }}</span>
          <span class="limit-size" v-if="selectedTemplate.sizeLimit">{{ selectedTemplate.sizeLimit }}</span>
        </div>
      </div>
    </div>
  </div>

  <div class="container" v-else>
    <ProductCategorySelector
      :categories="ozonPostalServiceCategories"
      :on-select-category="onCategoryChanged"
      v-model="selectedCategoryId"
    />
    <CarrierServiceSelector
      v-model="selectedTemplate"
      :carrierList="ozonProviderTemplates"
      :selectedCategoryId="selectedCategoryId"
      :on-select="onSelect"
    />
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import ProductCategorySelector from './ProductCategorySelector.vue'
import CarrierServiceSelector from './CarrierServiceSelector.vue'
import { ozonPostalServiceCategories, ozonProviderTemplates } from "@/views/Ozon/deliveryMethod/common"
import {OzonProviderTemplateVO} from "@/api/ozon/warehouse";
import icons from "@/assets/svgs/ozon/icons.svg";

const props = defineProps({
  modelValue: {
    type: Object as () => OzonProviderTemplateVO,
    required: true,
  },
  isEditMode:{
    type:Boolean,
    required: false,
  },
  onSelect: {
    type: Function as PropType<(carrier: OzonProviderTemplateVO) => void>,
    default: () => {},
    required: true,
  },
  onSelectCategory: {
    type: Function as PropType<(carrier: OzonProviderTemplateVO) => void>,
    default: () => {},
    required: true,
  },
});

const emit = defineEmits<{
  (e: 'update:modelValue', value: OzonProviderTemplateVO): void;
}>();

const selectedCategoryId = ref(null)
const selectedTemplate = ref<OzonProviderTemplateVO>({});

onMounted(() => {
  if (props.isEditMode && props.modelValue?.template_id) {
    const template = ozonProviderTemplates.find(
      (template) => template.template_id === props.modelValue.template_id
    );
    if (template) {
      selectedTemplate.value = {
        ...template,
        weightLimit: formatWeightLimit(template.min_weight, template.max_weight),
        priceLimit: formatPriceLimit(template.min_price, template.max_price),
        sizeLimit: formatSizeLimit(template),
      };
    }
    emit("update:modelValue",selectedTemplate.value);
  }
});


function onCategoryChanged(item) {
  props.onSelectCategory(item);
  selectedTemplate.value = {};
  emit("update:modelValue",selectedTemplate.value);
}

const formatWeightLimit = (min, max) => {
  if (!min || !max || typeof min.valid !== 'boolean' || typeof max.valid !== 'boolean') return ''
  if ((!min.valid || min.value === 0) && (!max.valid || max.value === 0)) return ''
  const formatWeight = (weight) => {
    if (typeof weight !== 'number' || weight <= 0) return ''
    return weight >= 1000 ? `${(weight / 1000).toFixed(0)} 公斤` : `${weight} 克`
  }
  if (!min.valid || min.value === 0) return `至 ${formatWeight(max.value)}`
  if (!max.valid || max.value === 0) return `${formatWeight(min.value)}起`
  return `${formatWeight(min.value)} – ${formatWeight(max.value)}`
}

const formatPriceLimit = (min, max) => {
  if (!min || !max || typeof min.valid !== 'boolean' || typeof max.valid !== 'boolean') return ''
  if ((!min.valid || min.value === 0) && (!max.valid || max.value === 0)) return ''
  if (!min.valid || min.value === 0) return `至 ${max.value} ₽`
  if (!max.valid || max.value === 0) return `${min.value} ₽起`
  return `${min.value} – ${max.value} ₽`
}

const formatSizeLimit = (carrier) => {
  if (!carrier || typeof carrier !== 'object') return ''
  const { min_length, max_length, min_width, max_width, min_height, max_height } = carrier
  if (
    !min_length ||
    !max_length ||
    !min_width ||
    !max_width ||
    !min_height ||
    !max_height ||
    typeof min_length.valid !== 'boolean' ||
    typeof max_length.valid !== 'boolean' ||
    typeof min_width.valid !== 'boolean' ||
    typeof max_width.valid !== 'boolean' ||
    typeof min_height.valid !== 'boolean' ||
    typeof max_height.valid !== 'boolean'
  ) {
    return ''
  }
  if (
    (!min_length.valid || min_length.value === 0) ||
    (!max_length.valid || max_length.value === 0) ||
    (!min_width.valid || min_width.value === 0) ||
    (!max_width.valid || max_width.value === 0) ||
    (!min_height.valid || min_height.value === 0) ||
    (!max_height.valid || max_height.value === 0)
  ) {
    return ''
  }
  const formatSize = (size) => {
    if (typeof size !== 'number' || size <= 0) return ''
    return (size / 10).toFixed(0)
  }
  const length = formatSize(max_length.value)
  const width = formatSize(max_width.value)
  const height = formatSize(max_height.value)
  if (!length || !width || !height) return ''
  return `${length} × ${width} × ${height} 厘米`
}
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.container {
  display: flex;
  flex-direction: row;
  font-family: sans-serif;
}

.carrier-header {
  display: flex;
  align-items: center;
  font-size: 1.2em;
  gap: 8px;
}

.carrier-desc {
  color: #666;
  font-size: 0.9em;
  margin-bottom: 12px;
}

.limit-container {
  color: #666;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  align-items: center;
}

.limit-container > span:not(:first-child):not(:nth-child(2))::before {
  content: '•';
  margin-right: 4px;
}

.attribute-container {
  color: #666;
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
}

.attribute-container svg {
  width: 24px;
  height: 24px;
}

.attribute-item {
  display: flex;
  align-items: center;
  gap: 4px;
}

.carrier-item {
  padding: 18px 22px;
  margin-bottom: 16px;
  min-height: 100px;
}
</style>
