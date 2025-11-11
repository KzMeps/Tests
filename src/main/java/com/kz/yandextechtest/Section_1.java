package com.kz.yandextechtest;
/*
Вы — backend-разработчик в интернет-магазине.
Дела идут в гору и магазин решил повысить лояльность покупателей, предоставляя им персональные скидки.
К вам обратился product owner с задачей создать простую систему лояльности, которая предоставляет процентную скидку на корзину.
Размер скидки зависит от покупателя.
Аналитики уже определили, какие скидки должны быть предоставлены покупателям.


## Определения

Корзина - список покупок покупателя.

Покупка:
- id товара
- цена
- итоговая стоимость c учетом скидки

Скидка. Для покупателя может быть задан % скидки (целое число).


## Задача
Написать часть новой системы лояльности, которая:
- на вход получает id покупателя и корзину
- вычисляет и применяет скидки
- возвращает корзину, в которой учтены скидки. Скидка учитывается в стоимости покупки

*/

import com.kz.yandextechtest.entity.section_1.Basket;
import com.kz.yandextechtest.entity.section_1.Customer;
import com.kz.yandextechtest.entity.section_1.CustomerRepo;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;

@AllArgsConstructor
public class Section_1 {
    CustomerRepo customerRepo;
    @Bean
    public Basket computeDiscountForBasket(Basket basket, int customerId){

        if(basket == null) {
            Basket result = new Basket();
            result.setStatus(1);
            return result;
        }
        Customer customer = customerRepo.findById(customerId);
        if(customer==null) { // Customer NULL
            basket.setStatus(2);
            return basket;
        }

        /* customer has wrong discount */
        if(customer.getDiscount() < 0 || customer.getDiscount()>100) {
            basket.setStatus(3);
            return basket;
        }
        /* success **/
        for(var item: basket.getItems()){
            item.computeDiscount(customer.getDiscount());
        }
        basket.setStatus(0);
        return basket;
    }
}
