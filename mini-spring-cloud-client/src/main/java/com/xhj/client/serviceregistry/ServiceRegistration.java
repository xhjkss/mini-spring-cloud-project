package com.xhj.client.serviceregistry;


import com.xhj.client.discovery.ServiceDiscoveryProperties;
import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.serviceregistry.Registration;

import java.net.URI;
import java.util.Map;

/**
 * ServiceRegistration
 *
 * @author XJks
 * @description 服务注册信息
 */
public class ServiceRegistration implements Registration {

    private ServiceDiscoveryProperties serviceDiscoveryProperties;

    public ServiceRegistration(ServiceDiscoveryProperties serviceDiscoveryProperties) {
        this.serviceDiscoveryProperties = serviceDiscoveryProperties;
    }

    @Override
    public String getServiceId() {
        return serviceDiscoveryProperties.getService();
    }

    @Override
    public String getHost() {
        return serviceDiscoveryProperties.getIp();
    }

    @Override
    public int getPort() {
        return serviceDiscoveryProperties.getPort();
    }

    public void setPort(int port) {
        this.serviceDiscoveryProperties.setPort(port);
    }

    @Override
    public boolean isSecure() {
        return serviceDiscoveryProperties.isSecure();
    }

    @Override
    public URI getUri() {
        return DefaultServiceInstance.getUri(this);
    }

    @Override
    public Map<String, String> getMetadata() {
        return null;
    }

    public ServiceDiscoveryProperties getTutuDiscoveryProperties() {
        return serviceDiscoveryProperties;
    }
}
