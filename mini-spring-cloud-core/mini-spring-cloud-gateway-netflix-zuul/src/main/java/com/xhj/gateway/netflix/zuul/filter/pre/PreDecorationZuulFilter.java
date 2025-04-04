package com.xhj.gateway.netflix.zuul.filter.pre;


import com.netflix.zuul.ZuulFilter;
import com.netflix.zuul.context.RequestContext;
import com.netflix.zuul.exception.ZuulException;
import com.xhj.gateway.netflix.zuul.Route;
import com.xhj.gateway.netflix.zuul.RouteLocator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.xhj.gateway.netflix.zuul.constant.ZuulGatewayConstants.*;

/**
 * PreDecorationZuulFilter
 *
 * @author XJks
 * @description pre类型过滤器，根据RouteLocator来进行路由规则的匹配
 */
public class PreDecorationZuulFilter extends ZuulFilter {
	private static Logger logger = LoggerFactory.getLogger(PreDecorationZuulFilter.class);

	/**
	 * TODO:该成员变量由ZuulGatewayAutoConfiguration配置类注入
	 * @see com.xhj.gateway.netflix.zuul.config.ZuulGatewayAutoConfiguration
	 */
	private RouteLocator routeLocator;

	public PreDecorationZuulFilter(RouteLocator routeLocator) {
		this.routeLocator = routeLocator;
	}

	@Override
	public String filterType() {
		return PRE_TYPE;
	}

	@Override
	public int filterOrder() {
		return 5;
	}

	@Override
	public boolean shouldFilter() {
		return true;
	}

	@Override
	public Object run() throws ZuulException {
		// TODO:这里的RequestContext是由Zuul依赖中的，相关信息会存入到ThreadLocal中
		RequestContext requestContext = RequestContext.getCurrentContext();
		String requestURI = requestContext.getRequest().getRequestURI();
		//获取匹配的路由
		Route route = routeLocator.getMatchingRoute(requestURI);
		if (route != null) {
			// TODO:这里在Zuul依赖中的RequestContext设置相关路由信息，可能会在后续的过滤器中使用
			requestContext.put(REQUEST_URI_KEY, route.getPath());
			requestContext.set(SERVICE_ID_KEY, route.getLocation());
		} else {
			logger.error("获取不到匹配的路由, requestURI: {}", requestContext);
		}

		return null;
	}
}
