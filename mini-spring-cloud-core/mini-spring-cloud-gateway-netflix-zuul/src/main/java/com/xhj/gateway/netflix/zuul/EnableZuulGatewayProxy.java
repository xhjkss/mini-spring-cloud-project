package com.xhj.gateway.netflix.zuul;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.xhj.gateway.netflix.zuul.config.ZuulGatewayProxyAutoConfiguration;
import org.springframework.context.annotation.Import;

/**
 * @EnableZuulGatewayProxy
 *
 * @author XJks
 * @description 启用zuul网关
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
// TODO:没有采用自动配置类的方式，而是采用了导入配置类的方式
@Import(ZuulGatewayProxyAutoConfiguration.class)
public @interface EnableZuulGatewayProxy {
}
