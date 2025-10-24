//package com.lcwd.test.servicesJunit4;
//
//import org.junit.*;
//
//import java.util.Date;
//
//public class CalculatorServiceTest
//{
//    @BeforeClass
//    public static void init(){
//        System.out.println("Before all test cases:");
//        System.out.println("Started test: " + new Date());
//    }
//
//
//    //Before each test case: iss method ko run karo
//    @Before
//    public void beforeEach(){
//        System.out.println("This method is ran before each test case");
//    }
//
//    //After each test case: iss method ko run karo
//    @After
//    public void afterEach(){
//        System.out.println("This method is ran after each test case");
//    }
//
//
//    //test method of add two numbers
//    @Test
//    public void addTwoNumbersTest(){
//        //actual result == //expected result
//        System.out.println("addTwoNumbersTest");
//        int result = CalculatorService.addTwoNumbers(10,20);
//        int expected = 30;
//        Assert.assertEquals(expected,result);
//    }
//
//    @Test
//    public void sumAnyNumbersTest(){
//        System.out.println("sumAnyNumbersTest");
//        int result = CalculatorService.sumAnyNumbers(12, 13, 1, 3);
//        int expected = 29;
//        Assert.assertEquals(expected,result);
//    }
//
//    @AfterClass
//    public static void cleanup(){
//        System.out.println("After all test cases: ");
//        System.out.println("End test cases: " + new Date());
//    }
//
//}
