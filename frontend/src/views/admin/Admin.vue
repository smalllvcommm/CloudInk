<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()
const username = ref('')

onMounted(() => {
  const adminToken = localStorage.getItem('adminToken')
  const adminUsername = localStorage.getItem('adminUsername')
  
  if (!adminToken) {
    router.push('/admin/login')
    return
  }
  
  username.value = adminUsername || ''
})

const handleLogout = () => {
  localStorage.removeItem('adminToken')
  localStorage.removeItem('adminRole')
  localStorage.removeItem('adminUsername')
  router.push('/admin/login')
}

const navItems = [
  { path: '/admin', name: '仪表盘', icon: 'fas fa-tachometer-alt' },
  { path: '/admin/articles', name: '文章管理', icon: 'fas fa-file-alt' },
  { path: '/admin/articles/create', name: '新建文章', icon: 'fas fa-plus-circle' },
  { path: '/admin/categories', name: '分类管理', icon: 'fas fa-folder' },
  { path: '/admin/tags', name: '标签管理', icon: 'fas fa-tags' }
]
</script>

<template>
  <div class="admin-page">
    <aside class="sidebar">
      <div class="sidebar-header">
        <h2 class="logo">云墨管理</h2>
      </div>
      <nav class="sidebar-nav">
        <ul>
          <li v-for="item in navItems" :key="item.path">
            <a
              :href="item.path"
              :class="['nav-item', { active: route.path === item.path }]"
            >
              <i :class="item.icon"></i>
              <span>{{ item.name }}</span>
            </a>
          </li>
        </ul>
      </nav>
      <div class="sidebar-footer">
        <button class="logout-btn" @click="handleLogout">
          <i class="fas fa-sign-out-alt"></i>
          <span>退出登录</span>
        </button>
      </div>
    </aside>

    <main class="main-content">
      <header class="top-bar">
        <div class="top-bar-content">
          <h1>{{ route.meta.title || '管理后台' }}</h1>
          <div class="user-info">
            <span>{{ username }}</span>
          </div>
        </div>
      </header>
      <div class="content-wrapper">
        <router-view />
      </div>
    </main>
  </div>
</template>

<style scoped>
.admin-page {
  display: flex;
  min-height: 100vh;
  background: #f5f5f5;
}

.sidebar {
  width: 240px;
  background: linear-gradient(180deg, #1a1a2e 0%, #16213e 100%);
  color: #fff;
  display: flex;
  flex-direction: column;
  position: fixed;
  left: 0;
  top: 0;
  bottom: 0;
}

.sidebar-header {
  padding: 24px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.logo {
  font-size: 20px;
  font-weight: 700;
  margin: 0;
}

.sidebar-nav {
  flex: 1;
  padding: 16px 0;
}

.sidebar-nav ul {
  list-style: none;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 24px;
  color: rgba(255, 255, 255, 0.8);
  transition: all 0.3s ease;
}

.nav-item:hover {
  background: rgba(255, 255, 255, 0.1);
  color: #fff;
}

.nav-item.active {
  background: #667eea;
  color: #fff;
}

.sidebar-footer {
  padding: 16px 24px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
}

.logout-btn {
  display: flex;
  align-items: center;
  gap: 8px;
  width: 100%;
  padding: 10px 16px;
  background: rgba(231, 76, 60, 0.2);
  color: #e74c3c;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: background 0.3s ease;
}

.logout-btn:hover {
  background: rgba(231, 76, 60, 0.3);
}

.main-content {
  flex: 1;
  margin-left: 240px;
}

.top-bar {
  background: #fff;
  padding: 16px 24px;
  border-bottom: 1px solid #eee;
}

.top-bar-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.top-bar-content h1 {
  font-size: 20px;
  font-weight: 600;
  margin: 0;
}

.user-info {
  font-size: 14px;
  color: #666;
}

.content-wrapper {
  padding: 24px;
}
</style>