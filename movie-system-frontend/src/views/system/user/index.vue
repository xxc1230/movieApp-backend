<template>
  <div class="app-container">
    <el-card class="box-card">
      <div class="filter-container">
        <el-button type="primary" @click="handleAdd">添加用户</el-button>
      </div>

      <el-table :data="tableData" v-loading="loading" border style="width: 100%; margin-top: 20px;">
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="avatar" label="头像" align="center" width="80">
          <template #default="scope">
            <el-avatar :src="scope.row.avatar" size="small">{{ scope.row.username?.charAt(0) }}</el-avatar>
          </template>
        </el-table-column>
        <el-table-column prop="username" label="用户名" align="center" />
        <el-table-column prop="nickname" label="昵称" align="center" />
        <el-table-column prop="status" label="状态" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '正常' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="250">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="warning" @click="handleAssignRoles(scope.row)">分配角色</el-button>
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
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="昵称" prop="nickname">
          <el-input v-model="form.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="密码" prop="password" v-if="!form.id">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" />
        </el-form-item>
        <el-form-item label="头像URL" prop="avatar">
          <el-input v-model="form.avatar" placeholder="请输入头像图片地址" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">正常</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- Assign Roles Dialog -->
    <el-dialog title="分配角色" v-model="roleDialogVisible" width="500px">
      <el-checkbox-group v-model="assignedRoleIds">
        <el-checkbox v-for="role in allRoles" :key="role.id" :label="role.id">
          {{ role.roleName }}
        </el-checkbox>
      </el-checkbox-group>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="roleDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitAssignRoles">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getPage, save, update, remove, getUserRoles, assignRoles } from '@/api/system/sysUser'
import { getList as getAllRoles } from '@/api/system/sysRole'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageParams = ref({
  current: 1,
  size: 10
})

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

onMounted(() => {
  fetchList()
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
  username: '',
  nickname: '',
  password: '',
  avatar: '',
  status: 1
})

const rules = {
  username: [{ required: true, message: '必填项', trigger: 'blur' }],
  nickname: [{ required: true, message: '必填项', trigger: 'blur' }]
}

const resetForm = () => {
  form.value = {
    id: undefined,
    username: '',
    nickname: '',
    password: '',
    avatar: '',
    status: 1
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = '添加用户'
  dialogVisible.value = true
}

const handleEdit = (row) => {
  resetForm()
  form.value = { ...row }
  dialogTitle.value = '编辑用户'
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
  ElMessageBox.confirm('确定要删除该用户吗？', '警告', {
    type: 'warning'
  }).then(async () => {
    await remove(row.id)
    ElMessage.success('删除成功')
    fetchList()
  }).catch(() => {})
}

// Roles handling
const roleDialogVisible = ref(false)
const allRoles = ref([])
const assignedRoleIds = ref([])
const currentAssignUserId = ref(null)

const handleAssignRoles = async (row) => {
  currentAssignUserId.value = row.id
  const rolesRes = await getAllRoles()
  allRoles.value = rolesRes.data
  
  const userRolesRes = await getUserRoles(row.id)
  assignedRoleIds.value = userRolesRes.data
  
  roleDialogVisible.value = true
}

const submitAssignRoles = async () => {
  await assignRoles({
    userId: currentAssignUserId.value,
    roleIds: assignedRoleIds.value
  })
  ElMessage.success('角色分配成功')
  roleDialogVisible.value = false
}
</script>
