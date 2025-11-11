package com.kz.yandextechtest;

import com.kz.yandextechtest.entity.user.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@Slf4j
@AllArgsConstructor
public class YandexTechTestApplication {
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(YandexTechTestApplication.class, args);
    }

    @Bean
    public ApplicationRunner runner() {
        log.debug("Start Runner");
        return args -> {
            String testStr="test";
            System.out.println("The Str ["+testStr+"] is valid - " +test1(testStr));
            testStr="XXXX";
            System.out.println("The Str ["+testStr+"] is invalid - " +test1(testStr));
            long id =1;
            System.out.println("Get User by ID ["+id+"] Direct method " +userService.getUserById(id));
        };
    }

    public boolean test1(String inputStr) {
        return inputStr.equals("test");
    }

}
