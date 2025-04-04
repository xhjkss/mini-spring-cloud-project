package com.xhj.client.discovery;


import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ServiceDiscoveryAutoConfiguration
 *
 * @author XJks
 * @description 自动配置服务发现相关类
 */
@Configuration
public class ServiceDiscoveryAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public ServiceDiscoveryProperties serviceDiscoveryProperties() {
        return new ServiceDiscoveryProperties();
    }

    @Bean
    public ServiceDiscoveryClient serviceDiscoveryClient(ServiceDiscoveryProperties serviceDiscoveryProperties) {
        return new ServiceDiscoveryClient(serviceDiscoveryProperties);
    }
}
