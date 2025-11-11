package com.kz.yandextechtest.entity.section_1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Basket {
    Long id;
    List<Item> items = new ArrayList<>();
    int status;

}
