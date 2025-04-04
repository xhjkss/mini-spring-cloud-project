package com.xhj.openfeign;

import com.xhj.openfeign.config.FeignClientConfiguration;
import org.springframework.cloud.context.named.NamedContextFactory;

/**
 * FeignContext
 *
 * @author XJks
 * @description TODO:与RibbonClientFactory类似，@see {@link com.xhj.loadbalancer.ribbon.RibbonClientFactory}
 *                   为每个负载均衡客户端创建独立的Spring上下文（ApplicationContext），隔离每个feign客户端的配置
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
public class FeignContext extends NamedContextFactory<FeignClientSpecification> {

    public FeignContext() {
        super(FeignClientConfiguration.class, "feign", "feign.client.name");
    }
}
