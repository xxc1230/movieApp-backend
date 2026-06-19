<template>
  <div class="dashboard-container app-container">
    <div class="dashboard-text">
      <h2>欢迎回来, {{ userStore.name || '管理员' }}!</h2>
      <p>电影后台管理系统</p>
    </div>
    
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" class="box-card">
          <div class="card-header">
            <span>电影总数</span>
            <el-icon><VideoCamera /></el-icon>
          </div>
          <div class="card-content">1,234</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="box-card">
          <div class="card-header">
            <span>用户总数</span>
            <el-icon><User /></el-icon>
          </div>
          <div class="card-content">56</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { useUserStore } from '@/store/modules/user'
import { VideoCamera, User } from '@element-plus/icons-vue'

const userStore = useUserStore()
</script>

<style lang="scss" scoped>
.dashboard-container {
  .dashboard-text {
    font-size: 24px;
    line-height: 1.2;
    h2 {
      margin-bottom: 10px;
    }
    p {
      color: #666;
      font-size: 16px;
      margin-top: 0;
    }
  }

  .box-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      color: #909399;
      font-size: 14px;
    }
    .card-content {
      font-size: 28px;
      font-weight: bold;
      color: #303133;
      margin-top: 15px;
    }
  }
}
</style>
