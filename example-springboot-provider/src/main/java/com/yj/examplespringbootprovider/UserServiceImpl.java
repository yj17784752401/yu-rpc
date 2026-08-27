package com.yj.examplespringbootprovider;

import com.yj.example.model.User;
import com.yj.example.service.UserService;
import com.yj.yurpcspringbootstarter.annotation.RpcService;
import org.springframework.stereotype.Service;

@Service
@RpcService
public class UserServiceImpl implements UserService {

    @Override
    public User getUser(User user) {
        System.out.println("用户名:" + user.getName());
        return user;
    }
}
