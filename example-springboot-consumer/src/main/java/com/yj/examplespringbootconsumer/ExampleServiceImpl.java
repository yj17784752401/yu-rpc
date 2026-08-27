package com.yj.examplespringbootconsumer;

import com.yj.example.model.User;
import com.yj.example.service.UserService;
import com.yj.yurpcspringbootstarter.annotation.RpcReference;
import org.springframework.stereotype.Service;

@Service
public class ExampleServiceImpl {

    @RpcReference
    private UserService userService;

    public void test(){
        User user = new User();
        user.setName("yujiang283");
        User resultUser = userService.getUser(user);
        System.out.println(resultUser.getName());
    }
}
