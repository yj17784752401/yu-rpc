package com.yj.yurpc.server;

/**
 * 统一的HTTP 服务器接口（后续实现不同的web服务器可以实现这个方法）
 */
public interface HttpServer {

    /**
     * 启动服务器
     *
     * @param port
     */
    void doStart(int port);
}
