<template>
  <div class="warehouse-create-page-header p-b-30">
    <div class="header-row">
      <h1 class="font-32 font-bold m-b-5">{{ header }}</h1>
      <div class="header-buttons">
        <!-- 根据 currentStep 动态显示按钮 -->
        <span
          class="button-white"
          :style="{ padding: '12px 16px' }"
          @click="handleButtonClick"
        >
          {{ currentStep === 1 ? '取消' : '返回' }}
        </span>
        <span
          class="button-blue"
          :style="{ padding: '12px 56px' }"
          @click="nextStep"
        >
          {{ currentStep === props.steps.length ? '保存' : '下一步' }}
        </span>
      </div>
    </div>
    <div class="step-tab">
      <div
        v-for="(step, index) in steps"
        :key="index"
        class="step"
        :class="{
              active: currentStep === index + 1,
              clickable: currentStep >= index + 1,
              completed: currentStep > index + 1
            }"
        @click="goToStep(index + 1)"
      >
        <div class="step-circle">{{ index + 1 }}</div>
        <div class="step-label">{{ step.label }}</div>
      </div>
    </div>
  </div>

  <div class="content">
    <slot :step="steps[currentStep - 1]" ></slot>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import router from "@/router";

defineOptions({ name: "OzonStepWizard" });

const props = defineProps({
  header: {
    type: String,
    default: '新仓库创建',
  },
  steps: {
    type: Array as PropType<
      {
        label: string;
        nextStep: () => boolean;
        content: string;
      }[]
    >,
  },
  saveCallback: {
    type: Function as PropType<() => void>,
    default: () => {},
  },
  cancelCallback: {
    type: Function as PropType<() => void>,
    default: () => {},
  },
});

const currentStep = ref(1);

const nextStep = async () => {
  const step = props.steps[currentStep.value - 1];

  if (step && await step.nextStep()) {
    if (currentStep.value < props.steps.length) {
      currentStep.value += 1;
    } else {
      await save();
    }
  }
};

const cancel = () => {
  router.push('/ozonLogistics/warehouse');
};

const goBack = () => {
  if (currentStep.value > 1) {
    currentStep.value -= 1;
  }
};

const handleButtonClick = () => {
  if (currentStep.value === 1) {
    cancel();
  } else {
    goBack();
  }
};

const goToStep = (stepNumber: number) => {
  if (stepNumber <= currentStep.value) {
    currentStep.value = stepNumber;
  }
};

const save =async () => {
  if (props.saveCallback) {
    await props.saveCallback();
  }
};
</script>

<style scoped>
@import url('@/views/Ozon/ozon.scss');

.warehouse-create-page-header {
  display: flex;
  flex-direction: column;
  user-select: none;
}

.header-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-buttons {
  display: flex;
  gap: 8px;
}

.step-tab {
  display: flex;
  align-items: center;
  margin-top: 16px;
  gap: 24px;
  justify-content: flex-start;
}

.step {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: default;
}

.step.clickable {
  cursor: pointer;
}

.step-circle {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background-color: #e0e0e0;
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 16px;
  color: #ffffff;
}

.step.completed .step-circle {
  background-color: #d6f4ff;
  color: #449ae4;
}

.step-label {
  font-size: 15px;
  color: #333333;
}

.step.active .step-circle {
  background-color: #007bff;
}

.step.active .step-label {
  color: #060607;
}

.step.completed .step-circle {
  background-color: #d6f4ff;
  color: #449ae4;
}

.step.completed:hover .step-circle {
  background-color: #007bff;
  color: #ffffff;
}

.step.completed .step-label {
  color: #333333;
}

.step.completed:hover .step-label {
  color: #007bff;
}
</style>
