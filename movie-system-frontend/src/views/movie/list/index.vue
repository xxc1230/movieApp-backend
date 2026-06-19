<template>
  <div class="app-container">
    <el-card class="box-card">
      <div class="filter-container">
        <el-button type="primary" @click="handleAdd">添加电影</el-button>
      </div>

      <el-table :data="tableData" v-loading="loading" border style="width: 100%; margin-top: 20px;">
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="coverImg" label="海报" align="center" width="120">
          <template #default="scope">
            <el-image
              style="width: 60px; height: 80px"
              :src="scope.row.coverImg"
              :preview-src-list="[scope.row.coverImg]"
              fit="cover"
              preview-teleported
            >
              <template #error>
                <div class="image-slot" style="display: flex; justify-content: center; align-items: center; height: 100%; background: #f5f7fa; color: #909399;">
                  暂无图片
                </div>
              </template>
            </el-image>
          </template>
        </el-table-column>
        <el-table-column prop="movieName" label="电影名称" align="center" />
        <el-table-column prop="director" label="导演" align="center" />
        <el-table-column prop="actor" label="主演" align="center" show-overflow-tooltip />
        <el-table-column prop="releaseDate" label="上映日期" align="center" width="120" />
        <el-table-column prop="playCount" label="播放次数" align="center" width="100" />
        <el-table-column label="操作" align="center" width="200">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-container" style="margin-top: 20px; text-align: right;">
        <el-pagination
          v-model:current-page="pageParams.current"
          v-model:page-size="pageParams.size"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="电影名称" prop="movieName">
          <el-input v-model="form.movieName" placeholder="请输入电影名称" />
        </el-form-item>
        <el-form-item label="分类" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择分类" style="width: 100%">
            <el-option
              v-for="item in categoryOptions"
              :key="item.id"
              :label="item.categoryName"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="导演" prop="director">
          <el-input v-model="form.director" placeholder="请输入导演" />
        </el-form-item>
        <el-form-item label="主演" prop="actor">
          <el-input v-model="form.actor" placeholder="请输入主演" />
        </el-form-item>
        <el-form-item label="上映日期" prop="releaseDate">
          <el-date-picker v-model="form.releaseDate" type="date" placeholder="请选择日期" style="width: 100%" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="播放链接(URL)" prop="playUrl">
          <el-input v-model="form.playUrl" placeholder="请输入播放链接" />
        </el-form-item>
        <el-form-item label="海报URL" prop="coverImg">
          <el-input v-model="form.coverImg" placeholder="请输入海报URL" />
        </el-form-item>
        <el-form-item label="剧情简介" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入剧情简介" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getPage, save, update, remove } from '@/api/movie/movie'
import { getList as getCategoryList } from '@/api/movie/category'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageParams = ref({
  current: 1,
  size: 10
})
const categoryOptions = ref([])

const fetchList = async () => {
  loading.value = true
  try {
    const res = await getPage(pageParams.value)
    tableData.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const fetchCategories = async () => {
  const res = await getCategoryList()
  categoryOptions.value = res.data
}

onMounted(() => {
  fetchList()
  fetchCategories()
})

const handleSizeChange = (val) => {
  pageParams.value.size = val
  fetchList()
}

const handleCurrentChange = (val) => {
  pageParams.value.current = val
  fetchList()
}

// Dialog handling
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const form = ref({
  id: undefined,
  categoryId: undefined,
  movieName: '',
  director: '',
  actor: '',
  releaseDate: '',
  playUrl: '',
  coverImg: '',
  description: ''
})

const rules = {
  movieName: [{ required: true, message: '必填项', trigger: 'blur' }],
  categoryId: [{ required: true, message: '必填项', trigger: 'change' }]
}

const resetForm = () => {
  form.value = {
    id: undefined,
    categoryId: undefined,
    movieName: '',
    director: '',
    actor: '',
    releaseDate: '',
    playUrl: '',
    coverImg: '',
    description: ''
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = '添加电影'
  dialogVisible.value = true
}

const handleEdit = (row) => {
  resetForm()
  form.value = { ...row }
  dialogTitle.value = '编辑电影'
  dialogVisible.value = true
}

const submitForm = () => {
  formRef.value.validate(async valid => {
    if (valid) {
      if (form.value.id) {
        await update(form.value)
        ElMessage.success('修改成功')
      } else {
        await save(form.value)
        ElMessage.success('添加成功')
      }
      dialogVisible.value = false
      fetchList()
    }
  })
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该电影吗？', '警告', {
    type: 'warning'
  }).then(async () => {
    await remove(row.id)
    ElMessage.success('删除成功')
    fetchList()
  }).catch(() => {})
}
</script>
