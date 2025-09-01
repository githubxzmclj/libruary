<template>
  <div class="dashboard">
    <!-- 顶部导航栏 -->
    <nav class="navbar">
      <div class="navbar-brand">
        <span class="logo">邻阅图书馆</span>
        <span class="subtitle">借阅管理系统</span>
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
            <i class="icon-borrow"></i>
            <span>借阅管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-return"></i>
            <span>归还管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-overdue"></i>
            <span>逾期管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-user"></i>
            <span>读者管理</span>
          </li>
          <li class="menu-item">
            <i class="icon-report"></i>
            <span>借阅统计</span>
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
          <h1>欢迎回来，{{ userInfo?.nickname || '借阅部员工' }}</h1>
          <p>这是您的借阅管理控制面板</p>
        </div>

        <!-- 数据概览卡片 -->
        <div class="stats-cards">
          <div class="stat-card">
            <div class="stat-icon bg-blue">📚</div>
            <div class="stat-content">
              <div class="stat-value">1,256</div>
              <div class="stat-label">今日借阅</div>
            </div>
            <div class="stat-change">+12%</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-green">✅</div>
            <div class="stat-content">
              <div class="stat-value">982</div>
              <div class="stat-label">今日归还</div>
            </div>
            <div class="stat-change">+8%</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-red">⚠️</div>
            <div class="stat-content">
              <div class="stat-value">56</div>
              <div class="stat-label">逾期未还</div>
            </div>
            <div class="stat-change">-3%</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-orange">👥</div>
            <div class="stat-content">
              <div class="stat-value">124</div>
              <div class="stat-label">当前读者</div>
            </div>
            <div class="stat-change">+24</div>
          </div>
        </div>

        <!-- 最近借阅活动和待处理事项 -->
        <div class="dashboard-sections">
          <div class="section">
            <div class="section-header">
              <h2>最近借阅活动</h2>
              <a href="#" class="view-all">查看全部</a>
            </div>
            <div class="activity-list">
              <div class="activity-item">
                <div class="activity-icon borrow">📤</div>
                <div class="activity-content">
                  <div class="activity-title">图书借阅</div>
                  <div class="activity-desc">张三借走了《计算机网络》</div>
                  <div class="activity-time">10分钟前</div>
                </div>
              </div>
              <div class="activity-item">
                <div class="activity-icon return">📥</div>
                <div class="activity-content">
                  <div class="activity-title">图书归还</div>
                  <div class="activity-desc">李四归还了《数据结构》</div>
                  <div class="activity-time">30分钟前</div>
                </div>
              </div>
              <div class="activity-item">
                <div class="activity-icon overdue">⚠️</div>
                <div class="activity-content">
                  <div class="activity-title">逾期提醒</div>
                  <div class="activity-desc">王五的《高等数学》已逾期3天</div>
                  <div class="activity-time">2小时前</div>
                </div>
              </div>
            </div>
          </div>

          <div class="section">
            <div class="section-header">
              <h2>待处理事项</h2>
              <button class="process-btn">处理</button>
            </div>
            <div class="todo-list">
              <div class="todo-item">
                <input type="checkbox" v-model="todo1" class="todo-checkbox">
                <span class="todo-text" :class="{ completed: todo1 }">处理逾期图书通知 #56</span>
                <span class="todo-time">今天 14:00</span>
              </div>
              <div class="todo-item">
                <input type="checkbox" v-model="todo2" class="todo-checkbox">
                <span class="todo-text" :class="{ completed: todo2 }">整理归还图书上架</span>
                <span class="todo-time">今天 15:30</span>
              </div>
              <div class="todo-item">
                <input type="checkbox" v-model="todo3" class="todo-checkbox">
                <span class="todo-text" :class="{ completed: todo3 }">更新读者卡信息</span>
                <span class="todo-time">明天 10:00</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 借阅趋势图表 -->
        <div class="section">
          <div class="section-header">
            <h2>借阅趋势分析</h2>
            <div class="chart-filters">
              <button class="filter-btn active">本周</button>
              <button class="filter-btn">本月</button>
              <button class="filter-btn">本季度</button>
            </div>
          </div>
          <div class="chart-container">
            <div class="mock-chart">
              <div class="chart-bar borrow-bar" style="height: 65%;"></div>
              <div class="chart-bar borrow-bar" style="height: 72%;"></div>
              <div class="chart-bar borrow-bar" style="height: 58%;"></div>
              <div class="chart-bar borrow-bar" style="height: 80%;"></div>
              <div class="chart-bar borrow-bar" style="height: 85%;"></div>
              <div class="chart-bar borrow-bar" style="height: 78%;"></div>
              <div class="chart-bar borrow-bar" style="height: 90%;"></div>
            </div>
          </div>
        </div>

        <!-- 热门借阅图书 -->
        <div class="section">
          <div class="section-header">
            <h2>热门借阅图书</h2>
            <a href="#" class="view-all">查看全部</a>
          </div>
          <div class="hot-books">
            <div class="hot-book-item">
              <div class="book-rank">1</div>
              <div class="book-cover">📘</div>
              <div class="book-info">
                <div class="book-title">人工智能导论</div>
                <div class="book-borrows">借阅次数：128</div>
              </div>
            </div>
            <div class="hot-book-item">
              <div class="book-rank">2</div>
              <div class="book-cover">📗</div>
              <div class="book-info">
                <div class="book-title">深度学习实战</div>
                <div class="book-borrows">借阅次数：116</div>
              </div>
            </div>
            <div class="hot-book-item">
              <div class="book-rank">3</div>
              <div class="book-cover">📙</div>
              <div class="book-info">
                <div class="book-title">数据结构与算法分析</div>
                <div class="book-borrows">借阅次数：98</div>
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
  name: 'CirculationDashboard',
  data() {
    return {
      userInfo: null,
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
  background: linear-gradient(135deg, #10b981 0%, #059669 100%);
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
  background: #f5f7fa;
  color: #10b981;
}

.menu-item.active {
  background: #d1fae5;
  color: #10b981;
  border-left: 3px solid #10b981;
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
  background: #dbeafe;
}

.stat-icon.bg-green {
  background: #dcfce7;
}

.stat-icon.bg-red {
  background: #fee2e2;
}

.stat-icon.bg-orange {
  background: #ffedd5;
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
  color: #10b981;
  text-decoration: none;
}

.process-btn {
  padding: 4px 12px;
  background: #10b981;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 12px;
  cursor: pointer;
}

/* 活动列表样式 */
.activity-list {
  padding: 16px 20px;
}

.activity-item {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.activity-item:last-child {
  border-bottom: none;
}

.activity-icon {
  font-size: 16px;
  margin-top: 2px;
}

.activity-icon.borrow {
  color: #3b82f6;
}

.activity-icon.return {
  color: #10b981;
}

.activity-icon.overdue {
  color: #ef4444;
}

.activity-content {
  flex: 1;
}

.activity-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.activity-desc {
  font-size: 13px;
  color: #666;
  margin-bottom: 4px;
}

.activity-time {
  font-size: 12px;
  color: #999;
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
  background: #10b981;
  color: white;
  border-color: #10b981;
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
  border-radius: 6px 6px 0 0;
  transition: height 0.5s ease;
}

.borrow-bar {
  background: linear-gradient(180deg, #10b981 0%, #059669 100%);
}

/* 热门图书样式 */
.hot-books {
  padding: 16px 20px;
}

.hot-book-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.hot-book-item:last-child {
  border-bottom: none;
}

.book-rank {
  width: 24px;
  height: 24px;
  background: #10b981;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 600;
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

.book-borrows {
  font-size: 12px;
  color: #666;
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