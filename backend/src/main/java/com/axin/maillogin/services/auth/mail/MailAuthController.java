package com.axin.maillogin.services.auth.mail;

import com.axin.maillogin.common.models.ApiException;
import com.axin.maillogin.common.models.ApiResponse;
import com.axin.maillogin.services.auth.mail.models.MailLoginRsp;
import com.axin.maillogin.services.auth.mail.models.MailSendCodeReq;
import com.axin.maillogin.services.auth.mail.models.MailLoginReq;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/email")
public class MailAuthController {

  private final MailAuthService smsAuthService;

  public MailAuthController(MailAuthService smsAuthService) {
    this.smsAuthService = smsAuthService;
  }

  @PostMapping("/send")
  public ApiResponse<Void> sendCode(@Valid @RequestBody MailSendCodeReq request) {
    try {
      smsAuthService.sendCode(request.getEmail());
      return ApiResponse.success(null);

    } catch (ApiException e) {
      return ApiResponse.error(e.getStatusCode());
    }
  }

  @PostMapping("/login")
  public ApiResponse<MailLoginRsp> login(@Valid @RequestBody MailLoginReq request) {
    try {
      String token = smsAuthService.login(request.getEmail(), request.getCode());
      MailLoginRsp data = new MailLoginRsp();
      data.setToken(token);
      return ApiResponse.success(data);

    } catch (ApiException e) {
      return ApiResponse.error(e.getStatusCode());
    }
  }

}
