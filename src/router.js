import Vue from 'vue'
import VueRouter from 'vue-router'
import request from './utils/request'

// 导入各角色页面
import Login from './components/Login.vue'
import SupplierDashboard from './components/SupplierDashboard.vue'
import CatalogerDashboard from './components/CatalogerDashboard.vue'
import CirculationDashboard from './components/CirculationDashboard.vue'
import AdminDashboard from './components/AdminDashboard.vue'
import ReaderDashboard from './components/ReaderDashboard.vue'
import NotFound from './components/NotFound.vue'

Vue.use(VueRouter)

// 路由配置
const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: {
      requiresAuth: false
    }
  },
  // 供应商角色路由
  {
    path: '/supplier',
    name: 'SupplierDashboard',
    component: SupplierDashboard,
    meta: {
      requiresAuth: true,
      roles: ['图书馆供应商', '图书供应商']
    }
  },
  // 编目员角色路由
  {
    path: '/cataloger',
    name: 'CatalogerDashboard',
    component: CatalogerDashboard,
    meta: {
      requiresAuth: true,
      roles: ['图书馆图书编目员', '图书编目员']
    }
  },
  // 借阅部员工角色路由
  {
    path: '/circulation',
    name: 'CirculationDashboard',
    component: CirculationDashboard,
    meta: {
      requiresAuth: true,
      roles: ['图书馆借阅部员工', '借阅部员工']
    }
  },
  // 管理员角色路由
  {
    path: '/admin',
    name: 'AdminDashboard',
    component: AdminDashboard,
    meta: {
      requiresAuth: true,
      roles: ['管理员']
    }
  },
  {
    path: '/reader',
    name: 'ReaderDashboard',
    component: ReaderDashboard,
    meta: {
      requiresAuth: true,
      roles: ['读者用戶']
    }
  },
  // 默认路由和404
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '*',
    component: NotFound
  }
]

const router = new VueRouter({
  mode: 'hash',
  routes
})

// 路由守卫
router.beforeEach(async (to, from, next) => {
  const token = localStorage.getItem('token')
  let userInfo = null
  
  try {
    // 尝试解析用户信息
    const userInfoStr = localStorage.getItem('userInfo')
    if (userInfoStr) {
      userInfo = JSON.parse(userInfoStr)
    }
  } catch (error) {
    console.error('解析用户信息失败:', error)
  }

  // 不需要认证的页面
  if (!to.meta.requiresAuth) {
    if (token && to.path === '/login') {
      // 如果已登录且尝试访问登录页，则重定向到对应的角色首页
      if (userInfo && userInfo.role) {
        redirectToRoleHome(userInfo.role)
      } else {
        // 刷新用户信息
        try {
          const response = await request.get('/api/user/current')
          if (response.data.success && response.data.user) {
            localStorage.setItem('userInfo', JSON.stringify(response.data.user))
            redirectToRoleHome(response.data.user.role)
          } else {
            next()
          }
        } catch (error) {
          localStorage.removeItem('token')
          localStorage.removeItem('userInfo')
          next()
        }
      }
    } else {
      next()
    }
    return
  }

  // 需要认证的页面
  if (!token) {
    next('/login')
    return
  }

  // 验证用户角色权限
  if (to.meta.roles && userInfo && userInfo.role) {
    if (to.meta.roles.includes(userInfo.role.roleName)) {
      next()
    } else {
      // 角色不匹配，重定向到对应的角色首页
      redirectToRoleHome(userInfo.role)
    }
  } else {
    // 刷新用户信息
    try {
      const response = await request.get('/api/user/current')
      if (response.data.success && response.data.user) {
        localStorage.setItem('userInfo', JSON.stringify(response.data.user))
        
        // 再次检查角色权限
        if (to.meta.roles && to.meta.roles.includes(response.data.user.role.roleName)) {
          next()
        } else {
          redirectToRoleHome(response.data.user.role)
        }
      } else {
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        next('/login')
      }
    } catch (error) {
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      next('/login')
    }
  }
})

// 根据角色重定向到对应的首页
function redirectToRoleHome(role) {
  if (!role) {
    router.push('/login')
    return
  }
  
  switch (role.roleName) {
    case '图书馆供应商':
    case '图书供应商':
      router.push('/supplier')
      break
    case '图书馆图书编目员':
    case '图书编目员':
      router.push('/cataloger')
      break
    case '图书馆借阅部员工':
    case '借阅部员工':
      router.push('/circulation')
      break
    case '管理员':
      router.push('/admin')
      break
    case '读者':
      router.push('/reader')
      break
    default:
      router.push('/login')
  }
}

export default router