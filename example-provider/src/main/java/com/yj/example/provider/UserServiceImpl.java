package com.yj.example.provider;

import com.yj.example.model.User;
import com.yj.example.service.UserService;

/**
 * 用户服务实现类
 */
public class UserServiceImpl implements UserService {

    @Override
    public User getUser(User user) {
        System.out.println("用户名:"+user.getName());
        return user;
    }
}
