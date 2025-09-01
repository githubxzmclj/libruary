<template>
  <div class="dashboard">
    <!-- 顶部导航栏 -->
    <nav class="navbar">
      <div class="navbar-brand">
        <span class="logo">邻阅图书馆</span>
        <span class="subtitle">管理后台系统</span>
      </div>
      <div class="navbar-user">
        <span class="username">{{ userInfo?.username || '超级管理员' }}</span>
        <button class="logout-btn" @click="handleLogout">退出登录</button>
      </div>
    </nav>

    <!-- 侧边栏导航 -->
    <div class="dashboard-container">
      <aside class="sidebar">
        <ul class="menu">
          <li class="menu-item active">
            <i class="icon-dashboard"></i>
            <span>系统概览</span>
          </li>
          <li class="menu-item">
            <i class="icon-user-management"></i>
            <span>用户管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-role-management"></i>
            <span>角色权限</span>
          </li>
          <li class="menu-item">
            <i class="icon-book-management"></i>
            <span>图书管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-supplier-management"></i>
            <span>供应商管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-borrow-statistics"></i>
            <span>借阅统计</span>
          </li>
          <li class="menu-item">
            <i class="icon-system-settings"></i>
            <span>系统设置</span>
          </li>
          <li class="menu-item">
            <i class="icon-log-management"></i>
            <span>日志管理</span>
          </li>
        </ul>
      </aside>

      <!-- 主内容区域 -->
      <main class="main-content">
        <div class="content-header">
          <h1>欢迎回来，{{ userInfo?.nickname || '管理员' }}</h1>
          <p>这是图书馆管理系统的管理控制台</p>
        </div>

        <!-- 数据概览卡片 -->
        <div class="stats-cards">
          <div class="stat-card">
            <div class="stat-icon bg-blue">📚</div>
            <div class="stat-content">
              <div class="stat-value">12,450</div>
              <div class="stat-label">图书总数</div>
            </div>
            <div class="stat-change">+245</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-green">👥</div>
            <div class="stat-content">
              <div class="stat-value">3,820</div>
              <div class="stat-label">注册读者</div>
            </div>
            <div class="stat-change">+126</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-purple">🤝</div>
            <div class="stat-content">
              <div class="stat-value">24</div>
              <div class="stat-label">合作供应商</div>
            </div>
            <div class="stat-change">+2</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-orange">💼</div>
            <div class="stat-content">
              <div class="stat-value">16</div>
              <div class="stat-label">系统用户</div>
            </div>
            <div class="stat-change">+1</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-red">⚠️</div>
            <div class="stat-content">
              <div class="stat-value">56</div>
              <div class="stat-label">逾期未还</div>
            </div>
            <div class="stat-change">-12</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-yellow">📊</div>
            <div class="stat-content">
              <div class="stat-value">86%</div>
              <div class="stat-label">图书利用率</div>
            </div>
            <div class="stat-change">+3%</div>
          </div>
        </div>

        <!-- 系统运行状态和待处理事项 -->
        <div class="dashboard-sections">
          <div class="section">
            <div class="section-header">
              <h2>系统运行状态</h2>
              <span class="status-indicator">{{ systemStatus }}</span>
            </div>
            <div class="system-status">
              <div class="status-item">
                <span class="status-label">服务器状态</span>
                <span class="status-value status-up">运行中</span>
              </div>
              <div class="status-item">
                <span class="status-label">数据库连接</span>
                <span class="status-value status-up">正常</span>
              </div>
              <div class="status-item">
                <span class="status-label">系统负载</span>
                <span class="status-value">1.2/8</span>
              </div>
              <div class="status-item">
                <span class="status-label">内存使用率</span>
                <span class="status-value">62%</span>
              </div>
              <div class="status-item">
                <span class="status-label">存储空间</span>
                <span class="status-value">45%</span>
              </div>
              <div class="status-item">
                <span class="status-label">最近备份</span>
                <span class="status-value">今天 02:30</span>
              </div>
            </div>
          </div>

          <div class="section">
            <div class="section-header">
              <h2>待处理事项</h2>
              <button class="process-btn">批量处理</button>
            </div>
            <div class="todo-list">
              <div class="todo-item">
                <input type="checkbox" v-model="todo1" class="todo-checkbox">
                <span class="todo-text" :class="{ completed: todo1 }">审核新供应商申请 #87</span>
                <span class="todo-time">今天 10:00</span>
              </div>
              <div class="todo-item">
                <input type="checkbox" v-model="todo2" class="todo-checkbox">
                <span class="todo-text" :class="{ completed: todo2 }">更新系统用户权限</span>
                <span class="todo-time">今天 14:30</span>
              </div>
              <div class="todo-item">
                <input type="checkbox" v-model="todo3" class="todo-checkbox">
                <span class="todo-text" :class="{ completed: todo3 }">处理读者投诉 #23</span>
                <span class="todo-time">明天 09:00</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 借阅趋势和热门分类 -->
        <div class="dashboard-sections">
          <div class="section">
            <div class="section-header">
              <h2>借阅趋势分析</h2>
              <div class="chart-filters">
                <button class="filter-btn active">本月</button>
                <button class="filter-btn">本季度</button>
                <button class="filter-btn">本年度</button>
              </div>
            </div>
            <div class="chart-container">
              <div class="mock-chart">
                <div class="chart-bar borrow-bar" style="height: 45%;"></div>
                <div class="chart-bar borrow-bar" style="height: 52%;"></div>
                <div class="chart-bar borrow-bar" style="height: 48%;"></div>
                <div class="chart-bar borrow-bar" style="height: 65%;"></div>
                <div class="chart-bar borrow-bar" style="height: 70%;"></div>
                <div class="chart-bar borrow-bar" style="height: 62%;"></div>
                <div class="chart-bar borrow-bar" style="height: 78%;"></div>
                <div class="chart-bar borrow-bar" style="height: 82%;"></div>
                <div class="chart-bar borrow-bar" style="height: 75%;"></div>
                <div class="chart-bar borrow-bar" style="height: 90%;"></div>
                <div class="chart-bar borrow-bar" style="height: 85%;"></div>
                <div class="chart-bar borrow-bar" style="height: 95%;"></div>
              </div>
            </div>
          </div>

          <div class="section">
            <div class="section-header">
              <h2>热门图书分类</h2>
              <a href="#" class="view-all">查看全部</a>
            </div>
            <div class="category-list">
              <div class="category-item">
                <div class="category-name">计算机科学</div>
                <div class="category-progress">
                  <div class="progress-bar" style="width: 85%;"></div>
                </div>
                <div class="category-percentage">85%</div>
              </div>
              <div class="category-item">
                <div class="category-name">文学小说</div>
                <div class="category-progress">
                  <div class="progress-bar" style="width: 72%;"></div>
                </div>
                <div class="category-percentage">72%</div>
              </div>
              <div class="category-item">
                <div class="category-name">社会科学</div>
                <div class="category-progress">
                  <div class="progress-bar" style="width: 65%;"></div>
                </div>
                <div class="category-percentage">65%</div>
              </div>
              <div class="category-item">
                <div class="category-name">自然科学</div>
                <div class="category-progress">
                  <div class="progress-bar" style="width: 58%;"></div>
                </div>
                <div class="category-percentage">58%</div>
              </div>
              <div class="category-item">
                <div class="category-name">经济管理</div>
                <div class="category-progress">
                  <div class="progress-bar" style="width: 78%;"></div>
                </div>
                <div class="category-percentage">78%</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 系统通知 -->
        <div class="section">
          <div class="section-header">
            <h2>系统通知</h2>
            <a href="#" class="view-all">全部通知</a>
          </div>
          <div class="notification-list">
            <div class="notification-item">
              <div class="notification-icon info">ℹ️</div>
              <div class="notification-content">
                <div class="notification-title">系统更新提醒</div>
                <div class="notification-desc">图书馆管理系统将在本周日凌晨2:00-4:00进行例行维护升级</div>
                <div class="notification-time">2023-06-15 10:30</div>
              </div>
            </div>
            <div class="notification-item">
              <div class="notification-icon warning">⚠️</div>
              <div class="notification-content">
                <div class="notification-title">存储空间预警</div>
                <div class="notification-desc">服务器存储空间使用率已达78%，建议清理不必要的文件或扩容</div>
                <div class="notification-time">2023-06-14 16:45</div>
              </div>
            </div>
            <div class="notification-item">
              <div class="notification-icon success">✅</div>
              <div class="notification-content">
                <div class="notification-title">数据备份完成</div>
                <div class="notification-desc">系统数据已成功备份至云端，备份ID：BK-20230614-001</div>
                <div class="notification-time">2023-06-14 03:15</div>
              </div>
            </div>
          </div>
        </div>
      </main>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AdminDashboard',
  data() {
    return {
      userInfo: null,
      systemStatus: '正常运行中',
      todo1: false,
      todo2: false,
      todo3: false
    }
  },
  mounted() {
    this.loadUserInfo()
  },
  methods: {
    loadUserInfo() {
      try {
        const userInfoStr = localStorage.getItem('userInfo')
        if (userInfoStr) {
          this.userInfo = JSON.parse(userInfoStr)
        }
      } catch (error) {
        console.error('加载用户信息失败:', error)
      }
    },
    handleLogout() {
      if (confirm('确定要退出登录吗？')) {
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        this.$router.push('/login')
      }
    }
  }
}
</script>

