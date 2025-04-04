package com.xhj.gateway.netflix.zuul.filter.route;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.http.Method;
import com.netflix.zuul.ZuulFilter;
import com.netflix.zuul.context.RequestContext;
import com.netflix.zuul.exception.ZuulException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

import static com.xhj.gateway.netflix.zuul.constant.ZuulGatewayConstants.*;
import static org.springframework.util.ReflectionUtils.rethrowRuntimeException;

/**
 * RibbonRoutingZuulFilter
 *
 * @author XJks
 * @description route类型过滤器，使用ribbon负载均衡器进行http请求
 */
public class RibbonRoutingZuulFilter extends ZuulFilter {
	private static Logger logger = LoggerFactory.getLogger(RibbonRoutingZuulFilter.class);

	/**
	 * TODO:该成员变量由ZuulGatewayAutoConfiguration配置类注入
	 * @see com.xhj.gateway.netflix.zuul.config.ZuulGatewayAutoConfiguration
	 */
	private LoadBalancerClient loadBalancerClient;

	public RibbonRoutingZuulFilter(LoadBalancerClient loadBalancerClient) {
		this.loadBalancerClient = loadBalancerClient;
	}

	@Override
	public String filterType() {
		return ROUTE_TYPE;
	}

	@Override
	public int filterOrder() {
		return 10;
	}

	@Override
	public boolean shouldFilter() {
		// TODO:根据RequestContext是否存在路由信息来判断是否是路由请求
		RequestContext requestContext = RequestContext.getCurrentContext();
		return requestContext.get(SERVICE_ID_KEY) != null;
	}

	@Override
	public Object run() throws ZuulException {
		try {
			RequestContext requestContext = RequestContext.getCurrentContext();
			// 使用ribbon的负载均衡能力发起远程调用
			// todo:简单实现，熔断降级章节再完善
			String serviceId = (String) requestContext.get(SERVICE_ID_KEY);
			ServiceInstance serviceInstance = loadBalancerClient.choose(serviceId);
			if (serviceInstance == null) {
				logger.error("根据serviceId查询不到服务示例，serviceId: {}", serviceId);
				return null;
			}

			String requestURI = (String) requestContext.get(REQUEST_URI_KEY);
			String url = serviceInstance.getUri().toString() + requestURI;
			// todo:注意：这里固定了请求方法为POST，后续可以根据请求上下文中的请求方法来动态设置
			HttpRequest httpRequest = HttpUtil.createRequest(Method.POST, url);
			HttpResponse httpResponse = httpRequest.execute();

			//TODO:将响应报文的状态码和内容写进RequestContext请求上下文中,使得SendResponseZuulFilter可以获取到对应的响应信息
			requestContext.setResponseStatusCode(httpResponse.getStatus());
			requestContext.setResponseDataStream(httpResponse.bodyStream());

			return httpResponse;
		} catch (Exception e) {
			rethrowRuntimeException(e);
		}
		return null;
	}
}