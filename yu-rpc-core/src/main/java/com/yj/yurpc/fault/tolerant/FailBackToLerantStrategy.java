package com.yj.yurpc.fault.tolerant;

import com.yj.yurpc.model.RpcResponse;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * 降级到其他服务 - 容错策略
 */
@Slf4j
public class FailBackToLerantStrategy implements TolerantStrategy {

    @Override
    public RpcResponse doTolerant(Map<String, Object> context, Throwable e) {
        // todo 降级到其他服务
        return null;
    }
}
