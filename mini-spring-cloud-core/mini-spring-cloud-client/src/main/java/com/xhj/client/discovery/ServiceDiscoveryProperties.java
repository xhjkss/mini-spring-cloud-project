package com.xhj.client.discovery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.DeprecatedConfigurationProperty;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.commons.util.InetUtils;
import org.springframework.util.StringUtils;


import javax.annotation.PostConstruct;

/**
 * ServiceDiscoveryProperties
 *
 * @author XJks
 * @description 服务发现功能的配置信息
 */
@ConfigurationProperties("spring.cloud.xhj.discovery")
public class ServiceDiscoveryProperties {

    @Autowired
    private InetUtils inetUtils;

    private String serverAddr;

    private String service;

    private String ip;

    private int port = -1;

    private boolean secure = false;

    @PostConstruct
    public void init() {
        // 获取服务IP地址
        ip = inetUtils.findFirstNonLoopbackHostInfo().getIpAddress();
//        if (!StringUtils.hasLength(ip)) {
//            // 获取服务IP地址
//            ip = inetUtils.findFirstNonLoopbackHostInfo().getIpAddress();
//        }
    }

    public String getServerAddr() {
        return serverAddr;
    }

    public void setServerAddr(String serverAddr) {
        this.serverAddr = serverAddr;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public boolean isSecure() {
        return secure;
    }

    public void setSecure(boolean secure) {
        this.secure = secure;
    }
}
