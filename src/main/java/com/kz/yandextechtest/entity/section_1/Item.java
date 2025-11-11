package com.kz.yandextechtest.entity.section_1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class Item {
    Long id;
    Integer originalPrice;
    Integer discountedPrice;
    public int computeDiscount(int discount){
        int discountAmount = this.originalPrice*discount/100;
        this.discountedPrice= this.originalPrice-discountAmount;
        return this.discountedPrice;
    }
}
