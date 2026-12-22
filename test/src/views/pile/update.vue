<template>
  <el-row justify="space-around">
      <el-col :span="4">
        <h2>修改充电桩</h2>
      </el-col>
      <el-col :span="16">

      </el-col>
      <el-col :span="4">
        <el-button type="primary" @click="backToIndex()">返回</el-button>
      </el-col>
  </el-row>
  <el-divider></el-divider>
  <div style="width: 60%;">
      <el-form :model="updatePile" label-width="150px" :rules="formRules" ref="refForm">
          <el-form-item label="充电桩编号" prop="code">
              <el-input v-model="updatePile.code"/>
          </el-form-item>
          <el-form-item label="充电桩状态" prop="state">
              <el-select v-model="updatePile.state" placeholder="请选择状态" style="width: 100%;">
                  <el-option label="空闲中" :value="0" />
                  <el-option label="充电中" :value="1" />
                  <el-option label="故障中" :value="2" />
              </el-select>
          </el-form-item>
          <el-form-item>
              <el-button type="primary" @click="onSubmit()">修改</el-button>
          </el-form-item>
      </el-form>
  </div>
</template>

<script setup>
import { ElForm, ElMessage } from 'element-plus'
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { getPileOne, updatePileOne } from '../../utils/manager.js'

const router = useRouter()
const route = useRoute()
const refForm = ref(ElForm)
//充电桩编号校验：只能输入数字
const validatePileCode=(rule,value,callback)=>{
  if(value===undefined || value===null || value===''){
    callback()
    return
  }
  if(!/^\d+$/.test(value)){
    callback(new Error('充电桩编号只能输入数字'))
    return
  }
  callback()
}
const formRules = ref({
  code: [
    {
      required: true,
      message: "不能为空",
      trigger: "blur",
    },
    {
      validator: validatePileCode,
      trigger: ["blur", "change"],
    }
  ],
  state: [{
    required: true,
    message: "不能为空",
    trigger: "change",
  }]
})
const updatePile = ref({
  id: null,
  code: '',
  state: 0,
  stationId: null
})
const backToIndex = () => {
  const stationId = route.query.stationId || updatePile.value.stationId || 1
  router.push('/pileIndex/' + stationId)
}
const onSubmit = () => {
  refForm.value.validate((valid) => {
    if (valid) {
      updatePileOne({
        id: updatePile.value.id,
        code: updatePile.value.code,
        state: updatePile.value.state
      }).then((resp) => {
        ElMessage({
          type: "success",
          message: (resp && resp.msg) || '修改成功'
        });
        backToIndex()
      }).catch((err) => {
        const msg = (err && (err.msg || err.message)) || '请求失败'
        ElMessage.error('修改失败：' + msg)
      })
    }
  })
}
onMounted(() => {
  getPileOne(route.params.id).then((resp) => {
    if (resp && resp.id !== undefined) {
      updatePile.value.id = resp.id
      updatePile.value.code = resp.code
      updatePile.value.state = resp.state
      updatePile.value.stationId = resp.stationId
    } else {
      ElMessage.error('未查询到该充电桩信息')
    }
  }).catch((err) => {
    const msg = (err && (err.msg || err.message)) || '请求失败'
    ElMessage.error('查询充电桩信息失败：' + msg)
  })
})
</script>

<style scoped>
.pile-update {
  padding-top: 60px;
}

.pile-update h2 {
  margin: 0;
  color: #303133;
  font-size: 22px;
  font-weight: 400;
  text-align: center;
}
</style>
