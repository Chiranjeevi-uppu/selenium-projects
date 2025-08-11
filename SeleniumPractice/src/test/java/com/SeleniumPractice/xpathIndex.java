package com.SeleniumPractice;

import org.openqa.selenium.By; 
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathIndex {
	
	public static void highlight(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red; background:yellow')", element);
	}
	
	public static void tableRow(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		highlight(driver , driver.findElement(By.xpath("//table[@id = 'contactList']/tbody/tr[2]")));

	}
	
	public static void individualShellInTable(WebDriver driver) {
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		highlight(driver , driver.findElement(By.xpath("(//table[@id = 'contactList']/tbody/tr[3]/td)[4]")));

	}

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		tableRow(driver);
//		individualShellInTable(driver);

	}

}
