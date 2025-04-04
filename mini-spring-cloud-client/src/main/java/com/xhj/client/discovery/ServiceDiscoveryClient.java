package com.xhj.client.discovery;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ServiceDiscoveryClient
 *
 * @author XJks
 * @description 服务发现实现类
 */
public class ServiceDiscoveryClient implements DiscoveryClient {
    private static final Logger logger = LoggerFactory.getLogger(ServiceDiscoveryClient.class);

    private ServiceDiscoveryProperties serviceDiscoveryProperties;

    public ServiceDiscoveryClient(ServiceDiscoveryProperties serviceDiscoveryProperties) {
        this.serviceDiscoveryProperties = serviceDiscoveryProperties;
    }

    /**
     * 查询服务实例
     *
     * @param serviceId The serviceId to query.
     * @return
     */
    @Override
    public List<ServiceInstance> getInstances(String serviceId) {
        Map<String, Object> param = new HashMap<>();
        param.put("serviceName", serviceId);

        String response = HttpUtil.get(serviceDiscoveryProperties.getServerAddr() + "/list", param);
        logger.info("query service instance, serviceId: {}, response: {}", serviceId, response);
        return JSON.parseArray(response).stream().map(hostInfo -> {
            com.xhj.client.ServiceInstance serviceInstance = new com.xhj.client.ServiceInstance();
            serviceInstance.setServiceId(serviceId);
            String ip = ((JSONObject) hostInfo).getString("ip");
            Integer port = ((JSONObject) hostInfo).getInteger("port");
            serviceInstance.setHost(ip);
            serviceInstance.setPort(port);
            return serviceInstance;
        }).collect(Collectors.toList());
    }

    /**
     * 查询所有服务实例
     *
     * @return
     */
    @Override
    public List<String> getServices() {
        String response = HttpUtil.post(serviceDiscoveryProperties.getServerAddr() + "/listServiceNames", new HashMap<>());
        logger.info("query service instance list, response: {}", response);
        return JSON.parseArray(response, String.class);
    }

    @Override
    public String description() {
        return "Spring Cloud Tutu Discovery Client";
    }
}
