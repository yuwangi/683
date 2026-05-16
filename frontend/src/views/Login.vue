<template>
  <div class="min-h-screen flex items-center justify-center bg-gradient-to-br from-indigo-500 via-purple-500 to-pink-500">
    <div class="bg-white p-8 rounded-xl shadow-2xl w-full max-w-md transform transition-all hover:scale-105 duration-300">
      <h2 class="text-3xl font-bold mb-6 text-center text-gray-800 bg-clip-text text-transparent bg-gradient-to-r from-indigo-600 to-purple-600">数据分析平台</h2>
      
      <form @submit.prevent="handleLogin" class="space-y-6">
        <div>
          <label class="block text-gray-700 text-sm font-semibold mb-2" for="username">账号</label>
          <input 
            v-model="username"
            class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-purple-500 focus:border-transparent transition duration-200"
            id="username" 
            type="text" 
            placeholder="请输入账号"
          >
        </div>
        
        <div>
          <label class="block text-gray-700 text-sm font-semibold mb-2" for="password">密码</label>
          <input 
            v-model="password"
            class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:outline-none focus:ring-2 focus:ring-purple-500 focus:border-transparent transition duration-200"
            id="password" 
            type="password" 
            placeholder="请输入密码"
          >
        </div>

        <button 
          type="submit"
          class="w-full bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-700 hover:to-purple-700 text-white font-bold py-3 px-4 rounded-lg shadow-md transform active:scale-95 transition-all duration-200"
        >
          登录
        </button>
      </form>

      <div class="mt-6 text-center text-sm text-gray-500 bg-gray-50 py-2 rounded-lg border border-gray-100">
        <p>默认账号: <span class="font-mono font-bold text-indigo-600">admin</span></p>
        <p>默认密码: <span class="font-mono font-bold text-indigo-600">123456</span></p>
      </div>
      
      <div v-if="errorMessage" class="mt-4 p-3 bg-red-100 border border-red-200 text-red-600 rounded-lg text-sm text-center animate-pulse">
        {{ errorMessage }}
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router = useRouter()
const username = ref('admin')
const password = ref('123456')
const errorMessage = ref('')

const handleLogin = async () => {
  try {
    const response = await axios.post('/api/login', {
      username: username.value,
      password: password.value
    })
    
    if (response.status === 200) {
      router.push('/dashboard')
    }
  } catch (error) {
    if (error.response) {
       errorMessage.value = error.response.data || '登录失败，请检查账号密码'
    } else {
       errorMessage.value = '服务器连接失败'
    }
  }
}
</script>
