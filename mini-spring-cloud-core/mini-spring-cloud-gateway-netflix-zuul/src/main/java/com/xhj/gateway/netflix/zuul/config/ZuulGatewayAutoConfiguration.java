package com.xhj.gateway.netflix.zuul.config;


import com.netflix.zuul.ZuulFilter;
import com.netflix.zuul.filters.FilterRegistry;
import com.netflix.zuul.http.ZuulServlet;

import com.netflix.zuul.monitoring.CounterFactory;
import com.netflix.zuul.monitoring.TracerFactory;
import com.xhj.gateway.netflix.zuul.RouteLocator;
import com.xhj.gateway.netflix.zuul.SimpleRouteLocator;
import com.xhj.gateway.netflix.zuul.ZuulGatewayProperties;
import com.xhj.gateway.netflix.zuul.filter.post.SendResponseZuulFilter;
import com.xhj.gateway.netflix.zuul.filter.pre.PreDecorationZuulFilter;
import com.xhj.gateway.netflix.zuul.filter.route.RibbonRoutingZuulFilter;
import com.xhj.gateway.netflix.zuul.metric.EmptyCounterFactory;
import com.xhj.gateway.netflix.zuul.metric.EmptyTracerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

/**
 * ZuulGatewayAutoConfiguration
 *
 * @author XJks
 * @description 自动加载ZuulServlet对应的网关
 */
@Configuration
@EnableConfigurationProperties({ZuulGatewayProperties.class})
public class ZuulGatewayAutoConfiguration {

	// TODO:由网关应用程序的配置文件自动加载
	@Autowired
	protected ZuulGatewayProperties zuulGatewayProperties;

	/**
	 * 注册ZuulServlet，用于拦截处理http请求
	 */
	@Bean
	public ServletRegistrationBean zuulServlet() {
		return new ServletRegistrationBean<>(new ZuulServlet(), zuulGatewayProperties.getServletPath());
	}

	/**
	 * 路由定位器
	 */
	@Bean
	public RouteLocator simpleRouteLocator() {
		return new SimpleRouteLocator(zuulGatewayProperties);
	}

	/**
	 * pre类型过滤器，根据RouteLocator来进行路由规则的匹配
	 */
	@Bean
	public ZuulFilter preDecorationFilter(RouteLocator routeLocator) {
		return new PreDecorationZuulFilter(routeLocator);
	}

	/**
	 * route类型过滤器，使用ribbon负载均衡器进行http请求
	 */
	@Bean
	ZuulFilter ribbonRoutingFilter(LoadBalancerClient loadBalancerClient) {
		return new RibbonRoutingZuulFilter(loadBalancerClient);
	}

	/**
	 * post类型过滤器，向客户端输出响应报文
	 */
	@Bean
	ZuulFilter sendResponseFilter() {
		return new SendResponseZuulFilter();
	}

	/**
	 * 注册过滤器
	 */
	@Bean
	public FilterRegistry filterRegistry(Map<String, ZuulFilter> filterMap) {
		FilterRegistry filterRegistry = FilterRegistry.instance();
		filterMap.forEach((name, filter) -> {
			filterRegistry.put(name, filter);
		});
		return filterRegistry;
	}

	//=========================== TODO:监控相关类，不必关注 ============================

	@Bean
	public CounterFactory emptyCounterFactory() {
		CounterFactory.initialize(new EmptyCounterFactory());
		return CounterFactory.instance();
	}

	@Bean
	public TracerFactory emptyTracerFactory() {
		TracerFactory.initialize(new EmptyTracerFactory());
		return TracerFactory.instance();
	}
}
