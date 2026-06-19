<template>
  <el-menu
    :default-active="activeMenu"
    background-color="#304156"
    text-color="#bfcbd9"
    active-text-color="#409EFF"
    router
    class="sidebar-menu"
  >
    <el-menu-item index="/dashboard">
      <el-icon><DataLine /></el-icon>
      <template #title>首页</template>
    </el-menu-item>
    
    <el-sub-menu index="/system">
      <template #title>
        <el-icon><Setting /></el-icon>
        <span>系统管理</span>
      </template>
      <el-menu-item index="/system/user">用户管理</el-menu-item>
      <el-menu-item index="/system/role">角色管理</el-menu-item>
      <el-menu-item index="/system/menu">菜单管理</el-menu-item>
    </el-sub-menu>

    <el-sub-menu index="/movie">
      <template #title>
        <el-icon><VideoCamera /></el-icon>
        <span>电影管理</span>
      </template>
      <el-menu-item index="/movie/category">分类管理</el-menu-item>
      <el-menu-item index="/movie/list">电影列表</el-menu-item>
    </el-sub-menu>
  </el-menu>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { Setting, VideoCamera, DataLine } from '@element-plus/icons-vue'

const route = useRoute()
const activeMenu = computed(() => {
  return route.path
})
</script>

<style lang="scss" scoped>
.sidebar-menu {
  height: 100%;
  border-right: none;
}
</style>
