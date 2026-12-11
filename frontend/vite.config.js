import { defineConfig, loadEnv } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig(({ mode }) => {
  const entorno = loadEnv(mode, process.cwd(), '');
  return {
    plugins: [react()],
    server: {
      port: 5109,
      proxy: {
        '/api': entorno.VITE_API_IDENTIDAD ?? 'http://localhost:8109',
      },
    },
  };
});
