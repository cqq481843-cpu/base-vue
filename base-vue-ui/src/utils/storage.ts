const TOKEN_KEY = 'art_token'
const USER_INFO_KEY = 'art_user_info'
const REMEMBER_KEY = 'art_remember'
const AUTO_LOGIN_KEY = 'art_auto_login'

export const tokenStorage = {
  getToken(): string {
    return localStorage.getItem(TOKEN_KEY) || ''
  },

  setToken(token: string): void {
    localStorage.setItem(TOKEN_KEY, token)
  },

  removeToken(): void {
    localStorage.removeItem(TOKEN_KEY)
  },
}

export const userStorage = {
  getUserInfo(): any {
    const info = localStorage.getItem(USER_INFO_KEY)
    return info ? JSON.parse(info) : null
  },

  setUserInfo(userInfo: any): void {
    localStorage.setItem(USER_INFO_KEY, JSON.stringify(userInfo))
  },

  removeUserInfo(): void {
    localStorage.removeItem(USER_INFO_KEY)
  },
}

export const rememberStorage = {
  getCredentials(): { username: string; password: string } | null {
    const info = localStorage.getItem(REMEMBER_KEY)
    return info ? JSON.parse(info) : null
  },

  setCredentials(username: string, password: string): void {
    localStorage.setItem(REMEMBER_KEY, JSON.stringify({ username, password }))
  },

  clearCredentials(): void {
    localStorage.removeItem(REMEMBER_KEY)
  },
}

export const autoLoginStorage = {
  isEnabled(): boolean {
    return localStorage.getItem(AUTO_LOGIN_KEY) === 'true'
  },

  setEnabled(enabled: boolean): void {
    localStorage.setItem(AUTO_LOGIN_KEY, String(enabled))
  },
}
