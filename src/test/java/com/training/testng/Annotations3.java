package com.training.testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotations3 {

	@BeforeMethod
	public void before() {
		System.out.println("Class3 BeforeMethod");
	}
	
//	@BeforeTest
//	public void beforeTest() {
//		System.out.println("Class3 BeforeTest");
//	}
	
	
	@AfterMethod
	public void after() {
		System.out.println("Class3 AfterMethod");
	}
	
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Class3 Before Suite");
	}
	@Test
	public void test1() {
		System.out.println("Class3 Test1");
	}
	
	@Test
	public void test2() {
		System.out.println("Class3 Test2");
	}
}
