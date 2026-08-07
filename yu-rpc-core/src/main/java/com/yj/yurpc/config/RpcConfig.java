package com.yj.yurpc.config;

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
    private String version="1.0";

    /**
     * 服务主机名
     */
    private String host="127.0.0.1";

    /**
     * 服务端口
     */
    private Integer serverPort=8080;

    /**
     * 模拟调用
     */
    private boolean mock=false;

    /**
     * 序列化器
     */
    private String serializer= SerializerKeys.JDK;
}
