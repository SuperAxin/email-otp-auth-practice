package com.axin.maillogin.common.models;

import com.axin.maillogin.common.enums.StatusCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
  private int code;
  private String message;
  private T data;

  public static <T> ApiResponse<T> success(T data) {
    return new ApiResponse<>(StatusCode.SUCCESS.getCode(), "success", data);
  }

  public static <T> ApiResponse<T> error(StatusCode statusCode) {
    return new ApiResponse<>(statusCode.getCode(), statusCode.getMessage(), null);
  }
}

