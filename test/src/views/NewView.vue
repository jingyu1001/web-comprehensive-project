<template>
  <div class="new">
    <h2>姓名：刘月鸣</h2>
    <h2>学号：202406024135</h2>

    <div class="date-picker-container">
      <el-date-picker
        v-model="selectedDate"
        type="date"
        placeholder="请选择日期"
        @change="handleDateChange"
      />
    </div>

    <el-button type="danger" class="next-btn" @click="goNext">返回首页 (Home)</el-button>
  </div>
</template>

<script>
export default {
  name: 'NewView',
  data() {
    return {
      selectedDate: '' 
    }
  },
  methods: {
    handleDateChange(val) {
      console.log('选中的日期:', val)
    },
    goNext() {
      this.$router.push('/')
    }
  }
}
</script>

<style scoped>
.new {
  text-align: center;
  padding: 20px;
}
.date-picker-container {
  margin: 30px 0;
}
.next-btn {
  position: fixed;
  bottom: 30px;
  left: 50%;
  transform: translateX(-50%);
}
</style>