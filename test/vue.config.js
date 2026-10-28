const { defineConfig } = require('@vue/cli-service')
module.exports = defineConfig({
  transpileDependencies: true,
  // 后端已改为 8080，Vue CLI 默认也占用 8080，这里把前端开发服务器改到 8081，避免端口冲突
  devServer: {
    port: 8081
  }
})
