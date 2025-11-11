package com.kz.yandextechtest.entity.user;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
@AllArgsConstructor
public class UserService {
    UserRepo userRepo;

    public User getUserById(Long id) {
        return userRepo.findId(id);
    }

    public CompletableFuture<User> getUserByIdAsync(Long id) {
        return CompletableFuture.supplyAsync(() -> userRepo.findId(id));
    }

    public Mono<User> getUserByIdMono(Long id) {
        return Mono.fromCallable(() -> userRepo.findId(id)).subscribeOn(Schedulers.boundedElastic());
    }
}
