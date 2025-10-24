package com.lcwd.test.servicesJunit5;

import com.lcwd.test.services.CalculatorService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorServiceTestJunit5{

    //Execute logic before all the test cases
    @BeforeAll
    public static void init(){
        System.out.println("This is running before all the test cases :This is single time logic");
    }

    //Execute logic after all the test cases are executed
    @AfterAll
    public static void cleanUp(){
        System.out.println("This is running after all the test cases: clean up logic");
    }

    //Before each test case logic
    @BeforeEach
    public void beforeEach(){
        System.out.println("This method is running before each method is getting executed..");
    }

    //After each test case logic
    @AfterEach
    public void afterEach(){
        System.out.println("This method is running after each method is getting executed...");
    }

    @Test
    //@Disabled //This will disable this test case from running
    public void addTwoNumbersTest(){
        //actual result == //expected result
        System.out.println("addTwoNumbersTest");
        int result = CalculatorService.addTwoNumbers(10,20);
        int expected = 30;
        Assertions.assertEquals(expected,result);
    }

    @Test
    @DisplayName("This annotation is for adding a display name of the annotation")
    public void sumAnyNumbersTest(){
        System.out.println("sumAnyNumbersTest");
        int result = CalculatorService.sumAnyNumbers(12, 13, 1, 3);
        int expected = 29;
        Assertions.assertEquals(expected,result,"This is failure message printed after the failure of the test case");
    }

    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,2,4",
            "5,2,1",
    })
    public void test(int a, int b, int expected){
        Assertions.assertEquals(expected, a + b);
    }


}