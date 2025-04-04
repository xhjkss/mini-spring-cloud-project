package com.xhj.loadbalancer.ribbon;

import org.springframework.cloud.context.named.NamedContextFactory;

import java.util.Arrays;
import java.util.Objects;

/**
 * RibbonClientSpecification
 *
 * @author XJks
 * @description TODO:ribbon客户端子容器配置信息
 *                   1.NamedContextFactory.Specification是一个接口，用于定义命名上下文的配置信息
 *                   2.Specification 是子容器的配置规则定义
 *                   3.Specification需要与与NamedContextFactory搭配使用
 */
public class RibbonClientSpecification implements NamedContextFactory.Specification {
    /**
     * 子容器的唯一标识（如微服务名称），用于区分不同上下文
     * TODO:该成员变量由RibbonClientConfigurationRegistrar处理后进行填充
     * @see com.xhj.loadbalancer.ribbon.RibbonClientConfigurationRegistrar
     */
    private String name;

    /**
     * 子容器加载的配置类列表（如 @Configuration 类），定义该容器内需注册的 Bean
     * TODO:该成员变量由RibbonClientConfigurationRegistrar处理后进行填充
     * @see com.xhj.loadbalancer.ribbon.RibbonClientConfigurationRegistrar
     */
    private Class<?>[] configuration;

    public RibbonClientSpecification() {
    }

    public RibbonClientSpecification(String name, Class<?>[] configuration) {
        this.name = name;
        this.configuration = configuration;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Class<?>[] getConfiguration() {
        return configuration;
    }

    public void setConfiguration(Class<?>[] configuration) {
        this.configuration = configuration;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RibbonClientSpecification that = (RibbonClientSpecification) o;
        return Arrays.equals(configuration, that.configuration)
                && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(configuration, name);
    }

    @Override
    public String toString() {
        return new StringBuilder("RibbonClientSpecification{").append("name='")
                .append(name).append("', ").append("configuration=")
                .append(Arrays.toString(configuration)).append("}").toString();
    }

}
