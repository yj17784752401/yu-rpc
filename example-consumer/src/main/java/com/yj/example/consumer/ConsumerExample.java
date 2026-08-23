package com.yj.example.consumer;

import com.yj.example.model.User;
import com.yj.example.service.UserService;
import com.yj.yurpc.config.RpcConfig;
import com.yj.yurpc.proxy.ServiceProxyFactory;
import com.yj.yurpc.utils.ConfigUtils;

/**
 * 扩展后服务消费者示例
 */
public class ConsumerExample {

    public static void main(String[] args) throws InterruptedException {
        RpcConfig rpc = ConfigUtils.loadConfig(RpcConfig.class, "rpc");
        System.out.println(rpc);
        //获取代理
        UserService userService = ServiceProxyFactory.getProxy(UserService.class);
        User user = new User();
        user.setName("yujiang");
        //调用
        User newUser = userService.getUser(user);
        if (newUser != null) {
            System.out.println(newUser.getName());
        }else {
            System.out.println("user == null");
            long number = userService.getNumber();
            System.out.println(number);
        }

    }
}
