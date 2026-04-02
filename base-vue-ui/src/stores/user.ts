import { defineStore } from 'pinia'
import { ref } from 'vue'
import { tokenStorage, userStorage, rememberStorage, autoLoginStorage } from '@/utils/storage'
import { request } from '@/utils/request'
import type { LoginDTO, UserInfo } from '@/types'
import router from '@/router'

export const useUserStore = defineStore('user', () => {
  const token = ref(tokenStorage.getToken())
  const userInfo = ref<UserInfo | null>(userStorage.getUserInfo())
  const isAutoLogin = ref(autoLoginStorage.isEnabled())

  async function login(loginForm: LoginDTO) {
    const res = await request<string>({
      url: '/auth/login',
      method: 'POST',
      data: loginForm,
    })

    tokenStorage.setToken(res)
    token.value = res
    return res
  }

  async function logout() {
    try {
      await request({
        url: '/auth/logout',
        method: 'POST',
      })
    } catch (e) {
      // 忽略退出登录接口错误
    } finally {
      tokenStorage.removeToken()
      userStorage.removeUserInfo()
      token.value = ''
      userInfo.value = null
      router.push('/login')
    }
  }

  function setUserInfo(info: UserInfo) {
    userInfo.value = info
    userStorage.setUserInfo(info)
  }

  function clearCredentials() {
    rememberStorage.clearCredentials()
  }

  function setRemember(credentials: { username: string; password: string }) {
    rememberStorage.setCredentials(credentials.username, credentials.password)
  }

  function getRememberCredentials() {
    return rememberStorage.getCredentials()
  }

  function setAutoLogin(enabled: boolean) {
    autoLoginStorage.setEnabled(enabled)
    isAutoLogin.value = enabled
  }

  function isLoggedIn(): boolean {
    return !!token.value
  }

  return {
    token,
    userInfo,
    isAutoLogin,
    login,
    logout,
    setUserInfo,
    clearCredentials,
    setRemember,
    getRememberCredentials,
    setAutoLogin,
    isLoggedIn,
  }
})
