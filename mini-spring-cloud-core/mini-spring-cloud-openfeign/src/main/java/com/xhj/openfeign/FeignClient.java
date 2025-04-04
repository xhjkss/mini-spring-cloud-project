package com.xhj.openfeign;

import java.lang.annotation.*;

/**
 * @FeignClient
 *
 * @author XJks
 * @description Feign客户端注解
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface FeignClient {

    /**
     * 服务提供者应用名称
     *
     * @return
     */
    String value();
}
