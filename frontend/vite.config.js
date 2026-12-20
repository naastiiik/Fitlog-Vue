import vue from '@vitejs/plugin-vue'
import { defineConfig } from 'vite'

export default defineConfig({
    base: '/FitLog-Vue/',
    plugins: [vue()],
    server: {
        proxy: {
            '/api': {
                target: 'http://localhost:8080/fitlog-api',
                changeOrigin: true
            }
        }
    }
})
