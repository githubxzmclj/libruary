<template>
  <div class="login-container">
    <div class="login-form-wrapper">
      <div class="login-header">
        <h2>邻阅图书馆图书信息管理系统</h2>
        <p>请登录您的账户</p>
      </div>
      
      <form @submit.prevent="handleLogin" class="login-form">
        <div class="form-group">
          <label for="username">用户名</label>
          <input
            type="text"
            id="username"
            v-model="form.username"
            placeholder="请输入用户名"
            required
            class="form-input"
          />
        </div>
        
        <div class="form-group">
          <label for="password">密码</label>
          <input
            type="password"
            id="password"
            v-model="form.password"
            placeholder="请输入密码"
            required
            class="form-input"
          />
        </div>
        
        <div class="form-options">
          <label class="checkbox-label">
            <input type="checkbox" v-model="form.remember" />
            记住我
          </label>
          <a href="#" class="forgot-password">忘记密码？</a>
        </div>
        
        <button type="submit" class="login-button" :disabled="isLoading">
          {{ isLoading ? '登录中...' : '登录' }}
        </button>
        
        <div v-if="error" class="error-message">{{ error }}</div>
      </form>
    </div>
  </div>
</template>

<script>
import request from '../utils/request'

export default {
  name: 'Login',
  data() {
    return {
      form: {
        username: '',
        password: '',
        remember: false
      },
      isLoading: false,
      error: ''
    }
  },
  methods: {
    async handleLogin() {
      // 简单的表单验证
      if (!this.form.username || !this.form.password) {
        this.error = '请填写完整的用户名和密码'
        return
      }
      
      this.isLoading = true
      this.error = ''
      
      try {
        // 使用axios发送真实的登录请求
        const response = await request.post('/api/user/login', {
          username: this.form.username,
          password: this.form.password,
          remember: this.form.remember
        })
        
        // 登录成功处理
          if (response.data.success) {
            // 存储token和用户信息
            if (response.data.token) {
              localStorage.setItem('token', response.data.token)
            }
            
            if (response.data.user) {
              localStorage.setItem('userInfo', JSON.stringify(response.data.user))
              
              // 根据用户角色跳转到对应的页面
              if (response.data.user.role) {
                switch (response.data.user.role.roleName) {
                  case '图书馆供应商':
                  case '图书供应商':
                    this.$router.push('/supplier')
                    break
                  case '图书馆图书编目员':
                  case '图书编目员':
                    this.$router.push('/cataloger')
                    break
                  case '图书馆借阅部员工':
                  case '借阅部员工':
                    this.$router.push('/circulation')
                    break
                  case '读者':
                    this.$router.push('/reader')
                    break
                  default:
                    alert('未知角色，请联系管理员')
                }
              }
            } else {
              // 获取当前用户信息
              try {
                const userResponse = await request.get('/api/user/current')
                if (userResponse.data.success && userResponse.data.user) {
                  localStorage.setItem('userInfo', JSON.stringify(userResponse.data.user))
                  
                  // 根据用户角色跳转到对应的页面
                  if (userResponse.data.user.role) {
                    switch (userResponse.data.user.role.roleName) {
                      case '图书馆供应商':
                      case '图书供应商':
                        this.$router.push('/supplier')
                        break
                      case '图书馆图书编目员':
                      case '图书编目员':
                        this.$router.push('/cataloger')
                        break
                      case '图书馆借阅部员工':
                      case '借阅部员工':
                        this.$router.push('/circulation')
                        break
                      case '读者':
                        this.$router.push('/reader')
                        break
                      default:
                        alert('未知角色，请联系管理员')
                    }
                  }
                }
              } catch (error) {
                console.error('获取用户信息失败：', error)
                alert('登录成功，但获取用户信息失败')
              }
            }
            
            console.log('登录成功，用户名：', this.form.username)
        } else {
          this.error = response.data.message || '登录失败'
        }
      } catch (error) {
        // 网络错误或服务器错误处理
        this.error = error.response?.data?.message || '网络错误，请稍后再试'
        console.error('登录请求失败：', error)
      } finally {
        this.isLoading = false
      }
    }
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 100%;
  height: 100vh;
  /* 使用更符合图书馆主题的背景图片，展示书架和书籍的场景 */
  background-image: linear-gradient(rgba(0, 0, 0, 0.5), rgba(0, 0, 0, 0.7)), url('https://images.unsplash.com/photo-1507842217343-583bb7270b66?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=2074&q=80');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  margin: 0;
  padding: 0;
  overflow: hidden;
}

.login-form-wrapper {
  background: white;
  border-radius: 10px;
  padding: 25px;
  width: 100%;
  max-width: 350px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}

.login-header {
  text-align: center;
  margin-bottom: 20px;
}

.login-header h2 {
  margin: 0 0 10px 0;
  color: #333;
  font-size: 20px;
}

.login-header p {
  margin: 0;
  color: #666;
  font-size: 13px;
}

.login-form {
  display: flex;
  flex-direction: column;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 6px;
  color: #555;
  font-weight: 500;
  font-size: 13px;
}

.form-input {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  transition: border-color 0.3s ease;
  box-sizing: border-box;
}

.form-input:focus {
  outline: none;
  border-color: #667eea;
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.checkbox-label {
  display: flex;
  align-items: center;
  cursor: pointer;
  color: #666;
  font-size: 12px;
}

.checkbox-label input {
  margin-right: 6px;
}

.forgot-password {
  color: #667eea;
  text-decoration: none;
  font-size: 12px;
  transition: color 0.3s ease;
}

.forgot-password:hover {
  color: #764ba2;
}

.login-button {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
}

.login-button:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.3);
}

.login-button:active:not(:disabled) {
  transform: translateY(0);
}

.login-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.error-message {
  color: #e74c3c;
  text-align: center;
  margin-top: 10px;
  font-size: 12px;
}

/* 响应式设计 */
@media (max-width: 500px) {
  .login-form-wrapper {
    padding: 20px 15px;
  }
}
</style>