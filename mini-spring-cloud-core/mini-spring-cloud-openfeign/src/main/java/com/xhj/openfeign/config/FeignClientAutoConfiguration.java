package com.xhj.openfeign.config;

import com.xhj.openfeign.FeignContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


/**
 * FeignClientAutoConfiguration
 *
 * @author XJks
 * @description 自动加载配置feign
 */
@Configuration
public class FeignClientAutoConfiguration {

    // 加载FeignClientFactory，该类是子容器工厂类，用于创建和管理多个隔离的子容器（ApplicationContext）
    @Bean
    public FeignContext feignClientFactory() {
        return new FeignContext();
    }
}
