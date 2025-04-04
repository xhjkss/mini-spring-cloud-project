package com.xhj.provider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ProviderApplication
 *
 * @author XJks
 * @description 普通的Web应用程序，充当服务提供者
 */
@RestController
@SpringBootApplication
public class ProviderApplication {

    @Value("${server.port}")
    private Integer port;

    public static void main(String[] args) {
        SpringApplication.run(ProviderApplication.class, args);
    }

    @GetMapping("/echo")
    public String echo1() {
        return "Port of the service provider: " + port;
    }

    @PostMapping("/echo")
    public String echo2() {
        return "Port of the service provider: " + port;
    }
}
