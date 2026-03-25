<template>
  <el-form
    v-show="getShow"
    ref="formLogin"
    :model="loginData.loginForm"
    :rules="LoginRules"
    class="login-form"
    :hide-required-asterisk="true"
    label-position="top"
    label-width="120px"
    size="large"
  >
    <header class="check-header">
      <span class="check-link" @click="handlerCheckout">
        {{ accountTypeCom("text") }}</span
      >
    </header>
    <section class="form-box">
      <div class="flex-center">
        <img
          width="320px"
          height="320px"
          src="https://lf16-scmcdn.oecstatic.com/obj/goofy-sg/i18n/ecom/TTS/normal/account/static/media/my_login_icon.0825ff4e.svg"
        />
      </div>
      <div class="form-right">
        <el-row style="margin-right: -10px; margin-left: -10px">
          <el-col :span="24" style="padding-right: 10px; padding-left: 10px">
            <el-form-item>
              <LoginFormTitle style="width: 100%" />
            </el-form-item>
          </el-col>

          <el-col :span="24" style="padding-right: 10px; padding-left: 10px">
            <el-form-item prop="username">
              <template #label>
                {{ accountTypeCom("account") }}
              </template>
              <el-input
                v-model="loginData.loginForm.username"
                :placeholder="t('login.usernamePlaceholder')"
                :prefix-icon="iconAvatar"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24" style="padding-right: 10px; padding-left: 10px">
            <el-form-item prop="password">
              <template #label>
                <section class="password-box">
                  <span>{{ accountTypeCom("password") }}</span>
                  <span class="password-right">Forgot the password?</span>
                </section>
              </template>
              <el-input
                v-model="loginData.loginForm.password"
                :placeholder="t('login.passwordPlaceholder')"
                :prefix-icon="iconLock"
                show-password
                type="password"
                @keyup.enter="getCode()"
              />
            </el-form-item>
          </el-col>

          <el-col
            :span="24"
            style="padding-right: 10px; padding-left: 10px; margin-top: 20px"
          >
            <el-form-item>
              <XButton
                color="#009995"
                :loading="loginLoading"
                title="Log In"
                class="w-[100%]"
                type="primary"
                @click="getCode()"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24" style="padding-right: 10px; padding-left: 10px">
            <el-divider>
              <span style="font-size: 14px; color: rgb(0 0 0 / 55%)">or</span>
            </el-divider>
          </el-col>
          <el-col
            :span="24"
            style="padding-right: 10px; padding-left: 10px; margin-top: 20px"
          >
            <el-form-item>
              <el-button
                color="rgba(0,0,0,.05)"
                :loading="loginLoading"
                class="w-[100%]"
                type="primary"
                @click="checkOut"
              >
                <img
                  src="data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMTYiIGhlaWdodD0iMTYiIHZpZXdCb3g9IjAgMCAxNiAxNiIgZmlsbD0ibm9uZSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj4KPHBhdGggZD0iTTE2IDBIMFYxNkgxNlYwWiIvPgo8cGF0aCBkPSJNNi43NTMxMyA2Ljk3MTlWNi40Nzc4NUM2LjU4NzA2IDYuNDU1NTggNi40MTg5NyA2LjQ0MTQxIDYuMjQ4ODUgNi40NDE0MUM0LjE4MTA3IDYuNDQxNDEgMi41MDAxMiA4LjEyNCAyLjUwMDEyIDEwLjE4OTNDMi41MDAxMiAxMS40NTY4IDMuMTM0MDIgMTIuNTgwNSA0LjEwMDA2IDEzLjI1ODhDMy40NzYyOSAxMi41ODg2IDMuMTA1NjcgMTEuNjkxNyAzLjEwNTY3IDEwLjcwNTZDMy4xMDM2NCA4LjY2ODY2IDQuNzI1ODYgNy4wMjA0OSA2Ljc1MzEzIDYuOTcxOVoiIGZpbGw9IiMyNUY0RUUiLz4KPHBhdGggZD0iTTYuODQyMDggMTIuNDMwOEM3Ljc2MzU2IDEyLjQzMDggOC41MjkxIDExLjY4NTcgOC41NjM1MyAxMC43NzA1TDguNTY1NTYgMi42MjA3NUwxMC4wNDQgMi42MDg2QzEwLjAxMzYgMi40NDA1NSA5Ljk5NTM4IDIuMjY4NDQgOS45OTUzOCAyLjA5MjI5SDcuOTYwMDFMNy45NTU5NiAxMC4yNTQyQzcuOTIxNTMgMTEuMTY3MyA3LjE3MDE2IDExLjkwMjMgNi4yNDY2NSAxMS45MDIzQzUuOTU5MDcgMTEuOTAyMyA1LjY4OTcxIDExLjgzMTUgNS40NTI3NiAxMS43MDU5QzUuNzY0NjUgMTIuMTM3MiA2LjI3MDk2IDEyLjQzMDggNi44NDIwOCAxMi40MzA4WiIgZmlsbD0iIzI1RjRFRSIvPgo8cGF0aCBkPSJNMTIuODMxIDUuMzkyMTlWNC45MjQ0N0MxMi4yNjE5IDQuOTI0NDcgMTEuNzMxMiA0Ljc1NDM5IDExLjI4NzcgNC40NjQ4NEMxMS42ODQ3IDQuOTIwNDIgMTIuMjIxNCA1LjI2MjYxIDEyLjgzMSA1LjM5MjE5WiIgZmlsbD0iIzI1RjRFRSIvPgo8cGF0aCBkPSJNMTEuMjg3NyA0LjQ2NzE0QzEwLjg1NDMgMy45NjkwNSAxMC41OTExIDMuMzE5MSAxMC41OTExIDIuNjA4NEgxMC4wNDYzQzEwLjE5MDEgMy4zODU5MSAxMC42NDk4IDQuMDUwMDQgMTEuMjg3NyA0LjQ2NzE0WiIgZmlsbD0iI0ZFMkM1NSIvPgo8cGF0aCBkPSJNNi4yNDY5MiA4LjQ3ODM3QzUuMzAzMTYgOC40NzgzNyA0LjUzMzU3IDkuMjQ1NzYgNC41MzM1NyAxMC4xOTEzQzQuNTMzNTcgMTAuODQ5NCA0LjkwNjIxIDExLjQyMDQgNS40NTEgMTEuNzA1OUM1LjI0ODQ4IDExLjQyNDQgNS4xMjY5NyAxMS4wODAyIDUuMTI2OTcgMTAuNzA3N0M1LjEyNjk3IDkuNzY0MSA1Ljg5NDUzIDguOTk0NjkgNi44NDAzMiA4Ljk5NDY5QzcuMDE2NTIgOC45OTQ2OSA3LjE4NjY0IDkuMDIzMDQgNy4zNDY2MyA5LjA3MzY2VjYuOTk0MjFDNy4xODA1NiA2Ljk3MTk0IDcuMDEyNDcgNi45NTc3NiA2Ljg0MDMyIDYuOTU3NzZDNi44MDk5NCA2Ljk1Nzc2IDYuNzgxNTkgNi45NTk3OSA2Ljc1MTIxIDYuOTU5NzlWOC41NTczNEM2LjU5MzI0IDguNTA2NzIgNi40MjUxNSA4LjQ3ODM3IDYuMjQ2OTIgOC40NzgzN1oiIGZpbGw9IiNGRTJDNTUiLz4KPHBhdGggZD0iTTEyLjgzMDggNS4zODA2MlY2Ljk2Mzk5QzExLjc3MzYgNi45NjM5OSAxMC43OTU0IDYuNjI1ODUgOS45OTc0OCA2LjA1Mjg0VjEwLjE5MTVDOS45OTc0OCAxMi4yNTg4IDguMzE0NTEgMTMuOTM5NCA2LjI0ODc2IDEzLjkzOTRDNS40NDg3OSAxMy45Mzk0IDQuNzA5NTcgMTMuNjg4MyA0LjA5OTk4IDEzLjI1OUM0Ljc4NDUxIDEzLjk5NCA1Ljc2MDY3IDE0LjQ1NTcgNi44NDIxNSAxNC40NTU3QzguOTA5OTMgMTQuNDU1NyAxMC41OTA5IDEyLjc3MzEgMTAuNTkwOSAxMC43MDc4VjYuNTY5MTZDMTEuMzkwOCA3LjE0MjE3IDEyLjM2OSA3LjQ4MDMxIDEzLjQyNDIgNy40ODAzMVY1LjQ0MzM4QzEzLjIyMTcgNS40NDMzOCAxMy4wMjMyIDUuNDIxMTEgMTIuODMwOCA1LjM4MDYyWiIgZmlsbD0iI0ZFMkM1NSIvPgo8cGF0aCBkPSJNOS45OTc0NCAxMC4xODkyVjYuMDUwNTlDMTAuNzk3NCA2LjYyMzYgMTEuNzc1NiA2Ljk2MTc0IDEyLjgzMDggNi45NjE3NFY1LjM3ODM3QzEyLjIyMTIgNS4yNDg3OCAxMS42ODI0IDQuOTIwNzcgMTEuMjg3NSA0LjQ2NTE5QzEwLjY0OTYgNC4wNTAxMSAxMC4xODc4IDMuMzgzOTYgMTAuMDQ0IDIuNjA2NDVIOC41NTM0NEw4LjU1MTQxIDEwLjc3MjRDOC41MTY5OSAxMS42ODU1IDcuNzY1NjIgMTIuNDIwNSA2Ljg0MjExIDEyLjQyMDVDNi4yNzA5OSAxMi40MjA1IDUuNzY0NjggMTIuMTM5MSA1LjQ1NDgyIDExLjcwNzhDNC45MTAwMyAxMS40MjAzIDQuNTM3MzggMTAuODQ5MyA0LjUzNzM4IDEwLjE5MzNDNC41MzczOCA5LjI0OTc0IDUuMzA0OTUgOC40ODAzMyA2LjI1MDc0IDguNDgwMzNDNi40MjY5MyA4LjQ4MDMzIDYuNTk3MDUgOC41MDg2NyA2Ljc1NTAyIDguNTU5MjlWNi45NjE3NEM0LjcyNzc1IDcuMDA4MzEgMy4wOTMzOCA4LjY3MDY1IDMuMDkzMzggMTAuNzA3NkMzLjA5MzM4IDExLjY5MzYgMy40NzYxNiAxMi41OTA2IDQuMDk5OTMgMTMuMjYwOEM0LjcwOTUzIDEzLjY4ODEgNS40NTA3NyAxMy45NDEyIDYuMjQ4NzEgMTMuOTQxMkM4LjMxNDQ2IDEzLjkzOTEgOS45OTc0NCAxMi4yNTY1IDkuOTk3NDQgMTAuMTg5MloiIGZpbGw9ImJsYWNrIi8+Cjwvc3ZnPgo="
                />
                <span style="font-size: 14px; color: rgb(0 0 0 / 92%)"
                  >Log in with TikTok account</span
                >
              </el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </div>
    </section>
  </el-form>
