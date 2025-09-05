package com.example.dependency.injection;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class FoodTest {
    @Autowired
    private Food food;
    @Test
    public void  testFood(){
        log.info("{}",food);
        Assertions.assertNotNull(food);
    }

    @Test
    public void  testKnife(){
        log.info("{}",food.getKnife());
    }

}
