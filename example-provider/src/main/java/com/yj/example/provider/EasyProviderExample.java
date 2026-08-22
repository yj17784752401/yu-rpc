package com.yj.example.provider;


import com.yj.example.service.UserService;
import com.yj.yurpc.registry.LocalRegistry;
import com.yj.yurpc.server.VertxHttpServer;

/**
 * 简易服务提供者示例
 */
public class EasyProviderExample {

    public static void main(String[] args) {
        //提供简易rpc服务
        // 注册服务
        LocalRegistry.register(UserService.class.getName(),UserServiceImpl.class);
        // 提供服务
        VertxHttpServer httpServer = new VertxHttpServer();
        httpServer.doStart(8080);
    }
}
