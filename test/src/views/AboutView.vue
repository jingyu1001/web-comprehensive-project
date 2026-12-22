<template>
  <div class="about">
    <h2>学号：202406024135</h2>
    
    <el-button type="success" class="next-btn" @click="goNext">下一个页面 (New)</el-button>
  </div>
</template>

<script>
export default {
  name: 'AboutView',
  methods: {
    goNext() {
      this.$router.push('/new')
    }
  }
}
</script>

<style scoped>
.about {
  text-align: center;
  padding: 20px;
}
.next-btn {
  position: fixed;
  bottom: 30px;
  left: 50%;
  transform: translateX(-50%);
}
</style>