package com.axin.maillogin.config;

import com.axin.maillogin.common.utils.SnowFlake;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SnowFlakeConfig {

  @Bean
  public SnowFlake snowFlake(@Value("${snowflake.worker}") long workerId, @Value("${snowflake.datacenter}") long datacenterId) {
    return new SnowFlake(workerId, datacenterId);
  }
}