</template>

<script lang="ts" setup>
import { ElLoading } from "element-plus";

import LoginFormTitle from "./LoginFormTitle.vue";
import type { RouteLocationNormalizedLoaded } from "vue-router";

import { useIcon } from "@/hooks/web/useIcon";

import * as authUtil from "@/utils/auth";
import { usePermissionStore } from "@/store/modules/permission";
import * as LoginApi from "@/api/login";
import { LoginStateEnum, useFormValid, useLoginState } from "./useLogin";
import { sellersLogin } from "@/api/tiktok/sellers/index";
import { useTiktokStore } from "@/store/modules/tiktok";
defineOptions({ name: "LoginForm" });
const store = useTiktokStore();
const { t } = useI18n();
const message = useMessage();
const iconHouse = useIcon({ icon: "ep:house" });
const iconAvatar = useIcon({ icon: "ep:avatar" });
const iconLock = useIcon({ icon: "ep:lock" });
const formLogin = ref();
const { validForm } = useFormValid(formLogin);
const { setLoginState, getLoginState } = useLoginState();
const { currentRoute, push } = useRouter();
const permissionStore = usePermissionStore();
const redirect = ref<string>("");
const loginLoading = ref(false);
const verify = ref();
const captchaType = ref("blockPuzzle"); // blockPuzzle 滑块 clickWord 点击文字

