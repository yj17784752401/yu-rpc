package com.yj.yurpc.config;

import com.yj.yurpc.fault.retry.RetryStrategyKeys;
import com.yj.yurpc.fault.tolerant.TolerantStrategyKeys;
import com.yj.yurpc.loadbalancer.LoadBalancerKeys;
import com.yj.yurpc.serializer.SerializerKeys;
import lombok.Data;

/**
 * RPC框架配置
 */
@Data
public class RpcConfig {

    /**
     * 名称
     */
    private String name="yu-rpc";

    /**
     * 版本号
     */
    private String version="1.0.0";

    /**
     * 服务主机名
     */
    private String host="localhost";

    /**
     * 服务端口
     */
    private Integer serverPort=8789;

    /**
     * 服务提供者未启动时，是否模拟调用
     */
    private boolean mock=false;

    /**
     * 序列化器
     */
    private String serializer= SerializerKeys.JDK;

    /**
     * 注册中心配置
     */
    private RegistryConfig registryConfig = new RegistryConfig();

    /**
     * 负载均衡器
     */
    private String loadBalancer= LoadBalancerKeys.ROUND_ROBIN;

    /**
     * 重试策略
     */
    private String retryStrategy= RetryStrategyKeys.NO_RETRY;

    /**
     * 容错策略
     */
    private String tolerantStrategy= TolerantStrategyKeys.FAST_FAIL;
}
