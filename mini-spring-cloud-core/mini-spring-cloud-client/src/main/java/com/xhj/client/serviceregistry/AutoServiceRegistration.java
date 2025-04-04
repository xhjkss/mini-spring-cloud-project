package com.xhj.client.serviceregistry;

import org.springframework.cloud.client.serviceregistry.AbstractAutoServiceRegistration;
import org.springframework.cloud.client.serviceregistry.Registration;
import org.springframework.cloud.client.serviceregistry.ServiceRegistry;

/**
 * AutoServiceRegistration
 *
 * @author XJks
 * @description 服务自动注册信息
 */
public class AutoServiceRegistration extends AbstractAutoServiceRegistration<Registration> {

    private ServiceRegistration serviceRegistration;

    protected AutoServiceRegistration(ServiceRegistry<Registration> serviceRegistry, ServiceRegistration serviceRegistration) {
        super(serviceRegistry, null);
        this.serviceRegistration = serviceRegistration;
    }

    @SuppressWarnings("deprecation")
    @Override
    protected Registration getRegistration() {
        if (serviceRegistration.getPort() < 0) {
            //设置服务端口
            serviceRegistration.setPort(this.getPort().get());
        }
        return serviceRegistration;
    }

    @Override
    protected Object getConfiguration() {
        return serviceRegistration.getTutuDiscoveryProperties();
    }

    @Override
    protected boolean isEnabled() {
        return true;
    }

    @Override
    protected Registration getManagementRegistration() {
        return null;
    }
}
