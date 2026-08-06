package com.yj.example.service;

import com.yj.example.model.User;

/**
 * 用户服务
 */
public interface UserService {

    /**
     * 获取用户信息
     * @param user
     * @return
     */
    User getUser(User user);

    /**
     * 获取数字
     */
    default short getNumber(){
        return 1;
    }
}
