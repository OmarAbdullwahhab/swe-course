package com.swe.cos.domain.entities;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashSet;

class MealOrderTest {

    private  MealOrder order = new MealOrder();
    private  MealOrder emptyOrder = new MealOrder();

    @BeforeEach
    void setUp() {
        var items = new HashSet<MenuItem>();
        var mitm = new MenuItem();
        mitm.setPrice(new BigDecimal("100.75"));
        items.add(mitm);
        mitm = new MenuItem();
        mitm.setPrice(new BigDecimal("120.50"));
        items.add(mitm);
        order.setMenuItems(items);
    }

    @Test
    void whenMenuItemsNotEmpty_thenTotalPriceIsSumOfPrices() {
        //arrange
        var expected = new BigDecimal("100.75").add(new BigDecimal("120.50"));
        //act
        order.calculateTotalPrice();
        //assert
        Assertions.assertEquals( expected, order.getTotalPrice());
    }

    @Test
    void whenMenuItemsArEmpty_thenTotalPriceShouldBeZero(){
        var expected = BigDecimal.ZERO;
        emptyOrder.calculateTotalPrice();
        Assertions.assertEquals(expected, emptyOrder.getTotalPrice());
    }
}