const getShow = computed(() => unref(getLoginState) === LoginStateEnum.LOGIN);

const LoginRules = {
  tenantName: [required],
  username: [required],
  password: [required],
};
const accountType = ref("email");

const loginData = reactive({
  isShowPassword: false,
  captchaEnable: import.meta.env.VITE_APP_CAPTCHA_ENABLE,
  tenantEnable: import.meta.env.VITE_APP_TENANT_ENABLE,
  loginForm: {
    tenantName: "芋道源码",
    username: "",
    password: "",
    captchaVerification: "",
    rememberMe: false,
  },
});

const socialList = [
  { icon: "ant-design:wechat-filled", type: 30 },
  { icon: "ant-design:dingtalk-circle-filled", type: 20 },
  { icon: "ant-design:github-filled", type: 0 },
  { icon: "ant-design:alipay-circle-filled", type: 0 },
];
const accountTypeCom = computed(() => {
  return (type) => {
    const arr = [
      {
        type: "email",
        text: "Log in with a phone number",
        account: "Email",
        password: "Password",
      },
      {
        type: "phone",
        text: "Log in with a email",
        account: "Phone number",
        password: "Password",
      },
    ];

    let obj = arr.find((itc) => itc.type == accountType.value);
    return obj[type];
  };
});
// 获取验证码
const getCode = async () => {
  handleLogin();
  // // 情况一，未开启：则直接登录
  // if (loginData.captchaEnable === 'false') {
  //   await handleLogin({})
  // } else {
  //   // 情况二，已开启：则展示验证码；只有完成验证码的情况，才进行登录
  //   // 弹出验证码
  //   verify.value.show()
  // }
};
// 获取租户 ID
const getTenantId = async () => {
  if (loginData.tenantEnable === "true") {
    const res = await LoginApi.getTenantIdByName(loginData.loginForm.tenantName);
    authUtil.setTenantId(res);
  }
};
// 记住我
const getCookie = () => {
  const loginForm = authUtil.getLoginForm();
  if (loginForm) {
    loginData.loginForm = {
      ...loginData.loginForm,
      username: loginForm.username ? loginForm.username : loginData.loginForm.username,
      password: loginForm.password ? loginForm.password : loginData.loginForm.password,
      rememberMe: loginForm.rememberMe ? true : false,
      tenantName: loginForm.tenantName
        ? loginForm.tenantName
        : loginData.loginForm.tenantName,
    };
  }
};
// 根据域名，获得租户信息
const getTenantByWebsite = async () => {
  const website = location.host;
  const res = await LoginApi.getTenantByWebsite(website);
  if (res) {
    loginData.loginForm.tenantName = res.name;
    authUtil.setTenantId(res.id);
  }
};
const loading = ref(); // ElLoading.service 返回的实例
const check = () => {
  const emailRegex = /^\S+@\S+\.\S+$/; // 邮箱正则
  const phoneRegex = /^\+?[1-9]\d{1,14}$/; // 更精准的手机号正则

  const username = loginData.loginForm.username;

  // 判断当前登录方式是手机号还是邮箱
  if (accountType.value === "email") {
    // 邮箱验证
    if (!emailRegex.test(username)) {
      ElMessage.error("请输入有效的邮箱地址");
      return false;
    }
  } else if (accountType.value === "phone") {
    // 手机号验证
    if (!phoneRegex.test(username)) {
      ElMessage.error("请输入有效的手机号");
      return false;
    }
  }

  // 检查密码是否为空
  if (!loginData.loginForm.password) {
    ElMessage.error("密码不能为空");
    return false;
  }

  return true;
};

