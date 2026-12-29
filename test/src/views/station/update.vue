<template>
  <el-row justify="space-around">
      <el-col :span="4">
        <h2>修改充电站</h2>
      </el-col>
      <el-col :span="16">

      </el-col>
      <el-col :span="4">
        <el-button type="primary" @click="backToIndex()">返回</el-button>
      </el-col>
      <el-divider></el-divider>
    </el-row>
      <div style="width: 60%;">
          <el-form :model="updateStation" label-width="150px" :rules="formRules" ref="refForm">
              <el-form-item label="电站名称" prop="name">
                  <el-input v-model="updateStation.name"/>
              </el-form-item>
              <el-form-item label="电站地址" prop="address">
                  <el-input v-model="updateStation.address"/>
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
                  <el-input v-model="updateStation.coordinate" />
              </el-form-item>
              <el-form-item label="电站电价" prop="priceRerHour">
                  <el-input-number v-model="updateStation.priceRerHour" :step="0.1" precision="2" :max="100" :min="0"/>
                  <span style="margin-left: 10px; font-size: 14px;">元/度</span> 
              </el-form-item>
              <el-form-item >
                  <el-button type="primary" @click="onSubmit()">修改</el-button>
              </el-form-item>
          </el-form>
      </div>
</template>

<script setup>
import { ElForm, ElMessage } from 'element-plus'
import { ref ,onMounted} from 'vue'
import { updateStationone, getStationone } from '../../utils/manager.js'
import { useRouter ,useRoute} from 'vue-router'
const router = useRouter()
const route = useRoute()
const refForm=ref(ElForm)
//正则校验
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
  coordinate:[{
    required:true,
    message:"不能为空",
    trigger:"blur",
  },
  {
      validator: validateCoordinate,
      trigger: ["blur", "change"],
    }
  ],
  priceRerHour:[{
    required:true,
    message:"不能为空",
    trigger:"blur",
  }]
})
const updateStation=ref({
  id:1,name:'',address:'',coordinate:'',priceRerHour:0.0
})
const backToIndex=()=>
{
router.push("/stationIndex")
}
//添加事件
const onSubmit=()=>{
  refForm.value.validate((valid)=>{
    if(valid){
      updateStationone(updateStation.value).then((resp)=>{
        ElMessage({
          type:"success",
          message: resp.msg || '修改成功'
        });
        backToIndex()
      }).catch((err)=>{
        ElMessage.error('修改失败：' + err)
      })
      router.push("/stationIndex")
    }
  })
}

onMounted(()=>{
    const stationId = route.params.id
    getStationone(stationId).then(resp=>{
        if (resp && resp.id !== undefined) {
            updateStation.value.id=resp.id;
            updateStation.value.name=resp.name;
            updateStation.value.address=resp.address;
            updateStation.value.coordinate=resp.coordinate;
            updateStation.value.priceRerHour=resp.priceRerHour;
        } else {
            ElMessage.error('未查询到该充电站信息')
        }
    }).catch((err)=>{
        ElMessage.error('查询充电站信息失败：' + err)
    })
})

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
