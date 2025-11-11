package com.kz.yandextechtest;

import com.kz.yandextechtest.entity.user.User;
import com.kz.yandextechtest.entity.user.UserRepo;
import com.kz.yandextechtest.entity.user.UserService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.platform.commons.util.FunctionUtils.where;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@Slf4j
class YandexTechTestApplicationTest {
    YandexTechTestApplication testObj;
    String validStr;
    String invalidStr;

    @InjectMocks
    UserService userService;

    @Mock
    UserRepo userRepo;

    @BeforeEach
    void setUp() {
        testObj = new YandexTechTestApplication(userService);
        validStr = "test";
        invalidStr = "non_test";
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    @DisplayName("Valid String - should return true")
    void validStrOfTest1() {
        assertTrue(testObj.test1(validStr));
    }

    @Test
    @DisplayName("invalid String - should return true")
    void invalidStrOfTest1() {
        assertFalse(testObj.test1(invalidStr));
    }

    @Test
    @DisplayName("test Mocked Repo")
    void getUserDirect() {
        User user1 = new User(1L, "Section_1 1", "test_1@gmail.com");
        when(userRepo.findId(1L)).thenReturn(user1);
        User testedUser = userService.getUserById(1L);
        assertEquals(user1, testedUser);
    }

    @Test
    @DisplayName("test Mocked Repo Exception")
    void getUserDirectNotFound() {

        when(userRepo.findId(10L)).thenThrow(new RuntimeException("Not found"));

        when(userRepo.findId(null)).thenThrow(new RuntimeException("ID Can't be null"));

        assertThrowsExactly(RuntimeException.class, () -> userService.getUserById(10L));
        assertThrowsExactly(RuntimeException.class, () -> userService.getUserById(null));
    }

    @Test
    @DisplayName("test Mocked Repo Async")
    void getUserAsync() throws ExecutionException, InterruptedException, TimeoutException {
        User user1 = new User(1L, "Section_1 1", "test_1@gmail.com");
        when(userRepo.findId(1L)).thenReturn(user1);
        CompletableFuture<User> resultAsync = userService.getUserByIdAsync(1L);
        User testedUser = resultAsync.get(5, TimeUnit.SECONDS);
        assertEquals(user1, testedUser);
    }

    @Test
    @DisplayName("test Mocked Repo Mono")
    void getUserMono() {
        User user1 = new User(1L, "Section_1 1", "test_1@gmail.com");
        when(userRepo.findId(1L)).thenReturn(user1);
        log.debug("Start Mono User Service");
        Mono<User> testedUser = userService.getUserByIdMono(1L);
        log.debug("End Mono User Service");
        StepVerifier.create(testedUser)
                .expectNext(user1)
                .verifyComplete();
    }
}