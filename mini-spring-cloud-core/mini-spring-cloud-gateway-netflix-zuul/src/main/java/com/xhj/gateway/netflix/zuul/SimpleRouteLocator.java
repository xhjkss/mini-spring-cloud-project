package com.xhj.gateway.netflix.zuul;

import org.springframework.util.AntPathMatcher;
import org.springframework.util.PathMatcher;

import java.util.Map;

/**
 * SimpleRouteLocator
 *
 * @author XJks
 * @description 路由定位器实现类
 */
public class SimpleRouteLocator implements RouteLocator {

	private ZuulGatewayProperties zuulGatewayProperties;

	private PathMatcher pathMatcher = new AntPathMatcher();

	public SimpleRouteLocator(ZuulGatewayProperties zuulGatewayProperties) {
		this.zuulGatewayProperties = zuulGatewayProperties;
	}

	@Override
	public Route getMatchingRoute(String path) {
		for (Map.Entry<String, ZuulGatewayProperties.ZuulRoute> entry : zuulGatewayProperties.getRoutes().entrySet()) {
			ZuulGatewayProperties.ZuulRoute zuulRoute = entry.getValue();
			String pattern = zuulRoute.getPath();
			if (pathMatcher.match(pattern, path)) {
				String targetPath = path.substring(pattern.indexOf("*") - 1);
				return new Route(targetPath, zuulRoute.getServiceId());
			}
		}

		return null;
	}
}