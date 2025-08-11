package com.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathAttributes {
	
	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}
	
	public static void Attribute(WebDriver driver) throws Exception {
		driver.get("https://www.w3schools.com/");
		highlight(driver , driver.findElement(By.xpath("//h1[@class ='learntocodeh1']")));	
		highlight(driver , driver.findElement(By.xpath("//a[@class ='user-anonymous tnb-login-btn w3-bar-item w3-btn bar-item-hover w3-right ws-light-green ga-top ga-top-login']")));

		Thread.sleep(2000);
		WebElement element =  driver.findElement(By.xpath("//div[@id = 'tnb-google-search-mobile-show']"));	
		// js executor for element click
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

	}

	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		Attribute(driver);

	}
	
	
	



}
