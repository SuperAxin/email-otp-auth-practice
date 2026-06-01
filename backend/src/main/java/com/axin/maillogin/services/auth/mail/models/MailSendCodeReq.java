package com.axin.maillogin.services.auth.mail.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MailSendCodeReq {

  @NotBlank
  @Email
  private String email;

}
