import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  server: {
    // During npm run dev, forward /api requests to the local backend
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
