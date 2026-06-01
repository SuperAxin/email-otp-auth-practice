package com.axin.maillogin.common.models;

import com.axin.maillogin.common.enums.StatusCode;
import lombok.Getter;

@Getter
public class ApiException extends RuntimeException {
  private final StatusCode statusCode;

  public ApiException(StatusCode statusCode) {
    super(statusCode.getMessage());
    this.statusCode = statusCode;
  }
}
