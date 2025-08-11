package com.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathFunctions {
	
	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}
	
	public static void textFunc(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		WebElement element = driver.findElement(By.xpath("//label[text() = 'Email']"));
		highlight (driver , element);
	}
	
	public static void containsFunc(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//given partial text as value(in into)
		WebElement element = driver.findElement(By.xpath("//a[contains(text() , 'in into')]"));
		highlight (driver , element);
	}
	
	public static void startsWithFunc(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//given partial text as value(in into)
		WebElement element = driver.findElement(By.xpath("//div[starts-with(@class , 'container s')]  "));
		highlight (driver , element);
	}
	
	public static void normalizeSpaceFunc(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//given partial text as value(in into)
		WebElement element = driver.findElement(By.xpath("//label[normalize-space(text()) = 'First Name'] "));
		highlight (driver , element);
	}
	
	public static void lastFunc(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//given partial text as value(in into)
		WebElement element = driver.findElement(By.xpath("(//table[@id = 'contactList']/tbody/tr)[last()]"));
		highlight (driver , element);
	}
	
	public static void positionFunc(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//given partial text as value(in into)
		WebElement element = driver.findElement(By.xpath("(//table[@id = 'contactList']/tbody/tr)[position() = 5]"));
		highlight (driver , element);
	}
	
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
//		textFunc(driver);
//		containsFunc(driver);
//		startsWithFunc(driver);
//		normalizeSpaceFunc(driver);
//		lastFunc(driver);		
		positionFunc(driver);
		
	}
}
