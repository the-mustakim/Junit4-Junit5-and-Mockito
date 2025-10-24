package com.lcwd.test.servicesJunit5;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AssertExample {

    // What is Assertion?
    // Validating the actual result, with expected result

    @Test
    public void test1(){
        System.out.println("Testing some assertion methods");
        float actual = 12;
        Float expected = 12.0f;

        int []actualArray = {1,2,3,4};
        int []expectedArray = {1,2,3,4};

        //Assertions.assertArrayEquals(expectedArray,actualArray);
        //Assertions.assertEquals(expected,actual);

        String s1 = new String("Sajid");
        String s2 = s1;
        //Assertions.assertSame(s1,s2);

        boolean value = true;
        //Assertions.assertTrue(value);

        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(1,2,3,4,5);

        //Assertions.assertIterableEquals(list1,list2);

        Assertions.assertThrows(RuntimeException.class, ()->{
            throw new RuntimeException("This is throwing the runtime exception...");
        });



    }



}
