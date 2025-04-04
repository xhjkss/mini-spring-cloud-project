package com.xhj.loadbalancer.ribbon.config;


import com.xhj.loadbalancer.ribbon.RibbonClients;
import org.springframework.context.annotation.Configuration;

/**
 * CustomRibbonClientAutoConfiguration
 *
 * @author XJks
 * @description 自动加载自定义ribbon组件的配置类
 */
@Configuration
@RibbonClients(defaultConfiguration = CustomRibbonClientConfiguration.class)
public class CustomRibbonClientAutoConfiguration {
}
