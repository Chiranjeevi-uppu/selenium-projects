package com.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class handleFrames {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		Thread.sleep(2000);
		driver.findElement(By.id("name")).sendKeys("hello");
		driver.switchTo().frame("frm1");
		Select courseName = new Select(driver.findElement(By.id("course")));
		Thread.sleep(2000);
		courseName.selectByVisibleText("Java");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		Thread.sleep(2000);
		driver.findElement(By.id("name")).sendKeys("chiruu");
		Thread.sleep(2000);
		
		//switching to 2nd frame
//		driver.switchTo().frame("frm2");
//		driver.findElement(By.id("firstName")).sendKeys("naga");
//		Thread.sleep(2000);
//		driver.switchTo().defaultContent();
//		Thread.sleep(2000);
		
		//switching to 3rd frame
		driver.switchTo().frame("frm3");
		Thread.sleep(2000);
		driver.switchTo().frame("frm1");
		Select courseDD = new Select(driver.findElement(By.id("course")));
		Thread.sleep(2000);
		courseDD.selectByVisibleText("Javascript");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frm3");
		Thread.sleep(2000);
		driver.switchTo().frame("frm2");
		driver.findElement(By.id("lastName")).sendKeys("naga venkata");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		driver.findElement(By.id("name")).sendKeys("last text");
		

		
//		driver.quit();
	}

}
