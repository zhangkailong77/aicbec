/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{vue,js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      animation: {
        // 创建 animate-aurora 工具类
        'aurora': 'aurora 60s linear infinite',
      },
      keyframes: {
        aurora: {
          '0%': {
            'background-position': '50% 50%, 50% 50%',
          },
          '100%': {
            'background-position': '350% 50%, 350% 50%',
          },
        },
      },
    },
  },
  plugins: [],
}