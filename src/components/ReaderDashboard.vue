<template>
  <div class="reader-dashboard">
    <!-- 顶部导航栏 -->
    <nav class="navbar">
      <div class="navbar-brand">
        <span class="logo">邻阅图书馆</span>
        <span class="subtitle">读者中心</span>
      </div>
      <div class="navbar-user">
        <span class="username">{{ userInfo?.nickname || userInfo?.username }}</span>
        <button class="logout-btn" @click="handleLogout">退出登录</button>
      </div>
    </nav>

    <!-- 侧边栏导航 -->
    <div class="dashboard-container">
      <aside class="sidebar">
        <ul class="menu">
          <li class="menu-item active">
            <i class="icon-home"></i>
            <span>个人中心</span>
          </li>
          <li class="menu-item">
            <i class="icon-book-search"></i>
            <span>图书检索</span>
          </li>
          <li class="menu-item">
            <i class="icon-borrowed-books"></i>
            <span>我的借阅</span>
          </li>
          <li class="menu-item">
            <i class="icon-reservations"></i>
            <span>我的预约</span>
          </li>
          <li class="menu-item">
            <i class="icon-recommendations"></i>
            <span>图书推荐</span>
          </li>
          <li class="menu-item">
            <i class="icon-history"></i>
            <span>借阅历史</span>
          </li>
          <li class="menu-item">
            <i class="icon-settings"></i>
            <span>账户设置</span>
          </li>
        </ul>
      </aside>

      <!-- 主内容区域 -->
      <main class="main-content">
        <div class="content-header">
          <h1>欢迎回来，{{ userInfo?.nickname || userInfo?.username || '读者' }}</h1>
          <p>这是您的个人读者中心</p>
        </div>

        <!-- 读者数据概览卡片 -->
        <div class="stats-cards">
          <div class="stat-card">
            <div class="stat-icon bg-blue">📚</div>
            <div class="stat-content">
              <div class="stat-value">{{ borrowedBooks }}</div>
              <div class="stat-label">当前借阅</div>
            </div>
            <div class="stat-change">可借 {{ maxBorrow - borrowedBooks }}</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-green">✅</div>
            <div class="stat-content">
              <div class="stat-value">{{ overdueBooks }}</div>
              <div class="stat-label">逾期未还</div>
            </div>
            <div class="stat-change">{{ overdueDays }}天</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-purple">📋</div>
            <div class="stat-content">
              <div class="stat-value">{{ reservations }}</div>
              <div class="stat-label">当前预约</div>
            </div>
            <div class="stat-change">处理中</div>
          </div>
          <div class="stat-card">
            <div class="stat-icon bg-orange">🎯</div>
            <div class="stat-content">
              <div class="stat-value">{{ readingGoalProgress }}%</div>
              <div class="stat-label">阅读目标</div>
            </div>
            <div class="stat-change">剩余 {{ daysLeft }}天</div>
          </div>
        </div>

        <!-- 最近借阅和到期提醒 -->
        <div class="dashboard-sections">
          <div class="section">
            <div class="section-header">
              <h2>最近借阅</h2>
              <a href="#" class="view-all">查看全部</a>
            </div>
            <div class="recent-borrows">
              <div class="book-item" v-for="book in recentBooks" :key="book.id">
                <div class="book-cover">{{ book.icon }}</div>
                <div class="book-info">
                  <div class="book-title">{{ book.title }}</div>
                  <div class="book-author">{{ book.author }}</div>
                  <div class="book-borrow-date">借阅于 {{ book.borrowDate }}</div>
                </div>
                <div class="book-status" :class="book.statusClass">
                  {{ book.status }}
                </div>
              </div>
            </div>
          </div>

          <div class="section">
            <div class="section-header">
              <h2>到期提醒</h2>
              <a href="#" class="renew-btn">一键续借</a>
            </div>
            <div class="due-reminders">
              <div class="due-item" v-for="due in dueBooks" :key="due.id">
                <div class="due-cover">{{ due.icon }}</div>
                <div class="due-info">
                  <div class="due-title">{{ due.title }}</div>
                  <div class="due-date">到期日：{{ due.dueDate }}</div>
                </div>
                <div class="due-days" :class="due.daysClass">
                  {{ due.daysLeft }}
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 推荐图书 -->
        <div class="section">
          <div class="section-header">
            <h2>为您推荐</h2>
            <div class="recommendation-filters">
              <button class="filter-btn active">热门</button>
              <button class="filter-btn">最新</button>
              <button class="filter-btn">分类</button>
            </div>
          </div>
          <div class="recommendations">
            <div class="recommended-book" v-for="book in recommendedBooks" :key="book.id">
              <div class="rec-book-cover">{{ book.icon }}</div>
              <div class="rec-book-info">
                <div class="rec-book-title">{{ book.title }}</div>
                <div class="rec-book-author">{{ book.author }}</div>
                <div class="rec-book-category">{{ book.category }}</div>
                <div class="rec-book-availability">{{ book.available ? '可借' : '已借出' }}</div>
              </div>
              <button class="reserve-btn" :disabled="!book.available">
                {{ book.available ? '预约' : '已借出' }}
              </button>
            </div>
          </div>
        </div>
      </main>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ReaderDashboard',
  data() {
    return {
      userInfo: null,
      borrowedBooks: 3,
      maxBorrow: 5,
      overdueBooks: 1,
      overdueDays: 2,
      reservations: 2,
      readingGoalProgress: 65,
      daysLeft: 15,
      recentBooks: [
        {
          id: 1,
          icon: '📘',
          title: '人工智能导论',
          author: '斯图尔特·罗素',
          borrowDate: '2023-06-01',
          status: '阅读中',
          statusClass: 'status-reading'
        },
        {
          id: 2,
          icon: '📗',
          title: '深度学习实战',
          author: '伊恩·古德费洛',
          borrowDate: '2023-06-05',
          status: '阅读中',
          statusClass: 'status-reading'
        },
        {
          id: 3,
          icon: '📙',
          title: '数据结构与算法分析',
          author: '马克·艾伦·韦斯',
          borrowDate: '2023-05-28',
          status: '已逾期',
          statusClass: 'status-overdue'
        }
      ],
      dueBooks: [
        {
          id: 1,
          icon: '📙',
          title: '数据结构与算法分析',
          dueDate: '2023-06-15',
          daysLeft: '已逾期2天',
          daysClass: 'days-overdue'
        },
        {
          id: 2,
          icon: '📘',
          title: '人工智能导论',
          dueDate: '2023-06-25',
          daysLeft: '剩余10天',
          daysClass: 'days-normal'
        },
        {
          id: 3,
          icon: '📗',
          title: '深度学习实战',
          dueDate: '2023-06-30',
          daysLeft: '剩余15天',
          daysClass: 'days-normal'
        }
      ],
      recommendedBooks: [
        {
          id: 1,
          icon: '📚',
          title: '机器学习实战',
          author: '彼得·哈灵顿',
          category: '计算机科学',
          available: true
        },
        {
          id: 2,
          icon: '📖',
          title: 'Python数据科学手册',
          author: '贾斯汀·门德斯',
          category: '计算机科学',
          available: true
        },
        {
          id: 3,
          icon: '🔍',
          title: '模式识别与机器学习',
          author: '克里斯托弗·毕晓普',
          category: '计算机科学',
          available: false
        },
        {
          id: 4,
          icon: '💻',
          title: '计算理论导论',
          author: '迈克尔·西普塞',
          category: '计算机科学',
          available: true
        }
      ]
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
.reader-dashboard {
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
  background: linear-gradient(135deg, #8b5cf6 0%, #7c3aed 100%);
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
  color: #8b5cf6;
}

.menu-item.active {
  background: #f3e8ff;
  color: #8b5cf6;
  border-left: 3px solid #8b5cf6;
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

.stat-icon.bg-purple {
  background: #f3e8ff;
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
  color: #8b5cf6;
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
  color: #8b5cf6;
  text-decoration: none;
}

.renew-btn {
  padding: 4px 12px;
  background: #8b5cf6;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 12px;
  cursor: pointer;
}

/* 最近借阅列表样式 */
.recent-borrows {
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

.book-author {
  font-size: 12px;
  color: #666;
  margin-bottom: 4px;
}

.book-borrow-date {
  font-size: 11px;
  color: #999;
}

.book-status {
  font-size: 12px;
  font-weight: 600;
  padding: 4px 8px;
  border-radius: 4px;
}

.status-reading {
  background: #dbeafe;
  color: #3b82f6;
}

.status-overdue {
  background: #fee2e2;
  color: #ef4444;
}

/* 到期提醒样式 */
.due-reminders {
  padding: 16px 20px;
}

.due-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.due-item:last-child {
  border-bottom: none;
}

.due-cover {
  font-size: 32px;
  width: 40px;
  text-align: center;
}

.due-info {
  flex: 1;
}

.due-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.due-date {
  font-size: 12px;
  color: #666;
}

.due-days {
  font-size: 12px;
  font-weight: 600;
}

.days-normal {
  color: #666;
}

.days-overdue {
  color: #ef4444;
}

/* 推荐图书样式 */
.recommendation-filters {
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
  background: #8b5cf6;
  color: white;
  border-color: #8b5cf6;
}

.recommendations {
  padding: 16px 20px;
}

.recommended-book {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.recommended-book:last-child {
  border-bottom: none;
}

.rec-book-cover {
  font-size: 32px;
  width: 40px;
  text-align: center;
}

.rec-book-info {
  flex: 1;
}

.rec-book-title {
  font-size: 14px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.rec-book-author {
  font-size: 12px;
  color: #666;
  margin-bottom: 4px;
}

.rec-book-category {
  font-size: 11px;
  color: #999;
  margin-bottom: 4px;
}

.rec-book-availability {
  font-size: 11px;
  color: #10b981;
}

.reserve-btn {
  padding: 6px 16px;
  background: #8b5cf6;
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.reserve-btn:hover:not(:disabled) {
  background: #7c3aed;
  transform: translateY(-1px);
}

.reserve-btn:disabled {
  background: #d1d5db;
  cursor: not-allowed;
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