package com.training.testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;

public class Annotations1 {

	@BeforeMethod
	public void before() {
		System.out.println("Class1 BeforeMethod");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("Class1 BeforeClass");
	}
	
	
	@AfterMethod
	public void after() {
		System.out.println("Class1 AfterMethod");
	}
	@Test
	public void test1() {
		System.out.println("Class1 Test1");
	}
	
	@Test
	public void test2() {
		System.out.println("Class1 Test2");
	}
}
