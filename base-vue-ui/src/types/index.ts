// 全局响应结构
export interface ApiResponse<T = any> {
  code: number
  msg: string
  data: T
  traceId: string
  timestamp: number
  extra: Record<string, any>
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}

// 登录相关
export interface LoginDTO {
  username: string
  password: string
}

export interface LoginVO {
  token: string
  userId: number
  username: string
  nickName: string
  avatar: string
}

// 用户信息
export interface UserInfo {
  userId: number
  userName: string
  nickName: string
  avatar: string
  email: string
  phonenumber: string
  signature: string
  growthScore: number
  isCreator: boolean
  creatorTitle: string
  themeMode: string
  fontSize: string
}
