<script setup lang="ts">

import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { sendCodeApi, loginApi } from '../../api/authApi'
import { computed } from 'vue'

const router = useRouter()

const mail = ref('')
const code = ref('')

const loading = ref(false)

const errorMessage = ref('')
const successMessage = ref('')

const canSendCode = computed(() => {
    return !emailError.value
        && mail.value.length > 0
})

const emailError = computed(() => {
    if (!mail.value) {
        return ''
    }

    const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
    if (!regex.test(mail.value)) {
        return '請輸入合法的 Email 格式'
    }

    return ''
})

async function sendCode() {

    errorMessage.value = ''
    successMessage.value = ''

    if (!mail.value) {
        errorMessage.value = '請輸入電子郵件'
        return
    }

    if (!isValidEmail(mail.value)) {
        errorMessage.value = '電子郵件格式錯誤'
        return
    }

    try {

        loading.value = true

        const rsp = await sendCodeApi({
            email: mail.value
        })

        if (rsp.code !== 200) {
            errorMessage.value = rsp.message;
            return 
        }

        successMessage.value = '驗證碼已送出'

    } catch (error: any) {
        console.error(error)
        errorMessage.value = error.response?.data?.message ?? '驗證碼發送失敗'

    } finally {
        loading.value = false
    }
}

async function login() {
    if (!mail.value) {
        errorMessage.value = '請輸入手機號碼'
        return
    }

    if (!code.value) {
        errorMessage.value = '請輸入驗證碼'
        return
    }

    try {

        loading.value = true

        const response = await loginApi({ email: mail.value, code: code.value })
        const token = response.data.token
        localStorage.setItem('token', token)

        successMessage.value = '登入成功'
        router.push('/home')

    } catch (error) {
        console.error(error)
        errorMessage.value = '登入失敗'

    } finally {
        loading.value = false
    }
}

function isValidEmail(email: string): boolean {
    const regex =
        /^[^\s@]+@[^\s@]+\.[^\s@]+$/
    return regex.test(email)
}


</script>

<template>

    <div class="container">

        <div class="login-card">

            <h1>SMS Login</h1>

            <p v-if="errorMessage" class="error">
                {{ errorMessage }}
            </p>

            <p v-if="successMessage" class="success">
                {{ successMessage }}
            </p>

            <div class="form-group">

                <label>
                    Email Address
                </label>

                <input v-model="mail" type="email" placeholder="Enter email address" />

                <p v-if="emailError" class="field-error">
                    {{ emailError }}
                </p>

            </div>

            <button class="send-btn" @click="sendCode" :disabled="loading || !canSendCode">
                Send Code
            </button>

            <div class="form-group">

                <label>
                    Otp Code
                </label>

                <input v-model="code" placeholder="Enter otp code" />

            </div>

            <button class="login-btn" @click="login" :disabled="loading">
                {{
                    loading
                        ? 'Loading...'
                        : 'Login'
                }}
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

.login-card {

    width: 400px;

    padding: 32px;

    border-radius: 12px;

    background-color: white;

    box-shadow:
        0 4px 12px rgba(0, 0, 0, 0.1);
}

h1 {

    margin-bottom: 24px;

    text-align: center;
}

.form-group {

    display: flex;
    flex-direction: column;

    margin-bottom: 16px;
}

label {

    margin-bottom: 8px;

    font-weight: bold;
}

input {

    padding: 12px;

    border: 1px solid #ccc;
    border-radius: 8px;

    font-size: 16px;
}

button {

    width: 100%;

    padding: 12px;

    border: none;
    border-radius: 8px;

    font-size: 16px;

    cursor: pointer;
}

.send-btn {

    margin-bottom: 20px;

    background-color: #4f46e5;

    color: white;
}

.login-btn {

    background-color: #10b981;

    color: white;
}

button:disabled {

    opacity: 0.6;

    cursor: not-allowed;
}

.error {

    margin-bottom: 16px;

    color: red;

    text-align: center;
}

.success {

    margin-bottom: 16px;

    color: green;

    text-align: center;
}

.field-error {

    margin-top: 6px;

    color: #ef4444;

    font-size: 14px;
}
</style>