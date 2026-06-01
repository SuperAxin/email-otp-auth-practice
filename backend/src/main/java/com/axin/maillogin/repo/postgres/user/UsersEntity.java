package com.axin.maillogin.repo.postgres.user;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UsersEntity {
  private Long id;
  private String email;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}
