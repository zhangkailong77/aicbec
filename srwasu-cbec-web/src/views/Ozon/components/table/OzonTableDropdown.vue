<template>
  <div
    class="custom-dropdown"
    ref="dropdownContainer"
    @mouseenter="handleMouseEnter"
    @mouseleave="handleMouseLeave"
  >
    <div
      class="dropdown-trigger"
      ref="dropdownTrigger"
      @click="handleClick"
      :class="{
        'trigger-active': isOpen && isClickTrigger,
        'highlight-top': isMenuAbove && isOpen && isClickTrigger,
        'highlight-bottom': !isMenuAbove && isOpen && isClickTrigger
      }"
    >
      <slot name="trigger">
        <div class="text-container">
          <slot name="text-container">
            <button class="default-trigger">
              {{ triggerText }}
              <span class="arrow" :class="{ 'arrow-up': isOpen, 'arrow-down': !isOpen }"></span>
            </button>
          </slot>
        </div>
      </slot>
    </div>

    <Teleport to="body">
      <transition name="slide-fade">
        <div
          v-if="isOpen"
          ref="dropdownMenu"
          class="dropdown-menu"
          :style="{ ...dropdownMenuStyle, maxHeight: `${maxHeight}px` }"
          :data-position="isMenuAbove ? 'above' : 'below'"
          @mouseenter="handleMenuMouseEnter"
          @mouseleave="handleMenuMouseLeave"
        >
          <slot name="menu" :toggleDropdown="toggleDropdown"></slot>
        </div>
      </transition>
    </Teleport>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount, watch, nextTick } from 'vue';
const emit = defineEmits(['close']);
defineOptions({ name: "OzonTableDropDown" });

const props = defineProps({
  dynamicPosition: {
    type: Boolean,
    default: true,
  },
  triggerType: {
    type: String,
    default: 'click',
    validator: (value: string) => ['click', 'hover'].includes(value),
  },
  offsetY: {
    type: Number,
    default: 8,
  },
  alignment: {
    type: String,
    default: 'left',
    validator: (value: string) => ['left', 'right'].includes(value),
  },
  maxHeight: {
    type: Number,
    default: 400,
  },
  isOpen: {
    type: Boolean,
    default: false,
  },
  cellStyle:{
    type: Object,
  }
});

const isOpen = ref(props.isOpen);
const isMenuAbove = ref(false);
const isClickTrigger = ref(false);
const triggerText = ref('下拉菜单');
const dropdownMenuStyle = ref({
  top: '0',
  left: '0',
});

const handleClose = () => {
  isOpen.value = false;
  emit('close');
};

const dropdownContainer = ref<HTMLElement | null>(null);
const dropdownTrigger = ref<HTMLElement | null>(null);
const dropdownMenu = ref<HTMLElement | null>(null);

// 监听 props.isOpen 的变化
watch(() => props.isOpen, (newValue) => {
  isOpen.value = newValue;
});

// 处理点击事件
const handleClick = () => {
  if (props.triggerType === 'click') {
    isClickTrigger.value = true;
    toggleDropdown();
  }
};

// 处理鼠标悬停事件
const handleMouseEnter = () => {
  if (props.triggerType === 'hover') {
    isClickTrigger.value = false;
    toggleDropdown();
  }
};

// 处理鼠标离开事件
const handleMouseLeave = () => {
  if (props.triggerType === 'hover') {
    isOpen.value = false;
  }
};

// 处理菜单悬停事件
const handleMenuMouseEnter = () => {
  if (props.triggerType === 'hover') {
    isOpen.value = true;
  }
};

// 处理菜单离开事件
const handleMenuMouseLeave = () => {
  if (props.triggerType === 'hover') {
    isOpen.value = false;
  }
};

const toggleDropdown = async () => {
  isOpen.value = !isOpen.value;
  if (isOpen.value && props.dynamicPosition) {
    await nextTick();
    // 强制触发浏览器重排确保尺寸正确
    if (dropdownMenu.value) {
      void dropdownMenu.value.offsetHeight; // 触发重排
    }
    calculateDropdownPosition();
    // 添加安全校验：50ms后重新计算位置
    setTimeout(calculateDropdownPosition, 50);
  }
  if (!isOpen.value) {
    handleClose();
  }
};

