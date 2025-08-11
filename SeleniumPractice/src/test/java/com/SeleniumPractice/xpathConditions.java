package com.SeleniumPractice;

import java.util.List; 

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathConditions {
	WebDriver driver = new ChromeDriver();
	
	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}
	
	   //in "and" condition both conditions should satisfy
	public static void andCondition(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
//		highlight(driver , driver.findElement(By.xpath("//input[@maxlength >=10 and @name='name']")));
		List<WebElement> elements = driver.findElements(By.xpath("//input[@maxlength >=10 and @name='name']"));
	    for (WebElement element : elements) {
			highlight(driver , element);
		}
	}
	
	      //in "or" conditions any one of the conditions should satisfy
		public static void orCondition(WebDriver driver) {
			driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
//			highlight(driver , driver.findElement(By.xpath("//input[@maxlength >=10 and @name='name']")));
			List<WebElement> elements = driver.findElements(By.xpath("//input[@maxlength < 10 or @name='name']"));
		    for (WebElement element : elements) {
				highlight(driver , element);
			}
		    System.out.println(elements.size());
		}
		
		public static void notCondition(WebDriver driver) {
			driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
			List<WebElement> elements = driver.findElements(By.xpath("//input[not(@maxlength = 10)]"));
			for (WebElement webElement : elements) {
				highlight(driver , webElement);
				
			}
			System.out.println(elements.size());
		}

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
//		andCondition(driver);
//		orCondition(driver);
		notCondition(driver);

	}

}
