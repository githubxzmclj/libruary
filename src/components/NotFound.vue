<template>
  <div class="not-found-container">
    <div class="not-found-content">
      <div class="error-code">404</div>
      <div class="error-message">页面不存在</div>
      <p class="error-description">
        您访问的页面可能已被删除、移动或暂时不可用
      </p>
      <button class="back-home-btn" @click="goBackHome">
        返回首页
      </button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'NotFound',
  methods: {
    goBackHome() {
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.not-found-container {
  width: 100%;
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f8fafc;
  background-image: 
    radial-gradient(circle at 10% 20%, rgba(100, 100, 100, 0.03) 0%, transparent 20%),
    radial-gradient(circle at 90% 30%, rgba(100, 100, 100, 0.03) 0%, transparent 20%),
    radial-gradient(circle at 50% 70%, rgba(100, 100, 100, 0.03) 0%, transparent 20%);
}

.not-found-content {
  text-align: center;
  padding: 40px;
  background: white;
  border-radius: 16px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
  max-width: 500px;
  width: 90%;
  animation: fadeIn 0.5s ease-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.error-code {
  font-size: 8rem;
  font-weight: 900;
  color: #3b82f6;
  line-height: 1;
  margin-bottom: 20px;
  text-shadow: 0 4px 8px rgba(59, 130, 246, 0.15);
  position: relative;
}

.error-code::before {
  content: '';
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 200px;
  height: 200px;
  background: rgba(59, 130, 246, 0.1);
  border-radius: 50%;
  z-index: -1;
}

.error-message {
  font-size: 2rem;
  font-weight: 700;
  color: #1f2937;
  margin-bottom: 16px;
}

.error-description {
  font-size: 1rem;
  color: #6b7280;
  margin-bottom: 32px;
  line-height: 1.6;
}

.back-home-btn {
  padding: 12px 32px;
  background: linear-gradient(135deg, #3b82f6 0%, #2563eb 100%);
  color: white;
  border: none;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}

.back-home-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(59, 130, 246, 0.4);
}

.back-home-btn:active {
  transform: translateY(0);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .not-found-content {
    padding: 30px;
  }
  
  .error-code {
    font-size: 6rem;
  }
  
  .error-message {
    font-size: 1.5rem;
  }
}

@media (max-width: 480px) {
  .not-found-content {
    padding: 20px;
  }
  
  .error-code {
    font-size: 4rem;
  }
  
  .error-message {
    font-size: 1.25rem;
  }
  
  .back-home-btn {
    padding: 10px 24px;
    font-size: 0.875rem;
  }
}
</style>