package com.xhj.openfeign.config;


import com.xhj.openfeign.ribbon.LoadBalancerFeignClient;
import com.xhj.openfeign.support.SpringMvcContract;
import feign.Client;
import feign.Contract;
import feign.codec.Decoder;
import feign.codec.Encoder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * FeignClientConfiguration
 *
 * @author XJks
 * @description 配置feign的核心API
 */
@Configuration
public class FeignClientConfiguration {

    // 加载Request编码器，对Request进行编码
    @Bean
    @ConditionalOnMissingBean
    public Encoder encoder() {
        return new Encoder.Default();
    }

    // 加载Response解码器，对Response进行解码
    @Bean
    @ConditionalOnMissingBean
    public Decoder decoder() {
        return new Decoder.Default();
    }

    // 加载SpringMvcContract，负责解析Feign客户端接口的类注解、方法注解和参数，能够对Spring MVC相关注解进行解析
    @Bean
    @ConditionalOnMissingBean
    public Contract contract() {
        return new SpringMvcContract();
    }

    // 加载FeignClient，这里是利用Ribbon的负载均衡器创建的FeignClient
    @Bean
    @ConditionalOnMissingBean
    public Client client(LoadBalancerClient loadBalancerClient) {
        return new LoadBalancerFeignClient(loadBalancerClient, new Client.Default(null, null));
    }
}
