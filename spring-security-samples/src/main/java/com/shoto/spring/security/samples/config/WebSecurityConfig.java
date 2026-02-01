package com.shoto.spring.security.samples.config;

import com.alibaba.fastjson2.JSON;
import com.shoto.spring.security.samples.common.HttpResult;
import com.shoto.spring.security.samples.handler.UserAuthenticationEntryPoint;
import com.shoto.spring.security.samples.handler.UserAuthenticationFailureHandler;
import com.shoto.spring.security.samples.handler.UserAuthenticationSuccessHandler;
import com.shoto.spring.security.samples.handler.UserLogoutSuccessHandler;
import com.shoto.spring.security.samples.session.UserSessionInformationExpiredStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableMethodSecurity // 开启方法授权
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        //authorizeHttpRequests()：开启授权保护
        http.authorizeHttpRequests(authorize -> authorize
//                //具有USER_LIST权限的用户可以访问/user/list
//                .requestMatchers("/user/list").hasAuthority("USER_LIST")
//                //具有USER_ADD权限的用户可以访问/user/add
//                .requestMatchers("/user/add").hasAuthority("USER_ADD")
                //具有管理员角色的用户可以访问/user/**
                .requestMatchers("/user/**").hasRole("ADMIN")
                //对所有请求开启授权保护
                .anyRequest()
                //已认证请求会自动被授权
                .authenticated());

        http.httpBasic(withDefaults()); //基本授权方式

        http.formLogin(withDefaults()) //表单授权方式
                .formLogin(form -> {
                    form.loginPage("/login").permitAll() //登录页面无需授权即可访问
                            .usernameParameter("username") //自定义表单用户名参数，默认是username
                            .passwordParameter("password") //自定义表单密码参数，默认是password
                            .failureUrl("/login?error") //登录失败的返回地址
                            .successHandler(new UserAuthenticationSuccessHandler()) //认证成功时的处理
                            .failureHandler(new UserAuthenticationFailureHandler()) //认证失败时的处理
                    ;
                }); //使用表单授权方式

        http.logout(logout -> {
            logout.logoutSuccessHandler(new UserLogoutSuccessHandler()); //注销成功时的处理
        });

        //错误处理
        http.exceptionHandling(exception -> {
            exception.authenticationEntryPoint(new UserAuthenticationEntryPoint());//请求未认证的接口
            exception.accessDeniedHandler((request, response, e) -> { //请求未授权的接口

                HttpResult<Object> result = HttpResult.fail("没有权限");

                //转换成json字符串
                String json = JSON.toJSONString(result);

                //返回响应
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().println(json);
            });
        });

        //跨域
        http.csrf(AbstractHttpConfigurer::disable); //关闭csrf攻击防御
        http.cors(withDefaults());

        //会话管理，同时只允许一个用户登录
        http.sessionManagement(session -> session
                .maximumSessions(1)
                .expiredSessionStrategy(new UserSessionInformationExpiredStrategy()));
        return http.build();
    }
}
