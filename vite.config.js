import { defineConfig } from 'vite'
import vue2 from '@vitejs/plugin-vue2'
import { fileURLToPath } from 'node:url'

// https://vitejs.dev/config/
export default defineConfig({
  build: {
    target: 'es2022', // 使用更高版本的JavaScript以支持现代特性
    minify: false, // 暂时禁用压缩以避免转换问题
  },
  plugins: [
    vue2()
  ],
  server: {
    proxy: {
      // 配置代理，将/api请求转发到后端服务器
      '/api': {
        target: 'http://localhost:8080', // 后端服务器地址
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  },
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  }
})