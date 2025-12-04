package com.training.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations2 {

	@BeforeMethod
	public void before() {
		System.out.println("Class2 BeforeMethod");
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("Class2 BeforeTest 2");
	}
	
	
	@AfterMethod
	public void after() {
		System.out.println("Class2 AfterMethod");
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("Class2 AfterClass");
	}
	@Test
	public void test1() {
		System.out.println("Class2 Test1");
	}
	
	@Test
	public void test2() {
		System.out.println("Class2 Test2");
	}
	
	
}
