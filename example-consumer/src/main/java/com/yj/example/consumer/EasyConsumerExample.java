package com.yj.example.consumer;


import com.yj.example.model.User;
import com.yj.example.service.UserService;
import com.yj.yurpc.proxy.ServiceProxyFactory;

/**
 * 简易服务消费者示例
 */
public class EasyConsumerExample {

    public static void main(String[] args) {
        // todo 需要获取 UserService 的实现类对象
//        UserService userService = null;
        //获取UserService对象
        UserServiceProxy userService = new UserServiceProxy();
//        UserService userService = ServiceProxyFactory.getProxy(UserService.class);
        User user = new User();
        user.setName("yj");
        // 调用
        User newUser = userService.getUser(user);
        if (newUser != null) {
            System.out.println(newUser.getName());
        } else {
            System.out.println("user == null");
        }
    }
}
