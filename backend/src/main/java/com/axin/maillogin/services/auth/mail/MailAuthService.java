package com.axin.maillogin.services.auth.mail;

import com.axin.maillogin.common.enums.StatusCode;
import com.axin.maillogin.common.models.ApiException;
import com.axin.maillogin.common.utils.SnowFlake;
import com.axin.maillogin.repo.postgres.user.UsersEntity;
import com.axin.maillogin.repo.postgres.user.UsersMapper;
import com.axin.maillogin.services.auth.jwt.JwtService;
import com.axin.maillogin.services.auth.mail.api.MailApiService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class MailAuthService {

  private final MailApiService mailApiService;
  private final StringRedisTemplate redisTemplate;
  private final JwtService jwtService;
  private final UsersMapper usersMapper;
  private final SnowFlake snowFlake;

  public MailAuthService(MailApiService mailApiService, StringRedisTemplate redisTemplate, JwtService jwtService, UsersMapper userMapper, SnowFlake snowFlake) {
    this.mailApiService = mailApiService;
    this.redisTemplate = redisTemplate;
    this.jwtService = jwtService;
    this.usersMapper = userMapper;
    this.snowFlake = snowFlake;
  }

  public void sendCode(String email) {
    String limitKey = "sms:limit:" + email;
    String codeKey = "sms:login:" + email;

    Boolean hasLimit = redisTemplate.hasKey(limitKey);
    if (Boolean.TRUE.equals(hasLimit)) {
      throw new ApiException(StatusCode.OTP_TOO_MANY_REQUEST);
    }

    String code = generateCode();

    redisTemplate.opsForValue()
            .set(codeKey, code, Duration.ofMinutes(5));

    redisTemplate.opsForValue()
            .set(limitKey, "1", Duration.ofSeconds(60));

    mailApiService.sendOtpMail(email, code);
    System.out.println("Send Mail to " + email + ", code = " + code);
  }

  public String login(String email, String code) {

    String codeKey = "sms:login:" + email;
    String redisCode = redisTemplate.opsForValue()
            .get(codeKey);

    if (redisCode == null) {
      throw new ApiException(StatusCode.OTP_EXPIRED);
    }

    if (!redisCode.equals(code)) {
      throw new ApiException(StatusCode.OTP_INVALID);
    }

    redisTemplate.delete(codeKey);

    UsersEntity user = usersMapper.findByEmail(email);
    if(user == null) {
      user = createNewUser(email);
    }

    String jwtToken = jwtService.generateToken(user.getId());

    return jwtToken;
  }

  private String generateCode() {
    int code = ThreadLocalRandom.current()
            .nextInt(100000, 1000000);
    return String.valueOf(code);
  }

  private UsersEntity createNewUser(String email) {
    long userId = snowFlake.getId();

    UsersEntity user = new UsersEntity();
    user.setId(userId);
    user.setEmail(email);

    usersMapper.insert(user);

    return user;
  }

}
