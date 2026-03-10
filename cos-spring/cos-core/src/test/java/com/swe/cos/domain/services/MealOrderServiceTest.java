package com.swe.cos.domain.services;

import com.swe.cos.domain.entities.MealOrder;
import com.swe.cos.domain.services.impl.MealOrderServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Incubating;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class MealOrderServiceTest {


    @InjectMocks
    private MealOrderServiceImpl mealOrderService;


    @Test
    void deliverTimeShouldBeAtTheFirstQuarterOfEveryHour(){
     //arrange
        var now = LocalDateTime.now();
        log.info("now: {}",now);
        var expected = now.withMinute(15).withSecond(0).withNano(0);
        MealOrder order = new MealOrder();
        order.setRequiredDeliveryTime(now);
        //act
        this.mealOrderService.initDeliveryTime(order);
        log.info("order delivery time : {}",order.getRequiredDeliveryTime());
        //assert
        Assertions.assertEquals(expected, order.getRequiredDeliveryTime());

    }
}
