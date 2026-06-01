package com.axin.maillogin.services.auth.mail.api;

import com.resend.Resend;
import com.resend.core.exception.ResendException;
import com.resend.services.emails.model.CreateEmailOptions;
import com.resend.services.emails.model.CreateEmailResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class MailApiService {

  private final Resend resend;

  public MailApiService(Resend resend) {
  this.resend = resend;
  }

  public void sendOtpMail(String mail, String otp) {

    CreateEmailOptions params = CreateEmailOptions.builder()
            .from("smartaxin <onboarding@resend.dev>")
            .to(mail)
            .subject("Login Verification Code")
            .html(formatOtpContent(otp))
            .build();

    try{
      CreateEmailResponse data = resend.emails().send(params);
      System.out.println(data.getId());
    } catch (ResendException e){
      e.printStackTrace();
    }
  }

  private String formatOtpContent(String otp) {
    String content =
            """
            <h2>%s</h2>
            <p>This code will expire in 5 minutes.</p>
            """.formatted(otp);

    return content;
  }
}
