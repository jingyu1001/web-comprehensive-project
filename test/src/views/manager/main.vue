<template>
  <div class="manager-main">
    <h2>你好：{{ loginName }}</h2>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'

const loginName = ref('')

onMounted(() => {
  loginName.value = window.sessionStorage.getItem('userName') || ''
})
</script>

<style scoped>
.manager-main {
  padding-top: 60px;
}

.manager-main h2 {
  margin: 0;
  color: #303133;
  font-size: 22px;
  font-weight: 400;
  text-align: center;
}
</style>
