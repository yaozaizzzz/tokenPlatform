<script setup lang="ts">
import { computed, onMounted, reactive, ref, watch } from "vue";
import { api } from "../api";
import { ElMessage, ElMessageBox } from "element-plus";
const props = defineProps<{ kind: string }>();
const rows = ref<any[]>([]);
const total = ref(0);
const page = ref(1);
const keyword = ref("");
const dialog = ref(false);
const secret = ref("");
const editing = ref<number>();
const form = reactive<any>({});
const title = computed(
  () =>
    ({
      projects: "项目管理",
      "api-keys": "API Key 管理",
      models: "模型管理",
      channels: "渠道管理",
    })[props.kind] || props.kind,
);
const defaults: any = {
  projects: {
    projectCode: "",
    projectName: "",
    description: "",
    ownerUserId: 1,
    monthlyTokenLimit: 0,
    monthlyCostLimit: 0,
    currency: "CNY",
  },
  "api-keys": {
    keyName: "",
    projectId: 1,
    monthlyTokenLimit: 0,
    monthlyCostLimit: 0,
    rpmLimit: 60,
    concurrencyLimit: 10,
    expiresAt: null,
  },
  models: {
    modelCode: "",
    displayName: "",
    provider: "MOCK",
    modelType: "CHAT",
    contextWindow: 32768,
    maxOutputTokens: 4096,
    inputPricePerMillion: 0,
    outputPricePerMillion: 0,
    currency: "CNY",
  },
  channels: {
    modelId: 1,
    channelCode: "",
    channelName: "",
    providerModelName: "",
    baseUrl: "",
    apiKey: "",
    priority: 100,
    weight: 100,
    maxConcurrency: 10,
    timeoutSeconds: 300,
    retryCount: 2,
  },
};
async function load() {
  const d: any = await api.get(`/${props.kind}`, {
    params: { page: page.value - 1, size: 20, keyword: keyword.value },
  });
  rows.value = d.content || d;
  total.value = d.totalElements || rows.value.length;
}
function open(row?: any) {
  Object.keys(form).forEach((k) => delete form[k]);
  Object.assign(form, defaults[props.kind], row || {});
  editing.value = row?.id;
  dialog.value = true;
}
async function save() {
  try {
    const data: any = editing.value
      ? await api.put(`/${props.kind}/${editing.value}`, form)
      : await api.post(`/${props.kind}`, form);
    dialog.value = false;
    if (data?.apiKey) secret.value = data.apiKey;
    ElMessage.success("保存成功");
    load();
  } catch (e: any) {
    ElMessage.error(e.response?.data?.message || "保存失败");
  }
}
async function toggle(row: any) {
  await api.put(
    `/${props.kind}/${row.id}/status`,
    props.kind === "projects" || props.kind === "api-keys"
      ? { status: row.status === "ENABLED" ? "DISABLED" : "ENABLED" }
      : { enabled: !(row.enabled ?? true) },
  );
  load();
}
async function rotate(row: any) {
  await ElMessageBox.confirm("旧密钥将立即失效，确认轮换？");
  const d: any = await api.post(`/api-keys/${row.id}/rotate`);
  secret.value = d.apiKey;
  load();
}
async function health(row: any) {
  await api.post(`/channels/${row.id}/health-check`);
  ElMessage.success("健康检查完成");
  load();
}
function copy() {
  navigator.clipboard.writeText(secret.value);
  ElMessage.success("已复制");
}
watch(
  () => props.kind,
  () => {
    page.value = 1;
    load();
  },
);
onMounted(load);
</script>
<template>
  <h2 class="page-title">{{ title }}</h2>
  <div class="toolbar">
    <el-input
      v-model="keyword"
      clearable
      placeholder="关键字"
      style="width: 260px"
      @keyup.enter="load"
    /><el-button @click="load">查询</el-button
    ><el-button type="primary" @click="open()">新建</el-button>
  </div>
  <el-table :data="rows" stripe
    ><el-table-column prop="id" label="ID" width="70" /><el-table-column
      v-if="kind === 'projects'"
      prop="projectCode"
      label="项目编码" /><el-table-column
      v-if="kind === 'projects'"
      prop="projectName"
      label="项目名称" /><el-table-column
      v-if="kind === 'api-keys'"
      prop="keyName"
      label="名称" /><el-table-column
      v-if="kind === 'api-keys'"
      prop="keyPrefix"
      label="Key 前缀" /><el-table-column
      v-if="kind === 'models'"
      prop="modelCode"
      label="模型编码" /><el-table-column
      v-if="kind === 'models'"
      prop="displayName"
      label="显示名称" /><el-table-column
      v-if="kind === 'channels'"
      prop="channelName"
      label="渠道" /><el-table-column
      v-if="kind === 'channels'"
      prop="providerModelName"
      label="供应商模型" /><el-table-column
      prop="status"
      label="状态" /><el-table-column
      v-if="kind === 'channels'"
      prop="healthStatus"
      label="健康状态" /><el-table-column label="操作" width="260"
      ><template #default="{ row }"
        ><el-button link type="primary" @click="open(row)">编辑</el-button
        ><el-button link @click="toggle(row)">启用/禁用</el-button
        ><el-button
          v-if="kind === 'api-keys'"
          link
          type="warning"
          @click="rotate(row)"
          >轮换</el-button
        ><el-button v-if="kind === 'channels'" link @click="health(row)"
          >健康检查</el-button
        ></template
      ></el-table-column
    ><template #empty><el-empty description="暂无数据" /></template></el-table
  ><el-pagination
    v-model:current-page="page"
    :total="total"
    :page-size="20"
    layout="total, prev, pager, next"
    @change="load"
  /><el-dialog v-model="dialog" :title="editing ? '编辑' : '新建'" width="620"
    ><el-form label-width="150px"
      ><template v-for="(v, k) in form" :key="k"
        ><el-form-item
          v-if="
            ![
              'id',
              'createdAt',
              'updatedAt',
              'status',
              'enabled',
              'lastUsedAt',
              'keyPrefix',
              'healthStatus',
              'configured',
              'maskedApiKey',
              'apiKeyCiphertext',
            ].includes(String(k))
          "
          :label="String(k)"
          ><el-input-number
            v-if="typeof v === 'number'"
            v-model="form[k]"
            :min="0"
            style="width: 100%" /><el-input
            v-else
            v-model="form[k]"
            :type="
              String(k) === 'apiKey' ? 'password' : 'text'
            " /></el-form-item></template></el-form
    ><template #footer
      ><el-button @click="dialog = false">取消</el-button
      ><el-button type="primary" @click="save">保存</el-button></template
    ></el-dialog
  ><el-dialog
    :model-value="!!secret"
    title="请立即保存 API Key"
    width="560"
    :close-on-click-modal="false"
    @closed="secret = ''"
    @close="secret = ''"
    ><el-alert
      type="warning"
      :closable="false"
      title="该密钥只显示一次，关闭后无法再次查看"
    /><el-input :model-value="secret" readonly style="margin-top: 16px"
      ><template #append
        ><el-button @click="copy">复制</el-button></template
      ></el-input
    ></el-dialog
  >
</template>
