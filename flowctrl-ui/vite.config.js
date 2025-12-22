import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// Vite config with proxy to Spring Boot backend on localhost:8080
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/workflows': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false,
      },
      '/hello': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false,
      }
    }
  }
})
