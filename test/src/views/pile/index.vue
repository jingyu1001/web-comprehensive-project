<template>
  <div class="pile-index">
    <h2> 充电站id: {{station.id}} 充电桩管理</h2>
    <el-row>
        <el-input style="width: 400px;" v-model="inputPileCode" placeholder="充电桩编号" clearable></el-input>
        <el-button type="primary" :icon="Search" @click="handleSearch">搜索</el-button>
    </el-row>
    <el-divider/>
    <el-row>
        <el-col :span="6">
          <el-button type="primary" :icon="Plus" @click="toAddView()" >增加充电桩</el-button>
        </el-col>
        <el-col :span="6">
          <el-button type="primary" :icon="Delete" @click="delStation()">删除选中</el-button>
        </el-col>
    </el-row>
    <el-table :data="tableData" stripe style="width: 60%" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55"/>
        <el-table-column type="index" width="55" align="center"/>
        <el-table-column prop="code" label="充电桩编号" width="180" />
        <el-table-column label="充电桩状态" align="center" >
           <template #default="scope">
             <el-tag effect="dark" size="large" type="success" v-if="scope.row.state==0">空闲中</el-tag>
             <el-tag effect="dark" size="large" type="primary" v-else-if="scope.row.state==1">充电中</el-tag>
             <el-tag effect="dark" size="large" type="warning" v-else>故障中</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center">
          <template #default="scope">
            <el-button link type="primary" @click="handleEdit(scope.$index,scope.row)">修改</el-button>
            <el-button link type="primary" @click="handleDelete(scope.$index,scope.row)">删除</el-button>
          </template>
        </el-table-column>  
    </el-table>
  </div>
</template>

<script setup>
import { useRoute,useRouter } from 'vue-router';
import { onMounted ,ref} from 'vue';
import { ElMessage ,ElMessageBox} from 'element-plus'
import {Search ,Plus,Delete} from '@element-plus/icons-vue'
import {getpileList,delPileOne,delPileMany} from '../../utils/manager.js'
const router=useRouter();
const route=useRoute();
const inputPileCode=ref("");
const tableData=ref([]);
const allTableData=ref([]);
const multipleSelection=ref([]);
const station=ref({
  id:1,name:""
})
//初始化表格数据
const initTableDate=(stationId)=>{
  if(typeof stationId==='undefined' || stationId===''){
    return
  }
  getpileList(stationId).then(resp=>{
      allTableData.value=Array.isArray(resp)?resp:[];
      applyFilter();
  }).catch((err)=>{
      ElMessage.error('加载充电桩列表失败：' + err)
  })
}
//按充电桩编号过滤当前列表
const applyFilter=()=>{
  const code=inputPileCode.value.trim();
  if(code===''){
    tableData.value=allTableData.value;
    return;
  }
  tableData.value=allTableData.value.filter(item=>
    String(item.code??'').includes(code)
  );
}
//搜索：编号只能输入数字
const handleSearch=()=>{
  const code=inputPileCode.value.trim();
  if(code!=='' && !/^\d+$/.test(code)){
    ElMessage.warning('充电桩编号只能输入数字');
    return;
  }
  applyFilter();
}
const toAddView=()=>{
  router.push('/pileAdd/'+station.value.id);
}
const handleEdit=(index,row)=>{
  router.push('/pileUpdate/' + row.id + '?stationId=' + station.value.id)
}
const handleSelectionChange=(val)=>{
  multipleSelection.value=val
}
const handleDelete=(index,row)=>{
   ElMessageBox.confirm(
  '是否删除充电桩 "' + row.code + '"？',
  '删除',
  {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }
).then(() => {
    delPileOne(row.id).then((resp)=>{
      ElMessage({
      type: 'success',
      message: (resp && resp.msg) || 'Delete completed',
      })
      initTableDate(station.value.id);
    }).catch((err) => {
      const msg = (err && (err.msg || err.message)) || '请求失败'
      ElMessage.error('删除失败：' + msg)
    })
  })
  .catch(() => {
    ElMessage({
      type: 'info',
      message: 'Delete canceled',
    })
  })
}
//删除选中
const delStation=()=>{
  if(multipleSelection.value.length===0){
    ElMessage.warning('请先选择要删除的充电桩')
    return
  }
  const ids=multipleSelection.value.map(item=>item.id)
  ElMessageBox.confirm(
    '是否删除选中的 ' + ids.length + ' 个充电桩？',
    '删除',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(() => {
    delPileMany(ids).then((resp)=>{
      ElMessage({
        type: 'success',
        message: (resp && resp.msg) || 'Delete completed',
      })
      multipleSelection.value=[]
      initTableDate(station.value.id)
    }).catch((err) => {
      const msg = (err && (err.msg || err.message)) || '请求失败'
      ElMessage.error('删除失败：' + msg)
    })
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: 'Delete canceled',
    })
  })
}
onMounted(()=>{
  station.value.id=route.params.id;
  initTableDate(station.value.id)
})
</script>

<style scoped>
.pile-index {
  padding-top: 60px;
}

.pile-index h2 {
  margin: 0;
  color: #303133;
  font-size: 22px;
  font-weight: 400;
  text-align: center;
}
</style>
