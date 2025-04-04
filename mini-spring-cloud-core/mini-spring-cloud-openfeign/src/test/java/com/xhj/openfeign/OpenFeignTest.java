package com.xhj.openfeign;

import feign.Feign;
import feign.RequestLine;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.support.SpringMvcContract;
import org.springframework.web.bind.annotation.GetMapping;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * OpenFeignTest
 *
 * @author XJks
 * @description 测试OpenFeign进行远程调用
 */
public class OpenFeignTest {
    private static Logger logger = LoggerFactory.getLogger(OpenFeignTest.class);

    interface HelloService {
        // TODO:使用的是OpenFeign的原生注解
        @RequestLine("GET /echo")
        String hello();
    }

    @Test
    public void testOpenFeign() {
        HelloService helloService = Feign.builder()
                .target(HelloService.class, "http://localhost:8080");
        String response = helloService.hello();
        logger.info("response: {}", response);
        boolean succ = response.startsWith("Port of the service provider");
        assertThat(succ).isTrue();
    }

    interface WorldService {
        // TODO:使用的是SpringCloud中的OpenFeign注解
        @GetMapping("/echo")
        String world();
    }

    @Test
    public void testSpringCloudOpenFeign() {
        WorldService worldService = Feign.builder()
                .contract(new SpringMvcContract())
                .target(WorldService.class, "http://localhost:8080");
        String response = worldService.world();
        logger.info("response: {}", response);
        boolean succ = response.startsWith("Port of the service provider");
        assertThat(succ).isTrue();
    }
}
