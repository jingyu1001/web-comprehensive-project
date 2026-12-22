<template>
  <el-row justify="space-around">
      <el-col :span="4">
        <h2>增加充电站</h2>
      </el-col>
      <el-col :span="16">

      </el-col>
      <el-col :span="4">
        <el-button type="primary" @click="backToIndex()">返回</el-button>
      </el-col>
      <el-divider></el-divider>
    </el-row>
      <div style="width: 60%;">
          <el-form :model="addStation" label-width="150px" :rules="formRules" ref="refForm">
              <el-form-item label="电站名称" prop="name">
                  <el-input v-model="addStation.name"/>
              </el-form-item>
              <el-form-item label="电站地址" prop="address">
                  <el-input v-model="addStation.address"/>
              </el-form-item>
              <el-alert
                type="info"
                show-icon
                :closable="false"
                style="margin-left: 150px; width: calc(100% - 150px); margin-bottom: 18px;"
              >
                <p>请输入充电站的经纬度坐标，格式为：经度，纬度,例如: “116.363527,40.11513”</p>
              </el-alert>
              <el-form-item label="电站位置" prop="coordinate">
                  <el-input v-model="addStation.coordinate" />
              </el-form-item>
              <el-form-item label="电站电价" prop="priceRerHour">
                  <el-input-number v-model="addStation.priceRerHour" :step="0.1" precision="2" :max="100" :min="0"/>
                  <span style="margin-left: 10px; font-size: 14px;">元/度</span> 
              </el-form-item>
              <el-form-item >
                  <el-button type="primary" @click="onSubmit()">添加</el-button>
              </el-form-item>
          </el-form>
      </div>
</template>

<script setup>
import { ElForm, ElMessage } from 'element-plus'
import { ref } from 'vue'
import { addStationone } from '../../utils/manager.js'
import { useRouter } from 'vue-router'
const router = useRouter()
const refForm=ref(ElForm)
//电站位置校验：只允许数字、小数点和逗号，且必须符合 经度,纬度 格式
const validateCoordinate = (rule, value, callback) => {
  if (value === undefined || value === null || value === '') {
    callback()
    return
  }
  if (!/^[0-9.,]+$/.test(value)) {
    callback(new Error('电站位置只能输入数字'))
    return
  }
  if (!/^\d+\.\d+,\d+\.\d+$/.test(value)) {
    callback(new Error('请输入正确的经纬度坐标'))
    return
  }
  callback()
}
//电站电价校验：不能为0
const validatePrice = (rule, value, callback) => {
  if (value === undefined || value === null || value === '') {
    callback()
    return
  }
  if (Number(value) === 0) {
    callback(new Error('电站电价不能为0'))
    return
  }
  callback()
}
//表单校验
const formRules=ref({
name:[{
    required:true,
    message:"不能为空",
    trigger:"blur",
  }],
  address:[{
    required:true,
    message:"不能为空",
    trigger:"blur",
  }],
  coordinate:[
    {
      required:true,
      message:"不能为空",
      trigger:"blur",
    },
    {
      validator: validateCoordinate,
      trigger: ["blur", "change"],
    }
  ],
  priceRerHour:[
    {
      required:true,
      message:"不能为空",
      trigger:"blur",
    },
    {
      validator: validatePrice,
      trigger: ["blur", "change"],
    }
  ]
})
const addStation=ref({
  name:'',address:'',coordinate:'',priceRerHour:0.0
})
const backToIndex=()=>
{
router.push("/stationIndex")
}
//添加事件
const onSubmit=()=>{
  refForm.value.validate((valid)=>{
    if(valid){
      addStationone(addStation.value).then((resp)=>{
        ElMessage({
          type:"success",
          message:resp.msg
        });
        addStation.value.name="";
        addStation.value.address="";
        addStation.value.coordinate="";
        addStation.value.priceRerHour="";
      })
    }
  })
  backToIndex()
}
</script>

<style scoped>
.station-add {
  padding-top: 60px;
}

.station-add h2 {
  margin: 0;
  color: #303133;
  font-size: 22px;
  font-weight: 400;
  text-align: center;
}
</style>
