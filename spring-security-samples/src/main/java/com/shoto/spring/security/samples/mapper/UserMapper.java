package com.shoto.spring.security.samples.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shoto.spring.security.samples.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
