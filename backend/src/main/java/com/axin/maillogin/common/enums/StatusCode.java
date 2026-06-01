package com.axin.maillogin.common.enums;

public enum StatusCode {

  SUCCESS(200, "success"),
  BAD_REQUEST(400, "Bad request"),

  OTP_TOO_MANY_REQUEST(4001, "請等待 60 秒重再重新發起請求"),
  OTP_EXPIRED(4002, "Code Expired"),
  OTP_INVALID(4003, "Invalid Code");

  private final int code;
  private final String message;

  StatusCode(int code, String message) {
    this.code = code;
    this.message = message;
  }

  public int getCode() {
    return code;
  }

  public String getMessage() {
    return message;
  }

}
