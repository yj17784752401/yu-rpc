package com.yj.example.consumer;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.yj.example.model.User;
import com.yj.example.service.UserService;
import com.yj.yurpc.model.RpcRequest;
import com.yj.yurpc.model.RpcResponse;
import com.yj.yurpc.serializer.JdkSerializer;
import com.yj.yurpc.serializer.Serializer;
import com.yj.yurpc.serializer.SerializerFactory;
import com.yj.yurpc.serializer.SerializerKeys;

import java.io.IOException;

/**
 * 静态代理（实现接口的方法，http形式发送请求，而不是通过方法调用）
 */
public class UserServiceProxy implements UserService {

    @Override
    public User getUser(User user) {

        //指定序列化器
//        JdkSerializer serializer = new JdkSerializer();
        Serializer serializer = SerializerFactory.getInstance(SerializerKeys.JSON);
        //发请求
        RpcRequest rpcRequest = RpcRequest.builder()
                .serviceName(UserService.class.getName())
                .methodName("getUser")
                .parameterTypes(new Class[]{User.class})
                .args(new Object[]{user})
                .build();
        try {
            byte[] bodyBytes = serializer.serialize(rpcRequest);
            byte[] result;
            try(HttpResponse httpResponse = HttpRequest.post("http://localhost:8080")
                        .body(bodyBytes)
                        .execute()) {
                result = httpResponse.bodyBytes();
            }
            RpcResponse rpcResponse = serializer.deserialize(result, RpcResponse.class);
            return (User) rpcResponse.getData();
        }catch (IOException e){
            e.printStackTrace();
        }

        return null;
    }
}
