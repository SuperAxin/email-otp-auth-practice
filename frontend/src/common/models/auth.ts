export interface SendCodeRequest {
  email: string,
}

export interface LoginRequest {
  email: string,
  code: string
}

export interface LoginData {
  token: string
}