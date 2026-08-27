package com.yj.examplespringbootconsumer;

import com.yj.yurpcspringbootstarter.annotation.EnableRpc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRpc(needServer = false)
public class ExampleSpringBootConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExampleSpringBootConsumerApplication.class, args);
    }
}
