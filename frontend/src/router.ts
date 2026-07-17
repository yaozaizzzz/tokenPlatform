import { createRouter, createWebHistory } from "vue-router";
import Login from "./views/Login.vue";
import Dashboard from "./views/Dashboard.vue";
import ResourcePage from "./views/ResourcePage.vue";
import Logs from "./views/Logs.vue";
import Usage from "./views/Usage.vue";
const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: "/login", component: Login, meta: { public: true } },
    { path: "/", component: Dashboard },
    { path: "/projects", component: ResourcePage, props: { kind: "projects" } },
    { path: "/api-keys", component: ResourcePage, props: { kind: "api-keys" } },
    { path: "/models", component: ResourcePage, props: { kind: "models" } },
    { path: "/channels", component: ResourcePage, props: { kind: "channels" } },
    { path: "/logs", component: Logs },
    { path: "/usage", component: Usage },
  ],
});
router.beforeEach((to) => {
  if (!to.meta.public && !localStorage.getItem("accessToken")) return "/login";
  if (to.path === "/login" && localStorage.getItem("accessToken")) return "/";
});
export default router;
