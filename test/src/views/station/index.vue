<template>
  <div class="station-index">
    <el-row>
        <el-input style="width: 400px;" v-model="inputStationName" placeholder="充电站名称" clearable></el-input>
        <el-button type="primary" :icon="Search" @click="handleSearch">搜索</el-button>
    </el-row>
    <el-divider/>
    <el-row>
        <el-col :span="6">
          <el-button type="primary" :icon="Plus" @click="toAddView()" >增加充电站</el-button>
        </el-col>
        <el-col :span="6">
          <el-button type="primary" :icon="Delete" @click="delStation()">删除选中</el-button>
        </el-col>
    </el-row>
    <el-table :data="tableData" stripe style="width: 90%" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55"/>
        <el-table-column type="index" width="55" align="center"/>
        <el-table-column prop="name" label="充电站名称" width="180" />
        <el-table-column prop="address" label="充电站地址" />
        <el-table-column prop="priceRerHour" label="充电价格" width="180" align="center" />
        <el-table-column prop="coordinate" label="充电站坐标(经纬度)" width="180" />
        <el-table-column label="操作" width="120" align="center">
          <template #default="scope">
            <el-button link type="primary" @click="handleEdit(scope.$index,scope.row)">修改</el-button>
            <el-button link type="primary" @click="handleDelete(scope.$index,scope.row)">删除</el-button>
          </template>
        </el-table-column>  
        <el-table-column label="充电桩" width="120" align="center">
          <template #default="scope">
            <el-button link type="primary" @click="toPile(scope.$index,scope.row)">查看</el-button>
          </template>
        </el-table-column>   
    </el-table>
    <el-pagination style="margin-top: 10px;" background
    v-model:current-page="pageNumberNow"
    v-model:page-size="pageSize"
    :page-sizes="[2, 5, 10, 50]"
    layout="total, sizes, prev, pager, next, jumper"
    :total="total"
    @size-change="handleSizeChange"
    @current-change="handleCurrentChange" />
  </div>
</template>

<script setup>
import { ref ,onMounted} from 'vue'
import { ElMessage ,ElMessageBox } from 'element-plus'
import { Search, Plus, Delete } from '@element-plus/icons-vue'
import { getStationPageList,delStationone,delStationMany } from '../../utils/manager.js'
import { useRouter } from 'vue-router'

const inputStationName = ref('')
const pageNumberNow = ref(1)
const pageSize = ref(10)
const total = ref(0)
const tableData = ref([])
const multipleSelection=ref([])
const router = useRouter()
// 初始化表格数据
const initTableDate = (pageNumber, pageSize, searchDate) => {
  if (typeof pageNumber != 'number' || pageNumber < 0) {
    pageNumber = 1
  }
  if (typeof pageSize != 'number' || pageSize < 0) {
    pageSize = 10
  }
  if (typeof searchDate == 'undefined') {
    searchDate = ''
  }
  pageNumberNow.value = pageNumber
  getStationPageList(pageNumber, pageSize, searchDate).then((resp) => {
    const list = resp && resp.data ? resp.data : (Array.isArray(resp) ? resp : [])
    tableData.value = list
    total.value = (resp && resp.total) || list.length
  }).catch((err) => {
    ElMessage.error('加载充电站列表失败：' + err)
  })
}


onMounted(()=>{
  initTableDate(pageNumberNow.value,pageSize.value,inputStationName.value);
})
//根据充电站名称进行查询
const handleSearch = () => {
  pageNumberNow.value = 1
  initTableDate(pageNumberNow.value, pageSize.value, inputStationName.value)
}
//每页显示的条目数量改变
const handleSizeChange = (val) => {
  pageSize.value = val
  pageNumberNow.value=1
  initTableDate(pageNumberNow.value, pageSize.value, inputStationName.value)
}
//分页组件页面改为触发事件
const handleCurrentChange = (val) => {
  pageNumberNow.value = val
  initTableDate(pageNumberNow.value, pageSize.value, inputStationName.value)
}

const handleEdit = (index,row) => {
  router.push('/stationUpdate/'+row.id)
}

const handleDelete = (index,row) => {
  ElMessageBox.confirm(
  '是否删除 "' + row.name + '" 充电站？',
  '删除',
  {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }
)
  .then(() => {
    delStationone(row.id).then((resp)=>{
      ElMessage({
      type: 'success',
      message: (resp && resp.msg) || 'Delete completed',
      })
      pageNumberNow.value = 1
      initTableDate(1, pageSize.value, inputStationName.value)
    }).catch((err) => {
      ElMessage.error('删除失败：' + err)
    })
  })
  .catch(() => {
    ElMessage({
      type: 'info',
      message: 'Delete canceled',
    })
  })
}
//增加充电站
const toAddView=()=>
{
  router.push("/stationAdd")
}
//table复选框状态改变
const handleSelectionChange=(val)=>{
  multipleSelection.value=val
}
//删除选中
const  delStation=()=>{
  let ids=[]
  for(let i=0;i<multipleSelection.value.length;i++)
  {
    ids.push(multipleSelection.value[i].id)
  }
  ElMessageBox.confirm(
  '是否删除 ' + ids.length + '个充电站？',
  '删除',
  {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }
)
  .then(() => {
    delStationMany(ids).then(resp=>{
      ElMessage({
      type: 'success',
      message: (resp && resp.msg) || 'Delete completed',
      })
      pageNumberNow.value = 1
      initTableDate(1, pageSize.value, inputStationName.value)
    }).catch((err) => {
      ElMessage.error('删除失败：' + err)
    })
  })
  .catch(() => {
    ElMessage({
      type: 'info',
      message: 'Delete canceled',
    })
  })
}

const toPile=(index,row)=>{
   router.push('/pileIndex/'+row.id)
}

</script>

<style scoped>
.station-index {
  padding-top: 60px;
}

.station-index h2 {
  margin: 0;
  color: #303133;
  font-size: 22px;
  font-weight: 400;
  text-align: center;
}
</style>
