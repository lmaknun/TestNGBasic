package com.training.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGDay1 {
	static WebDriver driver;
	
	@BeforeMethod
	public void before() {
		if(driver==null) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.get("https://selenium-prd.firebaseapp.com/");
		driver.manage().window().maximize();
		}
	}
	
	@Test
	public void loginwithCredentials() {
		WebElement username = driver.findElement(By.id("email_field"));
		waitforElement(username, 10);
		username.sendKeys("admin123@gmail.com");
		WebElement password = driver.findElement(By.id("email_field"));
		password.sendKeys("admin123");
	}
	@Test
	@Parameters({"username","password"})
	public void loginwithInvalidCredentials(String username, String password) {
		WebElement email = driver.findElement(By.id("email_field"));
		email.sendKeys(username);
		WebElement epassword = driver.findElement(By.id("email_field"));
		epassword.sendKeys(password);
	}
	
	@AfterMethod
	public void after() {
		driver.close();
		driver=null;
	}
	
	public static void waitforElement(WebElement element, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.until(ExpectedConditions.visibilityOf(element));
	}

}
