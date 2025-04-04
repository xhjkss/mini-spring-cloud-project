package com.xhj.client.serviceregistry;


import com.xhj.client.discovery.ServiceDiscoveryProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.client.serviceregistry.Registration;
import org.springframework.cloud.client.serviceregistry.ServiceRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ServiceRegistryAutoConfiguration
 *
 * @author XJks
 * @description 自动配置服务注册相关类
 */
@Configuration
@ConditionalOnProperty(value = "spring.cloud.service-registry.auto-registration.enabled", matchIfMissing = true)
public class ServiceRegistryAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public ServiceDiscoveryProperties serviceDiscoveryProperties() {
        return new ServiceDiscoveryProperties();
    }

    @Bean
    public ServiceRegistration serviceRegistration(ServiceDiscoveryProperties serviceDiscoveryProperties) {
        return new ServiceRegistration(serviceDiscoveryProperties);
    }

    @Bean
    public ServiceRegistry serviceRegistry(ServiceDiscoveryProperties serviceDiscoveryProperties) {
        return new com.xhj.client.serviceregistry.ServiceRegistry(serviceDiscoveryProperties);
    }

    @Bean
    public AutoServiceRegistration autoServiceRegistration(ServiceRegistry<Registration> serviceRegistry, ServiceRegistration serviceRegistration) {
        return new AutoServiceRegistration(serviceRegistry, serviceRegistration);
    }
}
