package com.yj.yurpcspringbootstarter.annotation;

import com.yj.yurpc.constant.RpcConstant;
import com.yj.yurpc.fault.retry.RetryStrategyKeys;
import com.yj.yurpc.fault.tolerant.TolerantStrategyKeys;
import com.yj.yurpc.loadbalancer.LoadBalancerKeys;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 服务消费者注解（用于注入服务）
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface RpcReference {

    /**
     * 服务接口类
     */
    Class<?> interfaceClass() default void.class;

    /**
     * 服务版本号
     */
    String serviceVersion() default RpcConstant.DEFAULT_SERVICE_VERSION;

    /**
     * 负载均衡器
     */
    String loadBalance() default LoadBalancerKeys.ROUND_ROBIN;

    /**
     * 重试策略
     */
    String retryStrategy() default RetryStrategyKeys.NO_RETRY;

    /**
     * 容错策略
     */
    String toleranceStrategy() default TolerantStrategyKeys.FAST_FAIL;

    /**
     * 模拟调用
     */
    boolean mock() default false;
}
