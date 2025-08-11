package com.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementProps {
	
	public static void main (String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://github.com/login");
		WebElement element = driver.findElement(By.id("login_field"));
		element.sendKeys("hello chiru");
		System.out.println(element.getAttribute("value"));
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.quit();
	}

}
