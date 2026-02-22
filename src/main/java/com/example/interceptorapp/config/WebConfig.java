package com.example.interceptorapp.config;

import com.example.interceptorapp.interceptor.APILoggingInterceptor;
import com.example.interceptorapp.interceptor.LegacyInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private APILoggingInterceptor apiLoggingInterceptor;

    @Autowired
    private LegacyInterceptor legacyInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        // Logging su tutte le richieste
        registry.addInterceptor(apiLoggingInterceptor)
                .addPathPatterns("/**");

        // Blocca solo legacy
        registry.addInterceptor(legacyInterceptor)
                .addPathPatterns("/legacy/**");
    }
}