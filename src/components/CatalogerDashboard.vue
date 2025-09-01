<template>
  <div class="dashboard">
    <!-- 顶部导航栏 -->
    <nav class="navbar">
      <div class="navbar-brand">
        <span class="logo">邻阅图书馆</span>
        <span class="subtitle">编目管理系统</span>
      </div>
      <div class="navbar-user">
        <span class="username">{{ userInfo?.username || '管理员' }}</span>
        <button class="logout-btn" @click="handleLogout">退出登录</button>
      </div>
    </nav>

    <!-- 侧边栏导航 -->
    <div class="dashboard-container">
      <aside class="sidebar">
        <ul class="menu">
          <li class="menu-item active">
            <i class="icon-home"></i>
            <span>控制面板</span>
          </li>
          <li class="menu-item">
            <i class="icon-book"></i>
            <span>图书管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-category"></i>
            <span>分类管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-author"></i>
            <span>作者管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-publisher"></i>
            <span>出版社管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-report"></i>
            <span>编目统计</span>
          </li>
          <li class="menu-item">
            <i class="icon-settings"></i>
            <span>系统设置</span>
          </li>
        </ul>
      </aside>

      <!-- 主内容区域 -->
      <main class="main-content">
        <div class="content-header">
          <h1>欢迎回来，{{ userInfo?.nickname || '编目员' }}</h1>
          <p>这是您的图书编目管理控制面板</p>
        </div>

        <!-- 数据概览卡片 -->
        <div class="stats-cards">
          <div class="stat-card">
            <div class="stat-icon bg-blue">📚</div>
            <div class="stat-content">
              <div class="stat-value">8,542</div>
              <div class="stat-label">已编目图书</div>
            </div>
            <div class="stat-change">+245</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-green">📝</div>
            <div class="stat-content">
              <div class="stat-value">36</div>
              <div class="stat-label">待编目图书</div>
            </div>
            <div class="stat-change">-12</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-purple">📊</div>
            <div class="stat-content">
              <div class="stat-value">98.7%</div>
              <div class="stat-label">编目完成率</div>
            </div>
            <div class="stat-change">+0.2%</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-orange">🏷️</div>
            <div class="stat-content">
              <div class="stat-value">42</div>
              <div class="stat-label">图书分类</div>
            </div>
            <div class="stat-change">+2</div>
          </div>
        </div>

        <!-- 最近编目的图书和待办事项 -->
        <div class="dashboard-sections">
          <div class="section">
            <div class="section-header">
              <h2>最近编目的图书</h2>
              <a href="#" class="view-all">查看全部</a>
            </div>
            <div class="book-list">
              <div class="book-item">
                <div class="book-cover">📘</div>
                <div class="book-info">
                  <div class="book-title">人工智能导论（第三版）</div>
                  <div class="book-meta">作者：李明 | 分类：计算机科学</div>
                  <div class="book-time">今天 10:30</div>
                </div>
                <button class="book-action">查看</button>
              </div>
              <div class="book-item">
                <div class="book-cover">📗</div>
                <div class="book-info">
                  <div class="book-title">数据结构与算法分析</div>
                  <div class="book-meta">作者：王强 | 分类：计算机科学</div>
                  <div class="book-time">今天 09:15</div>
                </div>
                <button class="book-action">查看</button>
              </div>
              <div class="book-item">
                <div class="book-cover">📙</div>
                <div class="book-info">
                  <div class="book-title">中国古代文学史</div>
                  <div class="book-meta">作者：张华 | 分类：文学</div>
                  <div class="book-time">昨天 16:45</div>
                </div>
                <button class="book-action">查看</button>
              </div>
            </div>
          </div>

          <div class="section">
            <div class="section-header">
              <h2>待编目图书</h2>
              <button class="process-btn">处理</button>
            </div>
            <div class="pending-list">
              <div class="pending-item">
                <div class="pending-checkbox"></div>
                <div class="pending-info">
                  <div class="pending-title">高等数学（下册）</div>
                  <div class="pending-meta">出版社：高等教育出版社</div>
                  <div class="pending-time">入库时间：2023-11-15</div>
                </div>
              </div>
              <div class="pending-item">
                <div class="pending-checkbox"></div>
                <div class="pending-info">
                  <div class="pending-title">现代物理学基础</div>
                  <div class="pending-meta">出版社：科学出版社</div>
                  <div class="pending-time">入库时间：2023-11-15</div>
                </div>
              </div>
              <div class="pending-item">
                <div class="pending-checkbox"></div>
                <div class="pending-info">
                  <div class="pending-title">经济学原理</div>
                  <div class="pending-meta">出版社：北京大学出版社</div>
                  <div class="pending-time">入库时间：2023-11-14</div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 编目工作量统计图表 -->
        <div class="section">
          <div class="section-header">
            <h2>编目工作量统计</h2>
            <div class="chart-filters">
              <button class="filter-btn active">本周</button>
              <button class="filter-btn">本月</button>
              <button class="filter-btn">本季度</button>
            </div>
          </div>
          <div class="chart-container">
            <div class="mock-chart">
              <div class="chart-bar" style="height: 35%;"></div>
              <div class="chart-bar" style="height: 65%;"></div>
              <div class="chart-bar" style="height: 45%;"></div>
              <div class="chart-bar" style="height: 75%;"></div>
              <div class="chart-bar" style="height: 85%;"></div>
              <div class="chart-bar" style="height: 60%;"></div>
              <div class="chart-bar" style="height: 50%;"></div>
            </div>
          </div>
        </div>
      </main>
    </div>
  </div>
