package com.onlinemedic.system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.onlinemedic.system.interceptor.AuthInterceptor;
import com.onlinemedic.system.interceptor.CsrfInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer { //WebMvcConfigurer ->	Allows customization of Spring MVC

    private final AuthInterceptor authInterceptor;
    private final CsrfInterceptor csrfInterceptor;

    public WebConfig(AuthInterceptor authInterceptor,
                     CsrfInterceptor csrfInterceptor) {

        this.authInterceptor = authInterceptor;
        this.csrfInterceptor = csrfInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) { //InterceptorRegistry -> Registers interceptors

        registry.addInterceptor(authInterceptor) //addInterceptor() ->gisters our AuthInterceptor
                .addPathPatterns( //addPathPatterns() -> Specifies which URLs to intercept
                        "/patient/dashboard",
                        "/doctor/dashboard",
                        "/patients",
                        "/patients/**",
                        "/doctors",
                        "/doctors/**",
                        "/doctor/availability",
                        "/doctor/availability/**",
                        "/patient/availability/**",
                        "/patient/appointment/**",
                        "/patient/appointments",
                        "/doctor/appointments",
                        "/doctor/appointments/**",
                        "/patient/prescription/**",
                        "/doctor/prescription/**",
                        "/admin/**",
                        "/patient/photo",
                        "/patient/photo/upload",
                        "/doctor/photo/upload"
                )
                .excludePathPatterns("/admin/login")
                .order(1);

        registry.addInterceptor(csrfInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/favicon.ico",
                        "/error"
                )
                .order(2);
    }
}
/*
    - AuthInterceptor — checks authentication and authorization.
    - CsrfInterceptor — verifies the security token.
    - order() -> It determines the execution order of our interceptors.
 */