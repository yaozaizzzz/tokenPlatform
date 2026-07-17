<script setup lang="ts">
import { reactive, ref } from "vue";
import { useRouter } from "vue-router";
import { ElMessage } from "element-plus";
import { useAuthStore } from "../stores/auth";
const form = reactive({ username: "admin", password: "admin123456" });
const loading = ref(false);
const router = useRouter();
async function submit() {
  loading.value = true;
  try {
    await useAuthStore().login(form.username, form.password);
    router.push("/");
  } catch (e) {
    ElMessage.error("用户名或密码错误");
  } finally {
    loading.value = false;
  }
}
</script>
<template>
  <div class="login">
    <div class="login-card">
      <h1>Token Platform</h1>
      <p>统一模型访问、配额与用量管理</p>
      <el-form @submit.prevent="submit"
        ><el-form-item
          ><el-input
            v-model="form.username"
            size="large"
            placeholder="用户名" /></el-form-item
        ><el-form-item
          ><el-input
            v-model="form.password"
            type="password"
            show-password
            size="large"
            placeholder="密码"
            @keyup.enter="submit" /></el-form-item
        ><el-button
          type="primary"
          size="large"
          :loading="loading"
          style="width: 100%"
          @click="submit"
          >登录</el-button
        ></el-form
      >
    </div>
  </div>
</template>
