package com.xhj.gateway.netflix.zuul;

/**
 * RouteLocator
 *
 * @author XJks
 * @description 路由定位器
 */
public interface RouteLocator {

	/**
	 * 获取匹配的路由
	 *
	 * @param path
	 * @return
	 */
	Route getMatchingRoute(String path);
}
