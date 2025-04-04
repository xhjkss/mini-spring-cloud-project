package com.xhj.loadbalancer.ribbon;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @RibbonClients
 *
 * @author XJks
 * @description 配置Ribbon相关组件的自定义注解，用于指明多个Ribbon组件的配置类
 */
@Configuration(proxyBeanMethods = false)
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
@Import(RibbonClientConfigurationRegistrar.class)
public @interface RibbonClients {

    Class<?>[] defaultConfiguration() default {};

}

