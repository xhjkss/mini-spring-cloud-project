package com.xhj.gateway.netflix.zuul.constant;

/**
 * ZuulGatewayConstants
 *
 * @author XJks
 * @description Zuul网关的相关常量类
 */
public interface ZuulGatewayConstants {
	//=================================== 过滤器类型常量 ========================================
	String PRE_TYPE = "pre";
	String ROUTE_TYPE = "route";
	String POST_TYPE = "post";
	String ERROR_TYPE = "error";

	//===================================    其他常量   ========================================
	String REQUEST_URI_KEY = "requestURI";
	String SERVICE_ID_KEY = "serviceId";
}
