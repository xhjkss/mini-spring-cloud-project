package com.xhj.client.serviceregistry;

import cn.hutool.http.HttpUtil;
import com.xhj.client.discovery.ServiceDiscoveryProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.serviceregistry.Registration;

import java.util.HashMap;
import java.util.Map;

/**
 * ServiceRegistry
 *
 * @author XJks
 * @description TODO：具体的服务注册实现类，主要是实现org.springframework.cloud.client中的ServiceRegistry接口，在本地服务client中使用，用于本地服务向远程注册中心注册服务
 */
public class ServiceRegistry implements org.springframework.cloud.client.serviceregistry.ServiceRegistry<Registration> {
    private static final Logger logger = LoggerFactory.getLogger(ServiceRegistry.class);

    private ServiceDiscoveryProperties serviceDiscoveryProperties;

    public ServiceRegistry(ServiceDiscoveryProperties serviceDiscoveryProperties) {
        this.serviceDiscoveryProperties = serviceDiscoveryProperties;
    }

    /**
     * 本地服务client向远程注册中心注册服务实例
     *
     * @param registration
     */
    @Override
    public void register(Registration registration) {
        Map<String, Object> param = new HashMap<>();
        param.put("serviceName", serviceDiscoveryProperties.getService());
        param.put("ip", serviceDiscoveryProperties.getIp());
        param.put("port", serviceDiscoveryProperties.getPort());

        String result = HttpUtil.post(serviceDiscoveryProperties.getServerAddr() + "/register", param);
        if (Boolean.parseBoolean(result)) {
            logger.info("register service successfully, serviceName: {}, ip: {}, port: {}",
                    serviceDiscoveryProperties.getService(), serviceDiscoveryProperties.getIp(), serviceDiscoveryProperties.getPort());
        } else {
            logger.error("register service failed, serviceName: {}, ip: {}, port: {}",
                    serviceDiscoveryProperties.getService(), serviceDiscoveryProperties.getIp(), serviceDiscoveryProperties.getPort());
            throw new RuntimeException("register service failed, serviceName");
        }
    }

    /**
     * 本地服务client向远程注册中心注销服务实例
     *
     * @param registration
     */
    @Override
    public void deregister(Registration registration) {
        Map<String, Object> param = new HashMap<>();
        param.put("serviceName", serviceDiscoveryProperties.getService());
        param.put("ip", serviceDiscoveryProperties.getIp());
        param.put("port", serviceDiscoveryProperties.getPort());

        String result = HttpUtil.post(serviceDiscoveryProperties.getServerAddr() + "/deregister", param);
        if (Boolean.parseBoolean(result)) {
            logger.info("de-register service successfully, serviceName: {}, ip: {}, port: {}",
                    serviceDiscoveryProperties.getService(), serviceDiscoveryProperties.getIp(), serviceDiscoveryProperties.getPort());
        } else {
            logger.warn("de-register service failed, serviceName: {}, ip: {}, port: {}",
                    serviceDiscoveryProperties.getService(), serviceDiscoveryProperties.getIp(), serviceDiscoveryProperties.getPort());
        }
    }

    @Override
    public void close() {

    }

    @Override
    public void setStatus(Registration registration, String status) {
        throw new UnsupportedOperationException();
    }

    @Override
    public <T> T getStatus(Registration registration) {
        return null;
    }
}
