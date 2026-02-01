package com.shoto.spring.security.samples.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shoto.spring.security.samples.entity.User;

public interface UserService extends IService<User> {
    void saveUserDetails(User user);
}
