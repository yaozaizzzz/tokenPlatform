import { defineStore } from "pinia";
import { ref } from "vue";
import { api } from "../api";
export const useAuthStore = defineStore("auth", () => {
  const token = ref(localStorage.getItem("accessToken") || "");
  async function login(username: string, password: string) {
    const data: any = await api.post("/auth/login", { username, password });
    token.value = data.accessToken;
    localStorage.setItem("accessToken", data.accessToken);
    localStorage.setItem("refreshToken", data.refreshToken);
  }
  function logout() {
    token.value = "";
    localStorage.clear();
    location.href = "/login";
  }
  return { token, login, logout };
});
