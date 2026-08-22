package com.yj.example.provider;

import com.yj.example.service.UserService;
import com.yj.yurpc.RpcApplication;
import com.yj.yurpc.registry.LocalRegistry;
import com.yj.yurpc.server.VertxHttpServer;

/**
 * 扩展后服务提供者示例
 */
public class ProviderExample {

    public static void main(String[] args) {
        //RPC框架初始化
        RpcApplication.init();

        //注册服务
        LocalRegistry.register(UserService.class.getName(), UserServiceImpl.class);

        //启动web服务
        VertxHttpServer httpServer = new VertxHttpServer();
        httpServer.doStart(RpcApplication.getRpcConfig().getServerPort());
    }
}
