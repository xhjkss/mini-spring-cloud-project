package com.xhj.gateway.netflix.zuul.filter.post;

import com.netflix.zuul.ZuulFilter;
import com.netflix.zuul.context.RequestContext;
import com.netflix.zuul.exception.ZuulException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StreamUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.io.OutputStream;


import static com.xhj.gateway.netflix.zuul.constant.ZuulGatewayConstants.POST_TYPE;
import static org.springframework.util.ReflectionUtils.rethrowRuntimeException;

/**
 * SendResponseZuulFilter
 *
 * @author XJks
 * @description post类型过滤器，向客户端输出响应报文
 */
public class SendResponseZuulFilter extends ZuulFilter {
	private static Logger logger = LoggerFactory.getLogger(SendResponseZuulFilter.class);

	@Override
	public String filterType() {
		return POST_TYPE;
	}

	@Override
	public int filterOrder() {
		return 1000;
	}

	@Override
	public boolean shouldFilter() {
		return RequestContext.getCurrentContext()
				.getResponseDataStream() != null;
	}

	@Override
	public Object run() throws ZuulException {
		//向客户端输出响应报文
		RequestContext requestContext = RequestContext.getCurrentContext();
		//TODO:从RequestContext请求上下文中获取到RibbonRoutingZuulFilter设置的对应的响应信息
		InputStream inputStream = requestContext.getResponseDataStream();
		try {
			HttpServletResponse servletResponse = requestContext.getResponse();
			servletResponse.setCharacterEncoding("UTF-8");

			OutputStream outStream = servletResponse.getOutputStream();
			StreamUtils.copy(inputStream, outStream);
		} catch (Exception e) {
			rethrowRuntimeException(e);
		} finally {
			//关闭输入输出流
			if (inputStream != null) {
				try {
					inputStream.close();
				} catch (Exception e) {
					logger.error("关闭输入流失败", e);
				}
			}
			//Servlet容器会自动关闭输出流
		}
		return null;
	}
}