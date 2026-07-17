import axios from "axios";
export const api = axios.create({ baseURL: "/api", timeout: 15000 });
api.interceptors.request.use((c) => {
  const t = localStorage.getItem("accessToken");
  if (t) c.headers.Authorization = `Bearer ${t}`;
  return c;
});
api.interceptors.response.use(
  (r) => r.data.data,
  (e) => {
    if (e.response?.status === 401) {
      localStorage.removeItem("accessToken");
      if (location.pathname !== "/login") location.href = "/login";
    }
    return Promise.reject(e);
  },
);
