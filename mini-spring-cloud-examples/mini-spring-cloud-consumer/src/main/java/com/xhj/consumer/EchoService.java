package com.xhj.consumer;


import com.xhj.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * EchoService
 *
 * @author XJks
 * @description provider-application应用程序的某个接口服务
 */
@FeignClient("provider-application")
public interface EchoService {
    @PostMapping("echo")
    String echo();
}
