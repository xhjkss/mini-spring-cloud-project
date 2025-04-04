package com.xhj.openfeign;

import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 * EnableFeignClient
 *
 * @author XJks
 * @description 启用Feign
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Documented
@Import(FeignClientRegistrar.class)
public @interface EnableFeignClient {
}
