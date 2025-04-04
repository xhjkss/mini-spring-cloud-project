package com.xhj.loadbalancer.ribbon.config;


import com.xhj.loadbalancer.ribbon.RibbonClientSpecification;
import com.xhj.loadbalancer.ribbon.RibbonLoadBalancerClient;
import com.xhj.loadbalancer.ribbon.SpringClientFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * RibbonClientAutoConfiguration
 *
 * @author XJks
 * @description 自动加载配置ribbon默认组件
 */
@Configuration
public class RibbonClientAutoConfiguration {

    @Autowired(required = false)
    private List<RibbonClientSpecification> configurations = new ArrayList<>();

    // 加载SpringClientFactory
    @Bean
    public SpringClientFactory springClientFactory() {
        SpringClientFactory factory = new SpringClientFactory();
        factory.setConfigurations(this.configurations);
        return factory;
    }

    @Bean
    @ConditionalOnMissingBean(LoadBalancerClient.class)
    public LoadBalancerClient loadBalancerClient() {
        return new RibbonLoadBalancerClient(springClientFactory());
    }
}
