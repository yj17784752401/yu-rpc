package com.yj.example.provider;

import com.yj.example.service.UserService;
import com.yj.yurpc.RpcApplication;
import com.yj.yurpc.bootstrap.ProviderBootstrap;
import com.yj.yurpc.config.RegistryConfig;
import com.yj.yurpc.config.RpcConfig;
import com.yj.yurpc.model.ServiceMetaInfo;
import com.yj.yurpc.model.ServiceRegisterInfo;
import com.yj.yurpc.registry.LocalRegistry;
import com.yj.yurpc.registry.Registry;
import com.yj.yurpc.registry.RegistryFactory;
import com.yj.yurpc.server.VertxHttpServer;
import com.yj.yurpc.server.tcp.VertxTcpServer;

import java.util.ArrayList;
import java.util.List;

/**
 * 扩展后服务提供者示例
 */
public class ProviderExample {

    public static void main(String[] args) {
        //RPC框架初始化
        RpcApplication.init();

        //注册服务
        String serviceName = UserService.class.getName();
        LocalRegistry.register(serviceName, UserServiceImpl.class);

        //注册服务到注册中心
        RpcConfig rpcConfig = RpcApplication.getRpcConfig();
        RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
        Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
        ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
        serviceMetaInfo.setServiceName(serviceName);
        serviceMetaInfo.setServiceHost(rpcConfig.getHost());
        serviceMetaInfo.setServicePort(rpcConfig.getServerPort());
        try {
            registry.register(serviceMetaInfo);
        } catch (Exception e) {
            throw new RuntimeException("服务注册失败", e);
        }
        //启动TCP服务
        VertxTcpServer vertxTcpServer = new VertxTcpServer();
        vertxTcpServer.doStart(8080);
//        //启动web服务
//        VertxHttpServer httpServer = new VertxHttpServer();
//        httpServer.doStart(RpcApplication.getRpcConfig().getServerPort());

        //使用启动机制启动RPC服务
        //要注册的服务
//        List<ServiceRegisterInfo> serviceRegisterInfoList = new ArrayList<>();
//        ServiceRegisterInfo serviceRegisterInfo = new ServiceRegisterInfo(UserService.class.getName(), UserServiceImpl.class);
//        serviceRegisterInfoList.add(serviceRegisterInfo);
//        //服务提供者初始化
//        ProviderBootstrap.init(serviceRegisterInfoList);
    }
}
