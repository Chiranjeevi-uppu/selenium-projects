package com.SeleniumPractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigations {
	public static void main(String args[]) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		WebElement searchBox = driver.findElement(By.name("q"));
		Thread.sleep(2000);
		searchBox.sendKeys("Chiru pictures");
		Thread.sleep(2000);
		searchBox.submit();
		Thread.sleep(2000);
		driver.navigate().to("https://www.facebook.com/login/");
		Thread.sleep(2000);
		WebElement EmailBox = driver.findElement(By.id("email"));
		Thread.sleep(2000);
		EmailBox.sendKeys("chiru@yahoo.in");
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
