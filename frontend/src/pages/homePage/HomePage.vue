<!-- src/pages/HomePage.vue -->

<script setup lang="ts">

import { ref, onMounted } from 'vue'

const token = ref('')

onMounted(() => {

  const savedToken =
    localStorage.getItem('token')

  if (savedToken) {
    token.value = savedToken
  }
})

function logout() {

  localStorage.removeItem('token')
  window.location.href = '/login'
}

</script>

<template>

  <div class="container">

    <div class="home-card">

      <h1>
        Home Page
      </h1>

      <p>
        Login Success
      </p>

      <div class="token-box">

        <h3>
          JWT Token
        </h3>

        <p>
          {{ token }}
        </p>

      </div>

      <button @click="logout">
        Logout
      </button>

    </div>

  </div>

</template>

<style scoped>

.container {

  width: 100%;
  min-height: 100vh;

  display: flex;
  justify-content: center;
  align-items: center;

  background-color: #f5f5f5;
}

.home-card {

  width: 500px;

  padding: 32px;

  border-radius: 12px;

  background-color: white;

  box-shadow:
    0 4px 12px
    rgba(0, 0, 0, 0.1);
}

h1 {

  margin-bottom: 16px;

  text-align: center;
}

.token-box {

  margin-top: 24px;
  margin-bottom: 24px;

  padding: 16px;

  border-radius: 8px;

  background-color: #f3f4f6;
}

.token-box p {

  word-break: break-all;

  font-size: 14px;
}

button {

  width: 100%;

  padding: 12px;

  border: none;
  border-radius: 8px;

  background-color: #ef4444;

  color: white;

  font-size: 16px;

  cursor: pointer;
}

</style>