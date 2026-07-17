<script setup lang="ts">
import { onMounted, ref, nextTick } from "vue";
import * as echarts from "echarts";
import { api } from "../api";
const summary = ref<any>({
  todayRequests: 0,
  todayTokens: 0,
  todayCost: 0,
  successRate: 0,
  averageLatencyMs: 0,
  averageFirstTokenLatencyMs: 0,
  activeProjects: 0,
  activeApiKeys: 0,
});
const trend = ref<any[]>([]);
const chart = ref<HTMLElement>();
onMounted(async () => {
  try {
    [summary.value, trend.value] = (await Promise.all([
      api.get("/dashboard/summary"),
      api.get("/dashboard/trend"),
    ])) as any;
  } catch {}
  await nextTick();
  if (chart.value) {
    const c = echarts.init(chart.value);
    c.setOption({
      tooltip: { trigger: "axis" },
      legend: { data: ["请求", "Token", "费用"] },
      xAxis: { type: "category", data: trend.value.map((x) => x.date) },
      yAxis: [{ type: "value" }, { type: "value" }],
      series: [
        {
          name: "请求",
          type: "line",
          smooth: true,
          data: trend.value.map((x) => x.requests),
        },
        {
          name: "Token",
          type: "line",
          smooth: true,
          data: trend.value.map((x) => x.tokens),
        },
        {
          name: "费用",
          type: "bar",
          yAxisIndex: 1,
          data: trend.value.map((x) => x.cost),
        },
      ],
    });
  }
});
</script>
<template>
  <h2 class="page-title">数据看板</h2>
  <el-row :gutter="16"
    ><el-col
      v-for="m in [
        { k: 'todayRequests', n: '今日请求' },
        { k: 'todayTokens', n: '今日 Token' },
        { k: 'todayCost', n: '今日费用' },
        { k: 'successRate', n: '成功率 %' },
        { k: 'averageLatencyMs', n: '平均响应 ms' },
        { k: 'averageFirstTokenLatencyMs', n: '首 Token ms' },
      ]"
      :key="m.k"
      :span="4"
      ><div class="metric">
        <span>{{ m.n }}</span
        ><strong>{{ summary[m.k] ?? 0 }}</strong>
      </div></el-col
    ></el-row
  >
  <h3>近 7 天趋势</h3>
  <div ref="chart" class="chart" />
  <el-empty v-if="!trend.length" description="暂无调用数据" />
</template>
