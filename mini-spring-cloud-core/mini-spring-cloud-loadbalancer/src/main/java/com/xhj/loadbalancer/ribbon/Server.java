package com.xhj.loadbalancer.ribbon;

/**
 * Server
 *
 * @author XJks
 * @description 服务实例
 */
public class Server extends com.netflix.loadbalancer.Server {

    public Server(String host, int port) {
        super(host, port);
    }
}
