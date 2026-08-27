package com.yj.yurpcspringbootstarter.annotation;

import com.yj.yurpcspringbootstarter.bootstrap.RpcConsumerBootstrap;
import com.yj.yurpcspringbootstarter.bootstrap.RpcInitBootstrap;
import com.yj.yurpcspringbootstarter.bootstrap.RpcProviderBootstrap;
import org.springframework.context.annotation.Import;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 启动Rpc注解
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Import({RpcInitBootstrap.class, RpcProviderBootstrap.class, RpcConsumerBootstrap.class})
public @interface EnableRpc {

    /**
     * 需要启动server
     */
    boolean needServer() default true;
}
