package com.xhj.loadbalancer.ribbon;


import com.xhj.loadbalancer.ribbon.config.RibbonClientConfiguration;
import org.springframework.cloud.context.named.NamedContextFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * SpringClientFactory
 *
 * @author XJks
 * @description TODO:为每个负载均衡客户端创建独立的Spring上下文（ApplicationContext）
 *                   NamedContextFactory 是子容器工厂类，用于创建和管理多个隔离的子容器（ApplicationContext）
 *                      1.子容器隔离：
 *                          每个子容器根据 Specification 的 name 独立创建，Bean 和配置相互隔离。
 *                          示例：Ribbon 为每个服务创建独立的负载均衡策略上下文。
 *                      2.继承父容器：
 *                          子容器可访问父容器的公共 Bean（如数据库连接池），但父容器无法访问子容器的 Bean。
 *                      3.动态配置管理：
 *                          支持运行时动态添加或更新 Specification，适应服务动态扩缩容需求
 *
 */
public class SpringClientFactory extends NamedContextFactory<RibbonClientSpecification> {

    private static final String NAMESPACE = "ribbon";

    public SpringClientFactory() {
        // TODO:这里需要设置默认配置类RibbonClientConfiguration.class,创建对应上下文存储对应的bean
        super(RibbonClientConfiguration.class, NAMESPACE, "ribbon.client.name");
    }

    @Override
    public <C> C getInstance(String name, Class<C> type) {
        // TODO:核心步骤
        //  1.从NamedContextFactory属性中contexts获取名为name的上下文context(AnnotationConfigApplicationContext)(如果没有对应名为name的context,则创建一个新的context)
        //  2.在NamedContextFactory#createContext方法中,会对context进行初始化,注册相关bean,对应bean定义信息的来源为NamedContextFactory属性中的configurations
        //  3.从对应context中获取类型为type的对应bean
        return super.getInstance(name, type);
    }

    @Override
    protected AnnotationConfigApplicationContext getContext(String name) {
        return super.getContext(name);
    }
}
