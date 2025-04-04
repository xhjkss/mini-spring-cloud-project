package com.xhj.loadbalancer.ribbon;

import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;

import java.util.Map;

/**
 * 处理注解RibbonClients的配置类
 *
 * @author derek(易仁川)
 * @date 2022/3/22
 */

/**
 * RibbonClientConfigurationRegistrar
 *
 * @author XJks
 * @description 处理注解@RibbonClients的spring组件类
 */
public class RibbonClientConfigurationRegistrar implements ImportBeanDefinitionRegistrar {

    /**
     * 根据注解元数据注册bean定义
     *
     * @param metadata 注解元数据
     * @param registry bean定义注册表
     */
    @Override
    public void registerBeanDefinitions(AnnotationMetadata metadata, BeanDefinitionRegistry registry) {
        Map<String, Object> attrs = metadata.getAnnotationAttributes(RibbonClients.class.getName(), true);

        if (attrs != null && attrs.containsKey("defaultConfiguration")) {
            String name = "default." + metadata.getClassName();
            registerClientConfiguration(registry, name, attrs.get("defaultConfiguration"));
        }
    }

    /**
     * 该方法只适用于针对性注册RibbonClientSpecification类
     *
     * @param registry
     * @param name
     * @param configuration
     */
    private void registerClientConfiguration(BeanDefinitionRegistry registry, Object name,
                                             Object configuration) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(RibbonClientSpecification.class);
        builder.addConstructorArgValue(name);
        builder.addConstructorArgValue(configuration);
        registry.registerBeanDefinition(name + ".RibbonClientSpecification",
                builder.getBeanDefinition());
    }
}
