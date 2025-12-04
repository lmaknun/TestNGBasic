package com.training.testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations4 {

	@BeforeMethod
	public void before() {
		System.out.println("Class4 BeforeMethod");
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("Class4 BeforeTest 4");
	}
	
	
	@AfterMethod
	public void after() {
		System.out.println("Class4 AfterMethod");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("Class4 BeforeClass");
	}
	@Test
	public void test1() {
		System.out.println("Class4 Test1");
	}
	
	@Test
	public void test2() {
		System.out.println("Class4 Test2");
	}
}
