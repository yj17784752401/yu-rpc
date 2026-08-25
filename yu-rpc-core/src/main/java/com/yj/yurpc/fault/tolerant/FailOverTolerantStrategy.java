package com.yj.yurpc.fault.tolerant;

import com.yj.yurpc.model.RpcResponse;

import java.util.Map;

/**
 * 转移到其他服务节点 - 容错策略
 */
public class FailOverTolerantStrategy implements TolerantStrategy{

    @Override
    public RpcResponse doTolerant(Map<String, Object> context, Throwable e) {
        // todo 可自行扩展，获取其他服务节点并调用
        return null;
    }
}
