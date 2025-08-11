package com.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.JavascriptExecutor;

public class TestPractice {

	public static void main(String[] args) throws InterruptedException {
		
//		System.out.println("hello chiru");
//		WebDriver driver = new FirefoxDriver();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://github.com/login");
		
		Thread.sleep(2000);	
		WebElement textBox = driver.findElement(By.id("login_field"));
		
	//performing actions on text box using methods
//		WebElement textBox = driver.findElement(By.id("login_field"));
//		if(textBox.isDisplayed()) {
//			Thread.sleep(2000);
//			highlight(driver ,driver.findElement(By.id("login_field")));
//			if(textBox.isEnabled()) {
//				Thread.sleep(2000);
//				textBox.sendKeys("CHIRU");
//				Thread.sleep(2000);
//				textBox.clear();			
//			}else {
//				System.err.println("text box is not enabled");
//			}
//			
//		}else {
//			System.err.println("text box is not displayed");			
//			
//		}
		
		
	//finding WebElements using locators 
//		highlight(driver ,driver.findElement(By.id("login_field")));
//		Thread.sleep(2000);
//		highlight(driver ,driver.findElement(By.id("forgot-password")));
//        Thread.sleep(2000);
//        highlight(driver , driver.findElement(By.name("password")));
//        Thread.sleep(2000);
//        highlight(driver , driver.findElement(By.className("header-logo")));
//        Thread.sleep(2000);
//        highlight(driver , driver.findElement(By.partialLinkText("Create an")));
//        Thread.sleep(2000);
//        highlight(driver , driver.findElement(By.tagName("h1")));

	}
	
	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}
}
