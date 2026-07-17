<script setup lang="ts">
import { useRoute } from "vue-router";
import { useAuthStore } from "./stores/auth";
const route = useRoute();
const auth = useAuthStore();
</script>
<template>
  <router-view v-if="route.path === '/login'" /><el-container
    v-else
    class="shell"
    ><el-aside width="220px"
      ><div class="brand">Token Platform</div>
      <el-menu router :default-active="route.path"
        ><el-menu-item index="/">数据看板</el-menu-item
        ><el-menu-item index="/projects">项目管理</el-menu-item
        ><el-menu-item index="/api-keys">API Key</el-menu-item
        ><el-menu-item index="/models">模型管理</el-menu-item
        ><el-menu-item index="/channels">渠道管理</el-menu-item
        ><el-menu-item index="/logs">调用日志</el-menu-item
        ><el-menu-item index="/usage">用量报表</el-menu-item></el-menu
      ></el-aside
    ><el-container
      ><el-header
        ><span>大模型 Token 聚合平台</span
        ><el-button text @click="auth.logout">退出登录</el-button></el-header
      ><el-main><router-view /></el-main></el-container
  ></el-container>
</template>
