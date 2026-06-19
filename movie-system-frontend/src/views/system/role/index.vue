<template>
  <div class="app-container">
    <el-card class="box-card">
      <div class="filter-container">
        <el-button type="primary" @click="handleAdd">添加角色</el-button>
      </div>

      <el-table :data="tableData" v-loading="loading" border style="width: 100%; margin-top: 20px;">
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="roleName" label="角色名称" align="center" />
        <el-table-column prop="roleCode" label="角色编码" align="center" />
        <el-table-column label="操作" align="center" width="250">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="warning" @click="handleAssignMenus(scope.row)">分配菜单</el-button>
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
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="角色名称" prop="roleName">
          <el-input v-model="form.roleName" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="角色编码" prop="roleCode">
          <el-input v-model="form.roleCode" placeholder="请输入角色编码" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- Assign Menus Dialog -->
    <el-dialog title="分配菜单" v-model="menuDialogVisible" width="500px">
      <el-tree
        ref="menuTreeRef"
        :data="menuOptions"
        show-checkbox
        node-key="id"
        :props="defaultProps"
        default-expand-all
      />
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="menuDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitAssignMenus">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { getPage, save, update, remove, getRoleMenus, assignMenus } from '@/api/system/sysRole'
import { getList as getMenuList } from '@/api/system/sysMenu'
import { handleTree } from '@/utils/index'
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
  roleName: '',
  roleCode: ''
})

const rules = {
  roleName: [{ required: true, message: '必填项', trigger: 'blur' }],
  roleCode: [{ required: true, message: '必填项', trigger: 'blur' }]
}

const resetForm = () => {
  form.value = {
    id: undefined,
    roleName: '',
    roleCode: ''
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = '添加角色'
  dialogVisible.value = true
}

const handleEdit = (row) => {
  resetForm()
  form.value = { ...row }
  dialogTitle.value = '编辑角色'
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
  ElMessageBox.confirm('确定要删除该角色吗？', '警告', {
    type: 'warning'
  }).then(async () => {
    await remove(row.id)
    ElMessage.success('删除成功')
    fetchList()
  }).catch(() => {})
}

// Menus handling
const menuDialogVisible = ref(false)
const menuOptions = ref([])
const menuTreeRef = ref(null)
const currentAssignRoleId = ref(null)
const defaultProps = {
  children: 'children',
  label: 'menuName'
}

const handleAssignMenus = async (row) => {
  currentAssignRoleId.value = row.id
  
  // Get all menus
  const menusRes = await getMenuList()
  menuOptions.value = handleTree(menusRes.data, 'id', 'parentId')
  
  // Get role menus
  const roleMenusRes = await getRoleMenus(row.id)
  
  menuDialogVisible.value = true
  
  nextTick(() => {
    menuTreeRef.value.setCheckedKeys(roleMenusRes.data)
  })
}

const submitAssignMenus = async () => {
  const checkedKeys = menuTreeRef.value.getCheckedKeys()
  const halfCheckedKeys = menuTreeRef.value.getHalfCheckedKeys()
  const allKeys = [...checkedKeys, ...halfCheckedKeys]

  await assignMenus({
    roleId: currentAssignRoleId.value,
    menuIds: allKeys
  })
  ElMessage.success('菜单分配成功')
  menuDialogVisible.value = false
}
</script>
