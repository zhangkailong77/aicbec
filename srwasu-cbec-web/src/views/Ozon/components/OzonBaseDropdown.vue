<template>
  <div
    class="dropdown-container"
    ref="dropdownContainer"
    @mouseenter="handleMouseEnter"
    @mouseleave="handleMouseLeave"
  >
    <div
      class="dropdown-trigger"
      ref="dropdownTrigger"
      @click="handleClick"
    >
      <slot name="trigger">
        <button class="default-trigger">
          {{ triggerText }}
          <span class="arrow" :class="{ 'arrow-up': isOpen, 'arrow-down': !isOpen }"></span>
        </button>
      </slot>
    </div>

    <Teleport to="body">
      <transition
        name="slide-fade"
        @after-enter="handleAfterEnter"
      >
        <div
          v-if="isOpen"
          ref="dropdownMenu"
          class="dropdown-menu"
          :style="{ ...dropdownMenuStyle, maxHeight: `${maxHeight}px` }"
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

const emit = defineEmits(['close', 'update:isOpen']);
defineOptions({ name: 'OzonBaseDropdown' });

const props = defineProps({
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
  dynamicPosition: {
    type: Boolean,
    default: true,
  },
  isOpen: {
    type: Boolean,
    default: false,
  },
  triggerText:{
    type: String,
    default: '按钮',
  },
  hoverDelay: {
    type: Number,
    default: 200,
  },
  isClickCloseMenu:{
    type: Boolean,
    default: true,
  }
});

const isOpen = ref(props.isOpen);
const isMenuAbove = ref(false);
const dropdownMenuStyle = ref({
  top: '0',
  left: '0',
});

const dropdownContainer = ref<HTMLElement | null>(null);
const dropdownTrigger = ref<HTMLElement | null>(null);
const dropdownMenu = ref<HTMLElement | null>(null);

const hoverCloseTimer = ref<number | null>(null);
const hoverOpenTimer = ref<number | null>(null);

watch(() => props.isOpen, (newValue) => {
  isOpen.value = newValue;
});

const handleClick = () => {
  if (props.triggerType === 'click') {
    toggleDropdown();
  } else {
    updateIsOpen(false);
    emit('close');
  }
};

const handleMouseEnter = () => {
  if (props.triggerType === 'hover') {
    clearTimeout(hoverOpenTimer.value!);
    hoverOpenTimer.value = setTimeout(() => {
      if (!isOpen.value) {
        toggleDropdown();
      }
    }, props.hoverDelay);
  }
  clearHoverCloseTimer();
};

const handleMouseLeave = () => {
  if (props.triggerType === 'hover') {
    clearTimeout(hoverOpenTimer.value!);
    startHoverCloseTimer();
  }
};

const handleMenuMouseEnter = () => {
  clearHoverCloseTimer();
};

const handleMenuMouseLeave = () => {
  if (props.triggerType === 'hover') {
    startHoverCloseTimer();
  }
};

const updateIsOpen = (value: boolean) => {
  isOpen.value = value;
  emit('update:isOpen', value);
};

const toggleDropdown = () => {
  const newValue = !isOpen.value;
  updateIsOpen(newValue);
  if (!newValue) emit('close');
};

const handleAfterEnter = () => {
  if (props.dynamicPosition) {
    calculateDropdownPosition();
  }
};

const calculateDropdownPosition = () => {
  if (!dropdownTrigger.value || !dropdownMenu.value) return;

  const buttonRect = dropdownTrigger.value.getBoundingClientRect();
  const menuHeight = dropdownMenu.value.offsetHeight;
  const scrollY = window.scrollY;
  const viewportHeight = window.innerHeight;

  // 垂直定位
  const spaceBelow = viewportHeight - buttonRect.bottom;
  const spaceAbove = buttonRect.top;
  let top = buttonRect.bottom + scrollY + props.offsetY;
  isMenuAbove.value = false;

  if (props.dynamicPosition && spaceBelow < menuHeight && spaceAbove > spaceBelow) {
    top = buttonRect.top + scrollY - menuHeight - props.offsetY;
    isMenuAbove.value = true;
  }

  // 水平定位
  let left = buttonRect.left + window.scrollX;
  if (props.alignment === 'right') {
    left = buttonRect.right + window.scrollX - dropdownMenu.value.offsetWidth;
  }

  // 边界保护
  const viewportWidth = window.innerWidth;
  const rightBoundary = viewportWidth - dropdownMenu.value.offsetWidth - 8;
  left = Math.min(Math.max(left, 8), rightBoundary);

  dropdownMenuStyle.value = {
    top: `${top}px`,
    left: `${left}px`
  };
};

const clearHoverCloseTimer = () => {
  if (hoverCloseTimer.value) {
    clearTimeout(hoverCloseTimer.value);
    hoverCloseTimer.value = null;
  }
};

const startHoverCloseTimer = () => {
  clearHoverCloseTimer();
  hoverCloseTimer.value = window.setTimeout(() => {
    const triggerHovered = dropdownTrigger.value?.matches(':hover') ?? false;
    const menuHovered = dropdownMenu.value?.matches(':hover') ?? false;
    if (!triggerHovered && !menuHovered) {
      updateIsOpen(false);
    }
  }, props.hoverDelay);
};

const debounce = (fn: Function, delay: number) => {
  let timer: number;
  return (...args: any[]) => {
    clearTimeout(timer);
    timer = setTimeout(() => fn(...args), delay);
  };
};

const handleResizeOrScroll = debounce(() => {
  if (isOpen.value && props.dynamicPosition) calculateDropdownPosition();
}, 100);

const handleClickOutside = (event: MouseEvent) => {
  if (!isOpen.value) return;

  const isClickOutsideTrigger = !dropdownContainer.value?.contains(event.target as Node);
  const isClickOutsideMenu = !dropdownMenu.value?.contains(event.target as Node);

  if (props.isClickCloseMenu) {
    if (isClickOutsideTrigger) {
      updateIsOpen(false);
      emit('close');
    }
  } else {
    if (isClickOutsideTrigger && isClickOutsideMenu) {
      updateIsOpen(false);
      emit('close');
    }
  }
};
watch(isOpen, (newValue) => {
  if (newValue && props.dynamicPosition) {
    nextTick(calculateDropdownPosition);
  }
});

onMounted(() => {
  document.addEventListener('click', handleClickOutside);
  window.addEventListener('resize', handleResizeOrScroll);
  window.addEventListener('scroll', handleResizeOrScroll, true);
});

onBeforeUnmount(() => {
  document.removeEventListener('click', handleClickOutside);
  window.removeEventListener('resize', handleResizeOrScroll);
  window.removeEventListener('scroll', handleResizeOrScroll, true);
  clearHoverCloseTimer();
  clearTimeout(hoverOpenTimer.value!);
});
</script>

<style scoped>
.dropdown-container {
  position: relative;
  display: inline-block;
  height: 100%;
  width: 100%;
}

.dropdown-trigger {
  cursor: pointer;
  height: 100%;
  width: 100%;
}

.dropdown-menu {
  position: fixed;
  z-index: 9999;
  background: white;
  border-radius: 16px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  width: fit-content;
  height: fit-content;
}

.default-trigger {
  background: transparent;
  border: transparent;
  cursor: pointer;
}

/* 添加动画效果 */
.slide-fade-enter-active,
.slide-fade-leave-active {
  transition: opacity 0.3s ease, transform 0.3s ease;
}

.slide-fade-enter-from,
.slide-fade-leave-to {
  opacity: 0;
  transform: translateY(-10px);
}
</style>
