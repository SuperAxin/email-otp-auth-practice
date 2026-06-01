import type { LoginData, LoginRequest, SendCodeRequest } from "@/common/models/auth";
import type { ApiResponse } from "@/common/models/apiRsp"
import { post } from "./apiClient";

export async function sendCodeApi(request: SendCodeRequest): Promise<ApiResponse<null>> {
  const path = "/auth/email/send";
  const data = request;

  return post<ApiResponse<null>>(path, data);
}

export async function loginApi(request: LoginRequest): Promise<ApiResponse<LoginData>> {
  const path = "/auth/email/login";
  const data = request;

  return post<ApiResponse<LoginData>>(path, data)
}