package com.SeleniumPractice;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingScreenshots {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
    // capturing whole web page
//		File scrFile = driver.getScreenshotAs(OutputType.FILE);
//		File destFile = new File("./screenshots/img1.png");
//		FileUtils.copyFile(scrFile, destFile);
//		System.out.println("screen shot saved");
		
	//capturing web element	
		WebElement element = driver.findElement(By.name("email"));
		File scrFile = element.getScreenshotAs(OutputType.FILE);
		File destFile = new File("./screenshots/elemen_email.png");
		FileUtils.copyFile(scrFile, destFile);
		System.out.println("screen shot saved");
		driver.quit();
	}

}
