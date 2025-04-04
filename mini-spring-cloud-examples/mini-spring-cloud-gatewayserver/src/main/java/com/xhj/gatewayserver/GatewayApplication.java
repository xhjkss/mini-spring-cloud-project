package com.xhj.gatewayserver;



import com.xhj.gateway.netflix.zuul.EnableZuulGatewayProxy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * GatewayApplication
 *
 * @author XJks
 * @description 网关服务
 */
@EnableZuulGatewayProxy
@SpringBootApplication
public class GatewayApplication {
	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}
}
