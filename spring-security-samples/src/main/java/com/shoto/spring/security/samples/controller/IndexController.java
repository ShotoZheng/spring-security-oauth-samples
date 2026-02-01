package com.shoto.spring.security.samples.controller;

import com.alibaba.fastjson2.JSON;
import com.shoto.spring.security.samples.common.HttpResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@Slf4j
@RestController
public class IndexController {

    @GetMapping("/")
    public HttpResult<String> index() {

        SecurityContext context = SecurityContextHolder.getContext();//存储认证对象的上下文
        Authentication authentication = context.getAuthentication();//认证对象
        String username = authentication.getName();//用户名
        Object principal =authentication.getPrincipal();//身份
        Object credentials = authentication.getCredentials();//凭证(脱敏)
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();//权限

        log.info(username);
        log.info(JSON.toJSONString(principal));
        log.info(JSON.toJSONString(credentials));
        log.info(JSON.toJSONString(authorities));

        return HttpResult.success(username);
    }
}
