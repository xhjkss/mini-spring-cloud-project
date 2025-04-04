package com.xhj.loadbalancer.ribbon.config;


import com.xhj.loadbalancer.ribbon.RibbonClientSpecification;
import com.xhj.loadbalancer.ribbon.RibbonLoadBalancerClient;
import com.xhj.loadbalancer.ribbon.RibbonClientFactory;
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

    // 创建RibbonClientFactory
    @Bean
    public RibbonClientFactory ribbonClientFactory() {
        RibbonClientFactory factory = new RibbonClientFactory();
        factory.setConfigurations(this.configurations);
        return factory;
    }

    // 创建RibbonLoadBalancerClient
    @Bean
    @ConditionalOnMissingBean(LoadBalancerClient.class)
    public LoadBalancerClient loadBalancerClient(RibbonClientFactory ribbonClientFactory) {
        return new RibbonLoadBalancerClient(ribbonClientFactory);
    }
}
