//package com.kz.yandextechtest.entity.user;
//
//
//import lombok.AllArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PatchMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RestController;
//import reactor.core.publisher.Mono;
//
//import java.util.concurrent.CompletableFuture;
//
//@RestController
//@Slf4j
//@AllArgsConstructor
//public class UserController {
//    UserService userService;
//    @GetMapping("/user/direct/{id}")
//    public User getUserDirtect(@PathVariable Long id){
//        log.debug("Direct request START");
//        User user = userService.getUserById(id);
//        log.debug("Direct request END");
//        return user;
//    }
//
//    @GetMapping("/user/mono/{id}")
//    public Mono<User> getUserMono(@PathVariable Long id){
//        log.debug("Mono request START");
//        Mono<User> userMono = userService.getUserByIdMono(id);
//        log.debug("Mono request END");
//        return userMono;
//    }
//
//    @GetMapping("/user/async/{id}")
//    public CompletableFuture<User> getUserAsyn(@PathVariable Long id){
//        log.debug("Asynс request START");
//        CompletableFuture<User> userCompletableFuture = userService.getUserByIdAsync(id);
//        log.debug("Asynс request END");
//        return userCompletableFuture;
//    }
//}
