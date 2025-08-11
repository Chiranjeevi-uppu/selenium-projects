package com.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class XPath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         WebDriver driver = new ChromeDriver();
         xPath(driver);        
	}
	
	public static void xPath(WebDriver driver) {
		driver.get("https://www.w3schools.com/");
		
		//absolute xpath
		highlight(driver , driver.findElement(By.xpath("/html/body/div[2]/div[1]/a[1]")));

		//relative xpath
		highlight(driver , driver.findElement(By.xpath("//a[@title='Exercises and Quizzes']")));
	}	
	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}

}