</template>

<script>
export default {
  name: 'CatalogerDashboard',
  data() {
    return {
      userInfo: null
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
  background-color: #f8f9fa;
  overflow: hidden;
}

/* 导航栏样式 */
.navbar {
  height: 60px;
  background: linear-gradient(135deg, #3b82f6 0%, #1d4ed8 100%);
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
  width: 200px;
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
  background: #f8f9fa;
  color: #3b82f6;
}

.menu-item.active {
  background: #eff6ff;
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
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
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
  background: #eff6ff;
}

.stat-icon.bg-green {
  background: #ecfdf5;
}

.stat-icon.bg-purple {
  background: #f3e8ff;
}

.stat-icon.bg-orange {
  background: #fff7ed;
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
  color: #10b981;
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

/* 图书列表样式 */
.book-list {
  padding: 16px 20px;
}

.book-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.book-item:last-child {
  border-bottom: none;
}

.book-cover {
  font-size: 32px;
  width: 40px;
  text-align: center;
}

.book-info {
  flex: 1;
}

.book-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.book-meta {
  font-size: 13px;
  color: #666;
  margin-bottom: 4px;
}

.book-time {
  font-size: 12px;
  color: #999;
}

.book-action {
  padding: 6px 12px;
  background: #e0f2fe;
  color: #0369a1;
  border: none;
  border-radius: 6px;
  font-size: 12px;
  cursor: pointer;
}

/* 待编目列表样式 */
.pending-list {
  padding: 16px 20px;
}

.pending-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.pending-item:last-child {
  border-bottom: none;
}

.pending-checkbox {
  width: 16px;
  height: 16px;
  border: 1px solid #ddd;
  border-radius: 4px;
  flex-shrink: 0;
}

.pending-info {
  flex: 1;
}

.pending-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.pending-meta {
  font-size: 13px;
  color: #666;
  margin-bottom: 4px;
}

.pending-time {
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
  gap: 10px;
  padding-bottom: 20px;
}

.chart-bar {
  flex: 1;
  background: linear-gradient(180deg, #3b82f6 0%, #1d4ed8 100%);
  border-radius: 6px 6px 0 0;
  transition: height 0.5s ease;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .dashboard-sections {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .sidebar {
    width: 180px;
  }
  
  .stats-cards {
    grid-template-columns: repeat(2, 1fr);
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