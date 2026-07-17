<script setup lang="ts">
import { onMounted, reactive, ref } from "vue";
import { api } from "../api";
const rows = ref<any[]>([]);
const total = ref(0);
const page = ref(1);
const filter = reactive({ requestId: "", status: "", projectId: "" });
const detail = ref<any>();
async function load() {
  const d: any = await api.get("/request-logs", {
    params: { ...filter, page: page.value - 1, size: 20 },
  });
  rows.value = d.content || [];
  total.value = d.totalElements || 0;
}
async function show(id: string) {
  detail.value = await api.get(`/request-logs/${id}`);
}
onMounted(load);
</script>
<template>
  <h2 class="page-title">调用日志</h2>
  <div class="toolbar">
    <el-input v-model="filter.requestId" placeholder="Request ID" /><el-input
      v-model="filter.projectId"
      placeholder="项目 ID"
    /><el-select v-model="filter.status" clearable placeholder="状态"
      ><el-option
        v-for="x in ['PROCESSING', 'SUCCESS', 'FAILED', 'REJECTED']"
        :key="x"
        :value="x" /></el-select
    ><el-button @click="load">查询</el-button>
  </div>
  <el-table :data="rows" stripe
    ><el-table-column
      prop="createdAt"
      label="请求时间"
      width="190" /><el-table-column
      prop="requestId"
      label="Request ID"
      width="260"
      ><template #default="{ row }"
        ><el-button link @click="show(row.requestId)">{{
          row.requestId
        }}</el-button></template
      ></el-table-column
    ><el-table-column prop="projectId" label="项目" /><el-table-column
      prop="requestedModel"
      label="请求模型" /><el-table-column
      prop="actualModel"
      label="实际模型" /><el-table-column
      prop="promptTokens"
      label="输入 Token" /><el-table-column
      prop="completionTokens"
      label="输出 Token" /><el-table-column
      prop="totalCost"
      label="费用" /><el-table-column
      prop="latencyMs"
      label="耗时 ms" /><el-table-column
      prop="firstTokenLatencyMs"
      label="首 Token ms" /><el-table-column
      prop="status"
      label="状态" /><el-table-column
      prop="httpStatus"
      label="HTTP" /></el-table
  ><el-pagination
    v-model:current-page="page"
    :total="total"
    :page-size="20"
    @change="load"
  /><el-dialog v-model="detail" title="调用详情" width="720"
    ><el-descriptions v-if="detail" :column="2" border
      ><el-descriptions-item
        v-for="(v, k) in detail"
        :key="k"
        :label="String(k)"
        >{{ v ?? "-" }}</el-descriptions-item
      ></el-descriptions
    ></el-dialog
  >
</template>
