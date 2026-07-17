<script setup lang="ts">
import { onMounted, ref } from "vue";
import { api } from "../api";
const mode = ref("daily");
const rows = ref<any[]>([]);
async function load() {
  rows.value = await api.get(`/usage/${mode.value}`);
}
function csv() {
  if (!rows.value.length) return;
  const keys = Object.keys(rows.value[0]);
  const esc = (v: any) => `"${String(v ?? "").replaceAll('"', '""')}"`;
  const text = [
    keys.join(","),
    ...rows.value.map((r) => keys.map((k) => esc(r[k])).join(",")),
  ].join("\n");
  const a = document.createElement("a");
  a.href = URL.createObjectURL(
    new Blob(["\ufeff" + text], { type: "text/csv" }),
  );
  a.download = `usage-${mode.value}.csv`;
  a.click();
  URL.revokeObjectURL(a.href);
}
onMounted(load);
</script>
<template>
  <h2 class="page-title">用量报表</h2>
  <div class="toolbar">
    <el-radio-group v-model="mode" @change="load"
      ><el-radio-button value="daily">按天</el-radio-button
      ><el-radio-button value="monthly">按月</el-radio-button></el-radio-group
    ><el-button @click="load">刷新</el-button
    ><el-button type="primary" @click="csv">导出 CSV</el-button>
  </div>
  <el-table :data="rows" stripe
    ><el-table-column
      v-for="k in rows[0] ? Object.keys(rows[0]) : []"
      :key="k"
      :prop="k"
      :label="k" /><template #empty
      ><el-empty description="暂无用量数据" /></template
  ></el-table>
</template>
