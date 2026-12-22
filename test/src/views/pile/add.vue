<template>
 <el-row justify="space-around">
      <el-col :span="4">
        <h2>增加充电桩</h2>
      </el-col>
      <el-col :span="16">

      </el-col>
      <el-col :span="4">
        <el-button type="primary" @click="backToIndex()">返回</el-button>
      </el-col>
      <el-divider></el-divider>
      </el-row>
       <div style="width: 60%;">
          <el-form :model="addPile" label-width="150px" :rules="formRules" ref="refForm">
              <el-form-item label="电站代码" prop="code">
                  <el-input v-model="addPile.code"/>
              </el-form-item>
              <el-form-item >
                  <el-button type="primary" @click="onSubmit()">添加</el-button>
              </el-form-item>
          </el-form>
      </div>
</template>

<script setup>
import { ElForm, ElMessage } from 'element-plus';
import{ ref ,onMounted} from 'vue'
import { useRouter ,useRoute} from 'vue-router';
import { addPileOne } from '../../utils/manager.js'
const router=useRouter();
const route=useRoute();
const addPile=ref({code:""});
const stationId=ref(1);
const refForm=ref(ElForm)
const backToIndex=()=>{
  router.push('/pileIndex/'+stationId.value);
}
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
//表单验证规则
const formRules=ref({
  code:[
    {
      required:true,
      message:"不能为空",
      trigger:"blur"
    },
    {
      validator: validatePileCode,
      trigger: ["blur", "change"]
    }
  ]
})
//添加事件
const onSubmit=()=>{
  refForm.value.validate((valid)=>{
    if(valid){
      addPileOne(stationId.value,addPile.value.code).then(resp=>{
        ElMessage({
          type:"success",
          message:resp.msg
        });
        addPile.value.code='';
      }).catch((err)=>{
        const msg = (err && (err.msg || err.message)) || '请求失败'
        ElMessage.error('增加充电桩失败：' + msg)
      })
    }
  })
}
onMounted(()=>{
  stationId.value=route.params.id;
})
</script>

<style scoped>
.pile-add {
  padding-top: 60px;
}

.pile-add h2 {
  margin: 0;
  color: #303133;
  font-size: 22px;
  font-weight: 400;
  text-align: center;
}
</style>
