package com.SeleniumPractice;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropDown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		highlight(driver , driver.findElement(By.id("course"))) ;
		Thread.sleep(2000);
		highlight (driver , driver.findElement(By.id("ide")));
		
		
	// code for  Single select dropDown 	
//		WebElement DropDown = driver.findElement(By.id("course"));
//		Select PrgmLang = new Select(DropDown);
//		
//		List <WebElement> options = PrgmLang.getOptions();
//		for(WebElement option : options ) {
//			System.out.println("options ->" + option.getText());		
//		}
//		
//		PrgmLang.selectByValue("java");
//		Thread.sleep(2000);
//		PrgmLang.selectByVisibleText("Dot Net");
//		Thread.sleep(2000);
//		PrgmLang.selectByIndex(4);
		
	//code for MultiSelect DropDown
		 WebElement MultiOpt = driver.findElement(By.id("ide"));
		 Select Options = new Select(MultiOpt);
		 Options.selectByIndex(0);
		 Thread.sleep(2000);
		 Options.selectByValue("ij");
		 Thread.sleep(2000);
		 Options.selectByVisibleText("NetBeans");
		 Thread.sleep(2000);
		 Options.deselectByValue("ec");
		 
		 List<WebElement> selectedOptions = Options.getAllSelectedOptions();
		 for (WebElement option : selectedOptions) {
			 System.out.println(option.getText());
		 }
		 

	}
	
	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}

}
