package com.SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathOperator {

	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}
	
	public static void greaterthanOperator(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html#google_vignette");
		highlight(driver ,driver.findElement(By.xpath("//input[@maxlength > 6]")));
		List<WebElement> elements = driver.findElements(By.xpath("//input[@maxlength > 6]"));
		for (WebElement webElement : elements) {
			highlight(driver , webElement);
		}
	}
	
//	public static void EqualOperator(WebDriver driver) throws Exception {
//		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html#google_vignette");                         	
//	    highlight(driver ,driver.findElement(By.xpath("//input[@name='name']")));
//	    List<WebElement> elements = driver.findElements(By.xpath("//input[@name='name']"));
//	    String[] values = {"John Doe", "Alice Smith"};
//	    for (WebElement element : elements) {    	
//			highlight(driver , element);
//			Thread.sleep(2000);
//			element.sendKeys("chiru");
//		}
	    
//	    for (int i = 0; i < elements.size(); i++) {
//	        highlight(driver, elements.get(i));  // Highlight each element
//	        Thread.sleep(1000);  // Optional: Pause to see highlight effect
//	        elements.get(i).sendKeys(values[i]);  // Send different values
//	    }    
//	}
	

	public static void main(String[] args)throws Exception {
		
		WebDriver driver = new ChromeDriver();
//		EqualOperator(driver);
		greaterthanOperator(driver);

	}

}
