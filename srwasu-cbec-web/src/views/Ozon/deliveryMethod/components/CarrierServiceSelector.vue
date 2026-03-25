<template>
  <div class="carrier-service-selector">
    <h3>请选择承运商服务</h3>
    <div>
      <NoDataCard
        :image="chooseCategoryImage"
        :title="'我们将在这里显示合适的承运商'"
        :description="'首先请选择您要发运的商品'"
        v-show="!selectedCategoryId"
        :style="{ height: '380px' }"
      />
    </div>

    <div class="service-container" v-show="selectedCategoryId != null">
      <OzonSearch
        placeholder="搜索"
        class="m-b-10 search-input"
        :model-value="searchKeyword"
        :search="handleSearch"
        :search-on-change="true"
        :style="{ height: '50px' }"
        @clear="handleClear"
      />
      <div>
        <NoDataCard
          :image="emptyImage"
          :title="'没有找到承运商服务'"
          :description="'请尝试更改您的请求或选择其他筛选器'"
          v-show="selectedCategoryId != null && filteredCarriers.length <= 0"
          :style="{ height: 'auto', backgroundColor: 'transparent', fontSize: '15px' }"
        />
      </div>
      <div
        v-show="filteredCarriers.length > 0"
        v-for="carrier in filteredCarriers"
        @click="handleSelect(carrier)"
        :key="carrier.template_id"
      >
        <div class="carrier-item interact-card" :class="{ 'active': carrier.template_id == props.modelValue.template_id }">
          <div class="carrier-header">
            <strong>{{ carrier.provider_name }}</strong>
            <span class="normal-tag hot">可靠且热门</span>
            <span class="normal-tag">我们建议</span>
          </div>
          <div class="carrier-desc">
            <span>{{ carrier.template_name }}</span>
          </div>
          <div class="attribute-container">
          <span class="attribute-item" v-if="carrier?.weight_type === 1">
            <svg>
              <use :href="`${icons}#icon-delivery-1`" />
            </svg>
            <span class="tag-label">体积重量</span>
          </span>
            <span class="attribute-item" v-if="carrier?.weight_type === 2">
            <svg>
              <use :href="`${icons}#icon-delivery-1`" />
            </svg>
            <span class="tag-label">物理重量</span>
          </span>
            <span class="attribute-item" v-if="carrier?.drop_off_in_your_city">
            <svg>
              <use :href="`${icons}#icon-delivery`" />
            </svg>
            <span class="tag-label">您所在城市的Drop-off投递点</span>
          </span>
            <span class="attribute-item" v-if="carrier?.has_battery">
            <svg>
              <use :href="`${icons}#icon-delivery-2`" />
            </svg>
            <span class="tag-label">运输电池</span>
          </span>
            <span class="attribute-item" v-if="carrier.has_battery !== undefined && !carrier?.has_battery">
            <svg>
              <use :href="`${icons}#icon-delivery-3`" />
            </svg>
            <span class="tag-label">不运输电池</span>
          </span>
          </div>
          <div class="limit-container">
            <span>限制:</span>
            <span class="limit-weight" v-if="carrier.weightLimit">
            {{ carrier.weightLimit }}
          </span>
            <span class="limit-price" v-if="carrier.priceLimit">
            {{ carrier.priceLimit }}
          </span>
            <span class="limit-size" v-if="carrier.sizeLimit">
            {{ carrier.sizeLimit }}
          </span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, watch, computed } from 'vue'
import OzonSearch from '@/views/Ozon/components/OzonSearch.vue'
import icons from '@/assets/svgs/ozon/icons.svg'
import { NoDataCard } from "@/views/Ozon/warehouse/components"
import { OzonProviderTemplateVO } from "@/api/ozon/warehouse"
import chooseCategoryImage from '@/assets/imgs/ozon/car-with-open-doors.png'
import emptyImage from '@/assets/imgs/ozon/magnifier_blue_question.png_m.png'

