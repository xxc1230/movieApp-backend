<template>
  <div class="app-container">
    <el-card class="box-card">
      <div class="filter-container">
        <el-button type="primary" @click="handleAdd">添加菜单</el-button>
      </div>

      <el-table
        :data="menuList"
        v-loading="loading"
        row-key="id"
        border
        default-expand-all
        :tree-props="{children: 'children', hasChildren: 'hasChildren'}"
        style="width: 100%; margin-top: 20px;"
      >
        <el-table-column prop="menuName" label="菜单名称" />
        <el-table-column prop="path" label="路由地址" align="center" />
        <el-table-column prop="perms" label="权限标识" align="center" />
        <el-table-column prop="sort" label="排序" align="center" width="80" />
        <el-table-column label="操作" align="center" width="200">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- Dialog -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="上级菜单" prop="parentId">
          <el-tree-select
            v-model="form.parentId"
            :data="menuOptions"
            :props="{ value: 'id', label: 'menuName', children: 'children' }"
            value-key="id"
            placeholder="请选择上级菜单"
            check-strictly
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="菜单名称" prop="menuName">
          <el-input v-model="form.menuName" placeholder="请输入菜单名称" />
        </el-form-item>
        <el-form-item label="路由地址" prop="path">
          <el-input v-model="form.path" placeholder="请输入路由地址" />
        </el-form-item>
        <el-form-item label="权限标识" prop="perms">
          <el-input v-model="form.perms" placeholder="请输入权限标识" />
        </el-form-item>
        <el-form-item label="排序" prop="sort">
          <el-input-number v-model="form.sort" :min="1" />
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
import { getList, save, update, remove } from '@/api/system/sysMenu'
import { handleTree } from '@/utils/index'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const menuList = ref([])
const menuOptions = ref([])

const fetchList = async () => {
  loading.value = true
  try {
    const res = await getList()
    menuList.value = handleTree(res.data, 'id', 'parentId')
    
    const menu = { id: 0, menuName: '主类目', children: [] }
    menu.children = handleTree(res.data, 'id', 'parentId')
    menuOptions.value = [menu]
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchList()
})

// Dialog handling
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const form = ref({
  id: undefined,
  parentId: 0,
  menuName: '',
  path: '',
  perms: '',
  sort: 1
})

const rules = {
  menuName: [{ required: true, message: '必填项', trigger: 'blur' }],
  parentId: [{ required: true, message: '必填项', trigger: 'blur' }]
}

const resetForm = () => {
  form.value = {
    id: undefined,
    parentId: 0,
    menuName: '',
    path: '',
    perms: '',
    sort: 1
  }
}

const handleAdd = () => {
  resetForm()
  dialogTitle.value = '添加菜单'
  dialogVisible.value = true
}

const handleEdit = (row) => {
  resetForm()
  form.value = { ...row }
  dialogTitle.value = '编辑菜单'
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
  ElMessageBox.confirm('确定要删除该菜单吗？', '警告', {
    type: 'warning'
  }).then(async () => {
    await remove(row.id)
    ElMessage.success('删除成功')
    fetchList()
  }).catch(() => {})
}
</script>
