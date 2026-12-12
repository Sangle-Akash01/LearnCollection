package com.lib._javaProject;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class myFirstJnitJupiterTest
{

    private final myFirstJnitJupiter mfjjt = new myFirstJnitJupiter();

    @Test
    void testAddition(){
      assertEquals(40,mfjjt.addition(20,20),"test passed successfully");
    }
}
