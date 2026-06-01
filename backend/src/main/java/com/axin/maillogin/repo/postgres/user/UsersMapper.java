package com.axin.maillogin.repo.postgres.user;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UsersMapper {

  UsersEntity findByEmail(String phone);

  int insert(UsersEntity user);
}