<style scoped>
/* 基础样式 */
.dashboard {
  width: 100%;
  height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f5f7fa;
  overflow: hidden;
}

/* 导航栏样式 */
.navbar {
  height: 60px;
  background: linear-gradient(135deg, #3b82f6 0%, #2563eb 100%);
  color: white;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.navbar-brand {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logo {
  font-size: 20px;
  font-weight: 700;
}

.subtitle {
  font-size: 14px;
  opacity: 0.8;
}

.navbar-user {
  display: flex;
  align-items: center;
  gap: 16px;
}

.username {
  font-size: 14px;
}

.logout-btn {
  padding: 6px 16px;
  background: rgba(255, 255, 255, 0.2);
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 6px;
  color: white;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.logout-btn:hover {
  background: rgba(255, 255, 255, 0.3);
  transform: translateY(-1px);
}

/* 主容器样式 */
.dashboard-container {
  flex: 1;
  display: flex;
  overflow: hidden;
}

/* 侧边栏样式 */
.sidebar {
  width: 220px;
  background: white;
  border-right: 1px solid #e0e0e0;
  padding: 20px 0;
  overflow-y: auto;
}

.menu {
  list-style: none;
  padding: 0;
  margin: 0;
}

.menu-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 20px;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
  color: #666;
}

.menu-item:hover {
  background: #f5f7fa;
  color: #3b82f6;
}

.menu-item.active {
  background: #dbeafe;
  color: #3b82f6;
  border-left: 3px solid #3b82f6;
}

/* 主内容区域样式 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}

.content-header {
  margin-bottom: 24px;
}

.content-header h1 {
  font-size: 24px;
  color: #333;
  margin: 0 0 8px 0;
}

.content-header p {
  font-size: 14px;
  color: #666;
  margin: 0;
}

/* 数据卡片样式 */
.stats-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 24px;
}

.stat-card {
  background: white;
  padding: 20px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  gap: 16px;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.12);
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
}

.stat-icon.bg-blue {
  background: #dbeafe;
}

.stat-icon.bg-green {
  background: #dcfce7;
}

.stat-icon.bg-purple {
  background: #f3e8ff;
}

.stat-icon.bg-orange {
  background: #ffedd5;
}

.stat-icon.bg-red {
  background: #fee2e2;
}

.stat-icon.bg-yellow {
  background: #fef3c7;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: 700;
  color: #333;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 12px;
  color: #666;
}

.stat-change {
  font-size: 12px;
  font-weight: 600;
}

.stat-change[class*="+"] {
  color: #10b981;
}

.stat-change[class*="-"] {
  color: #ef4444;
}

/* 仪表盘区域样式 */
.dashboard-sections {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-bottom: 24px;
}

.section {
  background: white;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
}

.section-header h2 {
  font-size: 16px;
  color: #333;
  margin: 0;
}

.view-all {
  font-size: 12px;
  color: #3b82f6;
  text-decoration: none;
}

.process-btn {
  padding: 4px 12px;
  background: #3b82f6;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 12px;
  cursor: pointer;
}

/* 系统状态样式 */
.status-indicator {
  font-size: 12px;
  color: #10b981;
  font-weight: 600;
}

.system-status {
  padding: 16px 20px;
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}

.status-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.status-label {
  font-size: 13px;
  color: #666;
}

.status-value {
  font-size: 13px;
  color: #333;
  font-weight: 600;
}

.status-value.status-up {
  color: #10b981;
}

.status-value.status-down {
  color: #ef4444;
}

/* 待办事项样式 */
.todo-list {
  padding: 16px 20px;
}

.todo-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.todo-item:last-child {
  border-bottom: none;
}

.todo-checkbox {
  width: 16px;
  height: 16px;
}

.todo-text {
  flex: 1;
  font-size: 14px;
  color: #333;
}

.todo-text.completed {
  text-decoration: line-through;
  color: #999;
}

.todo-time {
  font-size: 12px;
  color: #999;
}

/* 图表样式 */
.chart-filters {
  display: flex;
  gap: 8px;
}

.filter-btn {
  padding: 4px 12px;
  border: 1px solid #e0e0e0;
  background: white;
  border-radius: 4px;
  font-size: 12px;
  cursor: pointer;
}

.filter-btn.active {
  background: #3b82f6;
  color: white;
  border-color: #3b82f6;
}

.chart-container {
  height: 300px;
  padding: 20px;
}

.mock-chart {
  height: 100%;
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  gap: 8px;
  padding-bottom: 20px;
}

.chart-bar {
  flex: 1;
  border-radius: 6px 6px 0 0;
  transition: height 0.5s ease;
}

.borrow-bar {
  background: linear-gradient(180deg, #3b82f6 0%, #2563eb 100%);
}

/* 分类列表样式 */
.category-list {
  padding: 16px 20px;
}

.category-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.category-item:last-child {
  border-bottom: none;
}

.category-name {
  width: 100px;
  font-size: 13px;
  color: #333;
}

.category-progress {
  flex: 1;
  height: 8px;
  background: #e0e0e0;
  border-radius: 4px;
  overflow: hidden;
}

.progress-bar {
  height: 100%;
  background: linear-gradient(90deg, #8b5cf6 0%, #7c3aed 100%);
  border-radius: 4px;
  transition: width 0.5s ease;
}

.category-percentage {
  width: 40px;
  text-align: right;
  font-size: 12px;
  font-weight: 600;
  color: #666;
}

/* 通知列表样式 */
.notification-list {
  padding: 16px 20px;
}

.notification-item {
  display: flex;
  gap: 12px;
  padding: 16px 0;
  border-bottom: 1px solid #f0f0f0;
}

.notification-item:last-child {
  border-bottom: none;
}

.notification-icon {
  font-size: 20px;
  margin-top: 2px;
}

.notification-icon.info {
  color: #3b82f6;
}

.notification-icon.warning {
  color: #f59e0b;
}

.notification-icon.success {
  color: #10b981;
}

.notification-content {
  flex: 1;
}

.notification-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.notification-desc {
  font-size: 13px;
  color: #666;
  margin-bottom: 4px;
}

.notification-time {
  font-size: 12px;
  color: #999;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .stats-cards {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 1024px) {
  .stats-cards {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .dashboard-sections {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .sidebar {
    width: 180px;
  }
  
  .system-status {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 480px) {
  .navbar {
    padding: 0 16px;
  }
  
  .logo {
    font-size: 18px;
  }
  
  .subtitle {
    display: none;
  }
  
  .sidebar {
    width: 160px;
  }
  
  .main-content {
    padding: 16px;
  }
  
  .stats-cards {
    grid-template-columns: 1fr;
  }
}
</style>