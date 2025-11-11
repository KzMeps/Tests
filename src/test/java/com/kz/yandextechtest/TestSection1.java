package com.kz.yandextechtest;

import com.kz.yandextechtest.entity.section_1.Basket;
import com.kz.yandextechtest.entity.section_1.Customer;
import com.kz.yandextechtest.entity.section_1.CustomerRepo;
import com.kz.yandextechtest.entity.section_1.Item;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


//@AllArgsConstructor
@ExtendWith(MockitoExtension.class)
class TestSection1 {
Section_1 testObj;
    @Mock
//    @InjectMocks
    CustomerRepo customerRepo;

    Basket basket;
    int discountPercent = 10;
    Customer customerValid;
    Customer customerOverMax;
    Customer customerNegative;
    @BeforeEach
    void setUp() {
        testObj = new Section_1(customerRepo);

        basket = new Basket();
        List<Item> items = new ArrayList<>();
        items.add(new Item(0L, 10000,0));
        items.add(new Item(1L, 20000,0));
        items.add(new Item(2L, 30000,0));
        basket.setItems(items);
        basket.setStatus(0);

        customerValid = new Customer(0,"John",discountPercent);
        customerOverMax = new Customer(0,"John",110);
        customerNegative = new Customer(0,"John",-10);
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    @DisplayName("Provide expected discount of correct customer and correct basket")
    void computeDiscountForBasketSuccess() {
        Customer customer = new Customer(0,"John",discountPercent);
        when(customerRepo.findById(0)).thenReturn(customerValid);
        Basket result = testObj.computeDiscountForBasket(basket,0);
        assertEquals(0, result.getStatus());
        for(var item:result.getItems()){
            System.out.println("Success item: "+item);
            int discountedAmount = item.getOriginalPrice()-item.getOriginalPrice()*discountPercent/100;
            assertEquals(discountedAmount,item.getDiscountedPrice());
        }
    }


    @Test
    @DisplayName("InValid customer")
    void checkCustomerInValid() {
        when(customerRepo.findById(5)).thenReturn(null);
        Basket result = testObj.computeDiscountForBasket(basket,5);
        assertEquals(2, result.getStatus());

        when(customerRepo.findById(1)).thenReturn(customerNegative);
        result = testObj.computeDiscountForBasket(basket,1);
        assertEquals(3, result.getStatus());

        when(customerRepo.findById(2)).thenReturn(customerOverMax);
        result = testObj.computeDiscountForBasket(basket,2);
        assertEquals(3, result.getStatus());
    }

    @Test
    @DisplayName("InValid basket")
    void invalidBasket() {
        Basket result = testObj.computeDiscountForBasket(null,1);
        assertEquals(1, result.getStatus());
    }
}