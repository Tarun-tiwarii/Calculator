package org.example;

import junit.framework.Assert;
import junit.framework.TestCase;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class TestCalculator{


    @BeforeClass
    public static void BeforeTest(){
        System.out.println("Before Test");
    }
    @Before
    public  void AfterEveryTest(){
        System.out.println("=============");
    }
    @AfterClass
    public static void AfterTest(){
        System.out.println("After Test");
    }

    @Test
    public void AddTwoNumberTest(){

        int result = Calculator.AddTwoNumber(10,20);
        Assert.assertEquals(result,30);

    }
    @Test
    public void SubtractTwoNumberTest(){
        int result = Calculator.SubtractTwoNumber(50,1);
        Assert.assertEquals(result,49);
    }


    @Test
    public void MultiplyTwoNumberTest(){
        int result = Calculator.MultiplyTwoNumber(10,10);
        Assert.assertEquals(result,100);
    }

    @Test
    public void DivideTwoNumberTest(){
        int result = Calculator.DivideTwoNumber(10,5);
        Assert.assertEquals(result,2);
    }

    @Test
    public void AddAllNumbersTest(){
        int result = Calculator.AddAllNumbers(5,5,10,10,20);
        Assert.assertEquals(result,50);
    }






}
