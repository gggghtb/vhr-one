package com.example.vhrone.config;

import com.example.vhrone.model.RespBean;
import com.example.vhrone.service.HrService;
import com.example.vhrone.utils.HrUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.authentication.*;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Autowired
    HrService hrService;
    @Autowired
    CustomMetadataSource customMetadataSource;
    @Autowired
    UrlAccessDecisionManager urlAccessDecisionManager;
    @Autowired
    AuthenticationAccessDeniedHandler deniedHandler;

    /**
     * 配置密码加密方式
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 配置 CORS 跨域规则
     * @return CorsConfigurationSource
     */
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // 允许你的前端地址("http://localhost:8080")访问后端
        configuration.setAllowedOrigins(Collections.singletonList("http://localhost:8080"));
        // 允许所有常见的 HTTP 方法
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        // 允许携带所有类型的请求头
        configuration.setAllowedHeaders(Collections.singletonList("*"));
        // 允许跨域时携带凭证（例如 session id）
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对项目中的所有路径 ("/**") 都应用此规则
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    /**
     * 将旧的动态权限决策逻辑适配到新版框架
     */
    @Bean
    public AuthorizationManager<RequestAuthorizationContext> customAuthorizationManager() {
        return (authentication, context) -> {
            Collection<ConfigAttribute> attributes = customMetadataSource.getAttributes(context.getRequest());
            try {
                urlAccessDecisionManager.decide(authentication.get(), context.getRequest(), attributes);
                return new AuthorizationDecision(true);
            } catch (AccessDeniedException e) {
                return new AuthorizationDecision(false);
            }
        };
    }

    /**
     * 安全过滤链 1: 专门用于 WebSocket
     * @Order(1) 确保这个安全链最先被匹配
     */
    @Bean
    @Order(1)
    public SecurityFilterChain webSocketSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/ws/**") // 覆盖 SockJS 在 /ws/** 下的所有握手与传输请求
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // 允许所有对 WebSocket 端点的请求
                )
                .csrf(csrf -> csrf.disable()); // 禁用 WebSocket 路径的 CSRF

        return http.build();
    }

    /**
     * 安全过滤链 2: 用于处理除了 WebSocket 以外的所有其他请求
     * @Order(2) 让这个安全链在 WebSocket 之后被匹配
     */
    @Bean
    @Order(2)
    public SecurityFilterChain apiSecurityFilterChain(HttpSecurity http, AuthorizationManager<RequestAuthorizationContext> customAuthorizationManager) throws Exception {
        http.cors(withDefaults()); // 启用上面定义的 CORS 配置

        http.authorizeHttpRequests(auth -> auth
                        // 定义不需要登录即可访问的公共路径
                        .requestMatchers("/login_p", "/login").permitAll()
                        // 放行首页与静态资源，避免未登录时重定向循环
                        .requestMatchers("/", "/index.html", "/favicon.ico", "/static/**").permitAll()
                        // 其他所有请求 ("anyRequest") 都需要通过你的动态权限系统进行验证
                        .anyRequest().access(customAuthorizationManager)
                )
                .formLogin(form -> form
                        // 直接使用前端打包后的首页作为登录页
                        .loginPage("/index.html")
                        .loginProcessingUrl("/login")
                        .usernameParameter("username")
                        .passwordParameter("password")
                        .successHandler((req, resp, auth) -> {
                            resp.setContentType("application/json;charset=utf-8");
                            RespBean respBean = RespBean.ok("登录成功!", HrUtils.getCurrentHr());
                            ObjectMapper om = new ObjectMapper();
                            PrintWriter out = resp.getWriter();
                            out.write(om.writeValueAsString(respBean));
                            out.flush();
                            out.close();
                        })
                        .failureHandler((req, resp, e) -> {
                            resp.setContentType("application/json;charset=utf-8");
                            RespBean respBean = null;
                            if (e instanceof BadCredentialsException || e instanceof UsernameNotFoundException) {
                                respBean = RespBean.error("用户名或密码输入错误!");
                            } else if (e instanceof LockedException) {
                                respBean = RespBean.error("账户被锁定，请联系管理员!");
                            } else if (e instanceof CredentialsExpiredException) {
                                respBean = RespBean.error("密码过期，请联系管理员!");
                            } else if (e instanceof AccountExpiredException) {
                                respBean = RespBean.error("账户过期，请联系管理员!");
                            } else if (e instanceof DisabledException) {
                                respBean = RespBean.error("账户被禁用，请联系管理员!");
                            } else {
                                respBean = RespBean.error("登录失败!");
                            }
                            resp.setStatus(401);
                            ObjectMapper om = new ObjectMapper();
                            PrintWriter out = resp.getWriter();
                            out.write(om.writeValueAsString(respBean));
                            out.flush();
                            out.close();
                        })
                )
                .logout(logout -> logout.permitAll())
                .csrf(csrf -> csrf.disable())
                .exceptionHandling(ex -> ex.accessDeniedHandler(deniedHandler));

        return http.build();
    }
}