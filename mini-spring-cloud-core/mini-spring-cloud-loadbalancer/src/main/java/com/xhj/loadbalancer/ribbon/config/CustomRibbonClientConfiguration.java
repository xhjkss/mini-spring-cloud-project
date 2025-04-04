package com.xhj.loadbalancer.ribbon.config;


import com.netflix.client.config.IClientConfig;
import com.netflix.loadbalancer.ServerList;
import com.xhj.client.discovery.ServiceDiscoveryProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * CustomRibbonClientConfiguration
 *
 * @author XJks
 * @description 加载自定义ribbon组件的配置类
 */
@Configuration
public class CustomRibbonClientConfiguration {

    /**
     * TODO:
     *    1.当使用SpringClientFactory获取bean时，SpringClientFactory会使用这个方法创建ServerList
     *    2.IClientConfig是在RibbonClientConfiguration配置类中进行创建的，SpringClientFactory在构造方法中会使用RibbonClientConfiguration配置类创建相关bean
     *      @see com.xhj.loadbalancer.ribbon.config.RibbonClientConfiguration
     */
    @Bean
    @ConditionalOnMissingBean
    public ServerList<?> ribbonServerList(IClientConfig config,
                                          ServiceDiscoveryProperties discoveryProperties) {
        System.out.println("处理CustomRibbonClientConfiguration中的ribbonServerList方法");
        com.xhj.loadbalancer.ribbon.ServerList serverList = new com.xhj.loadbalancer.ribbon.ServerList(discoveryProperties);
        serverList.initWithNiwsConfig(config);
        return serverList;
    }
}