const props = defineProps({
  carrierList: {
    type: Array as PropType<OzonProviderTemplateVO[]>,
    required: true,
  },
  selectedCategoryId: {
    type: Number,
    required: true,
  },
  modelValue: {
    type: Number,
    required: true,
  },
  onSelect: {
    type: Function as PropType<(carrier: OzonProviderTemplateVO) => void>,
    default: () => {},
  },
})

// 定义 emit
const emit = defineEmits<{
  (e: 'update:modelValue', value): void
}>()

// 处理选择事件
const handleSelect = (carrier) => {
  props.onSelect(carrier);
  emit('update:modelValue', carrier);
}

// 按 category_id 分组的承运商列表
const groupedCarriers = ref<Record<number, OzonProviderTemplateVO[]>>({})

// 当前选中的承运商列表
const currentCarriers = computed(() => groupedCarriers.value[props.selectedCategoryId] || [])

// 过滤后的承运商列表（用于搜索）
const filteredCarriers = ref<OzonProviderTemplateVO[]>([])

// 搜索关键词
const searchKeyword = ref('')

// 在组件挂载时按 category_id 分组
onMounted(() => {
  // 按 category_id 分组
  props.carrierList.forEach((carrier) => {
    carrier.categories.forEach((category) => {
      if (!groupedCarriers.value[category.category_id]) {
        groupedCarriers.value[category.category_id] = []
      }
      groupedCarriers.value[category.category_id].push({
        ...carrier,
        weightLimit: formatWeightLimit(carrier.min_weight, carrier.max_weight),
        priceLimit: formatPriceLimit(carrier.min_price, carrier.max_price),
        sizeLimit: formatSizeLimit(carrier),
        tender_position: category.tender_position,
      })
    })
  })

  // 对每个 category_id 对应的承运商列表按 tender_position 排序
  for (const categoryId in groupedCarriers.value) {
    groupedCarriers.value[categoryId].sort((a, b) => a.tender_position - b.tender_position)
  }

  // 初始化当前选中的承运商列表
  filteredCarriers.value = currentCarriers.value
})

// 监听 selectedCategoryId 的变化
watch(
  () => props.selectedCategoryId,
  (newCategoryId) => {
    filteredCarriers.value = currentCarriers.value
    searchKeyword.value = ''
  }
)

// 搜索方法
const handleSearch = async (keyword: string) => {
  searchKeyword.value = keyword.toLowerCase();

  if (!searchKeyword.value) {
    filteredCarriers.value = currentCarriers.value;
  } else {
    filteredCarriers.value = await new Promise((resolve) => {
      setTimeout(() => {
        const result = currentCarriers.value.filter(
          (carrier) =>
            carrier.template_name.toLowerCase().includes(searchKeyword.value) ||
            carrier.provider_name.toLowerCase().includes(searchKeyword.value)
        );
        resolve(result);
      }, 500);
    });
  }
};

// 清空搜索框时触发
const handleClear = () => {
  searchKeyword.value = ''
  filteredCarriers.value = currentCarriers.value
}

// 格式化重量限制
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

// 格式化价格限制
const formatPriceLimit = (min, max) => {
  if (!min || !max || typeof min.valid !== 'boolean' || typeof max.valid !== 'boolean') return ''
  if ((!min.valid || min.value === 0) && (!max.valid || max.value === 0)) return ''
  if (!min.valid || min.value === 0) return `至 ${max.value} ₽`
  if (!max.valid || max.value === 0) return `${min.value} ₽起`
  return `${min.value} – ${max.value} ₽`
}

// 格式化尺寸限制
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

.carrier-service-selector {
  flex: 1;
  margin-left: 40px;
}

.search-input {
  height: 40px;
}

.carrier-item {
  padding: 18px 22px;
  margin-bottom: 16px;
}

.normal-tag {
  background-color: #8d8bff;
  color: #fff;
  font-size: 0.65em;
}

.normal-tag.hot {
  background-color: #1dae40;
  color: #fff;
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
</style>
