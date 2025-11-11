package com.kz.yandextechtest.entity.user;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Repository
@Slf4j
public class UserRepo {
    int DELAY = 3;
    public User findId(Long id){
        if(id==null) throw new RuntimeException("ID can't be null.");

        try{
            int secs=0;
            while(secs<DELAY) {
                System.out.print('.');
                Thread.sleep(1000L);secs++;
            }
            System.out.println(" ");
        }catch (Exception e){
            log.error("Something wrong with sleep. ",e);
        }
        if(id>100L) throw new RuntimeException("Not Found.");
        switch ((int)(long)id){
            case 0: return new User(0L,"John Doe","jd@gmail.com");
            case 1: return new User(1L,"Jane Doe","janed@gmail.com");
            default: return new User(id,"Name-"+id,"name_"+id+"@gmail.com");
        }
    }
}
