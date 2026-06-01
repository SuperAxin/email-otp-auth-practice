# Email Auth Service

透過 Spring Boot 實作 Email 驗證碼登入服務。

使用者透過 Email 接收一次性驗證碼（OTP），驗證成功後取得 JWT Token 完成登入，無需傳統密碼登入流程。

---

## 技術

- Java 17
- Spring Boot
- PostgreSQL
- Redis
- JWT
- Docker

---

## 功能

- Email 驗證碼發送
- Redis 快取驗證碼
- JWT Token 發放
- 使用者自動註冊
- PostgreSQL 使用者資料管理
- 統一 API Response 設計

---

## 流程

使用者輸入 Email -> 發送驗證碼 -> 產生 OTP ->  Redis 暫存 OTP ->

發送 Email ->  使用者輸入 OTP -> 驗證 OTP -> 查詢 PostgreSQL 使用者 ->

不存在則自動註冊 -> 產生 JWT Token -> 登入成功