const calculateDropdownPosition = () => {
  if (!dropdownTrigger.value || !dropdownMenu.value) return;

  const buttonRect = dropdownTrigger.value.getBoundingClientRect();
  const menuHeight = dropdownMenu.value.offsetHeight;

  // 处理初次渲染高度为0的情况
  if (menuHeight === 0) {
    setTimeout(calculateDropdownPosition, 50); // 延迟重试
    return;
  }

  const menuWidth = dropdownMenu.value.offsetWidth;
  const scrollY = window.scrollY;
  const scrollX = window.scrollX;

  let top: number, left: number;

  if (props.dynamicPosition) {
    const spaceBelow = window.innerHeight - buttonRect.bottom;
    const requiredSpace = menuHeight + props.offsetY;

    // 核心判断逻辑
    if (spaceBelow < requiredSpace) {
      top = buttonRect.top + scrollY - menuHeight - props.offsetY;
      isMenuAbove.value = true;
    } else {
      top = buttonRect.bottom + scrollY + props.offsetY;
      isMenuAbove.value = false;
    }

    // 水平对齐
    left = props.alignment === 'right'
      ? buttonRect.right + scrollX - menuWidth
      : buttonRect.left + scrollX;

    // 边界保护
    const maxLeft = window.innerWidth - menuWidth - 8;
    left = Math.min(maxLeft, Math.max(scrollX, left));
  } else {
    // 非动态定位逻辑保持不变
  }

  dropdownMenuStyle.value = { top: `${top}px`, left: `${left}px` };
};

// 防抖函数
const debounce = (fn: Function, delay: number) => {
  let timer: number;
  return (...args: any[]) => {
    clearTimeout(timer);
    timer = setTimeout(() => fn(...args), delay);
  };
};

// 防抖后的调整函数
const debouncedHandleResizeOrScroll = debounce(() => {
  if (isOpen.value) calculateDropdownPosition();
}, 100);

// 处理窗口大小变化或滚动
const handleResizeOrScroll = () => {
  debouncedHandleResizeOrScroll();
};

// 处理点击外部关闭菜单
const handleClickOutside = (event: MouseEvent) => {
  if (!isOpen.value) return;

  const target = event.target as Node;
  const isClickInside = dropdownContainer.value?.contains(target)
    || dropdownMenu.value?.contains(target);

  if (!isClickInside) {
    handleClose();

  }
};

// 监听 isOpen 变化
watch(isOpen, (newValue) => {
  if (newValue && props.dynamicPosition) {
    nextTick(calculateDropdownPosition);
  }
});

// 监听窗口大小和滚动
onMounted(() => {
  document.addEventListener('click', handleClickOutside);
  window.addEventListener('resize', debouncedHandleResizeOrScroll);
  window.addEventListener('scroll', debouncedHandleResizeOrScroll, true);
});

onBeforeUnmount(() => {
  document.removeEventListener('click', handleClickOutside);
  window.removeEventListener('resize', debouncedHandleResizeOrScroll);
  window.removeEventListener('scroll', debouncedHandleResizeOrScroll, true);
});
</script>

<style scoped>
.custom-dropdown {
  position: relative;
  display: inline-block;
}

.dropdown-trigger {
  cursor: pointer;
  width: 100%;
  height: 100%;
  display: flex;
  border-radius: 4px;
  position: relative;
  transition: border-color 0.2s;
}

.dropdown-trigger.trigger-active {
  background-color: rgba(195, 195, 195, 0.16);
}

.dropdown-trigger.highlight-top::before,
.dropdown-trigger.highlight-bottom::before {
  content: '';
  position: absolute;
  left: 0;
  right: 0;
  height: 4px;
  background-color: #5ccafa;
  z-index: 1;
}

.dropdown-trigger.highlight-top::before {
  top: -2px;
}

.dropdown-trigger.highlight-bottom::before {
  bottom: -2px;
}

.default-trigger {
  padding: 8px 16px;
  font-size: 14px;
  color: #333;
  background: #fff;
  border: none;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
}

.default-trigger:hover {
  border-color: #409eff;
}

.arrow {
  width: 0;
  height: 0;
  border-left: 5px solid transparent;
  border-right: 5px solid transparent;
  border-top: 5px solid #333;
  transition: transform 0.2s;
}

.arrow-up {
  transform: rotate(180deg);
}

.dropdown-menu {
  position: fixed;
  z-index: 4;
  background: #fff;
  border: 1px solid #dcdfe6;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  height: auto;
}

.slide-fade-enter-active,
.slide-fade-leave-active {
  transition:
    opacity 0.2s,
    transform 0.2s;
}

.slide-fade-enter-from[data-position='above'],
.slide-fade-leave-to[data-position='above'] {
  opacity: 0;
  transform: translateY(10px);
}

.slide-fade-enter-from[data-position='below'],
.slide-fade-leave-to[data-position='below'] {
  opacity: 0;
  transform: translateY(-10px);
}

.text-container {
  padding: 16px 12px;
  width: 100%;
  height: 100%;
  box-sizing: border-box;
}

.dropdown-trigger:hover {
  background-color: rgba(195, 195, 195, 0.16);
}
</style>