// 登录
const handleLogin = async () => {
  console.log(loginData.loginForm);
  // return
  loginLoading.value = true;
  try {
    // await getTenantId()
    const data = await validForm();
    if (!data) {
      return;
    }
    const res = check();
    if (!res) {
      return;
    }
    let data1 = await sellersLogin({
      [accountType.value]: loginData.loginForm.username,
      pwd: loginData.loginForm.password,
    });
    store.setUserinfo({ ...data1, accountType: accountType.value });
    if (data1?.shopName) {
      push({ path: "/products/index" });
    } else {
      push({ path: "/storeEntry/stepRun" });
    }
  } finally {
    loginLoading.value = false;
    // loading.value.close()
  }
};
// 切换其他登录方式
const checkOut = () => {};
// 社交登录
const doSocialLogin = async (type: number) => {
  if (type === 0) {
    message.error("此方式未配置");
  } else {
    loginLoading.value = true;
    if (loginData.tenantEnable === "true") {
      // 尝试先通过 tenantName 获取租户
      await getTenantId();
      // 如果获取不到，则需要弹出提示，进行处理
      if (!authUtil.getTenantId()) {
        await message
          .prompt("请输入租户名称", t("common.reminder"))
          .then(async ({ value }) => {
            const res = await LoginApi.getTenantIdByName(value);
            authUtil.setTenantId(res);
          });
      }
    }
    // 计算 redirectUri
    // tricky: type、redirect需要先encode一次，否则钉钉回调会丢失。
    // 配合 Login/SocialLogin.vue#getUrlValue() 使用
    const redirectUri =
      location.origin +
      "/social-login?" +
      encodeURIComponent(`type=${type}&redirect=${redirect.value || "/"}`);

    // 进行跳转
    const res = await LoginApi.socialAuthRedirect(type, encodeURIComponent(redirectUri));
    window.location.href = res;
  }
};
const handlerCheckout = () => {
  accountType.value == "email"
    ? (accountType.value = "phone")
    : (accountType.value = "email");
};
watch(
  () => currentRoute.value,
  (route: RouteLocationNormalizedLoaded) => {
    redirect.value = route?.query?.redirect as string;
  },
  {
    immediate: true,
  }
);
onMounted(() => {
  getCookie();
  getTenantByWebsite();
});
</script>

<style lang="scss" scoped>
:deep(.anticon) {
  &:hover {
    color: var(--el-color-primary) !important;
  }
}

:deep(.el-divider--horizontal) {
  margin: 0;
}

.check-header {
  font-size: 14px;
  color: #009995;
  text-align: right;
  cursor: pointer;
}

.form-box {
  display: flex;

  .password-box {
    display: flex;
    justify-content: space-between;

    .password-right {
      font-size: 12px;
      font-weight: 400;
      color: #333;
      cursor: pointer;
    }
  }
}

.login-code {
  float: right;
  width: 100%;
  height: 38px;

  img {
    width: 100%;
    height: auto;
    max-width: 100px;
    vertical-align: middle;
    cursor: pointer;
  }
}
</style>
