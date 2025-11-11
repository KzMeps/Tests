package com.kz.yandextechtest.entity.section_1;

import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepo {
 //   public Customer findById(int id){
//         return new Customer();
//        }

    public Customer findById(int id){
        switch(id){
            case 0: return new Customer(0,"John", 10);
            case 1: return new Customer(1,"Jane", 20);
            default: return null;
        }
    }
}
