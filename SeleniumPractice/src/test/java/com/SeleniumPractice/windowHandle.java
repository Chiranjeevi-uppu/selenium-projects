package com.SeleniumPractice;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandle {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub;
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		
	//single Window
		
//		String parentWindow = driver.getWindowHandle(); //storing current(main) window
//		System.out.println("parent window --> " + parentWindow + " " +  driver.getTitle());
//        driver.findElement(By.id("newWindowBtn")).click();
//        Set<String> windowHandles = driver.getWindowHandles();
//        for (String  windowHandle : windowHandles) {
//     
//        	if(!windowHandle.equals(parentWindow)) {
//        		driver.switchTo().window(windowHandle);
//        		System.out.println("windows -->" + windowHandle + " " + driver.getTitle());
//        		driver.manage().window().maximize();
//        		driver.findElement(By.id("firstName")).sendKeys("Hello chiru");
//        		Thread.sleep(2000);
//        		driver.close();
//        	}
//        	
//		}
//        
//        driver.switchTo().window(parentWindow);
//        driver.findElement(By.id("name")).sendKeys("this is parent window");
//        Thread.sleep(2000);
//        driver.quit();
		
	// single Tab
		String parentWindow = driver.getWindowHandle();
		driver.findElement(By.id("newTabBtn")).click();
		Set<String> handleTabs = driver.getWindowHandles();
		for (String handleTab : handleTabs ) {
			if(!handleTab.equals(parentWindow)) {
				driver.switchTo().window(handleTab);
				System.out.println("Tab title" + " "+ handleTab + driver.getTitle());
				Thread.sleep(2000);
				driver.findElement(By.id("alertBox")).click();
				Thread.sleep(2000);
				driver.switchTo().alert().accept();
				Thread.sleep(2000);
				driver.close();

			}
		}
		
		driver.switchTo().window(parentWindow);
		Thread.sleep(2000);
        driver.findElement(By.id("name")).sendKeys("new tab closed");
        Thread.sleep(2000);
        driver.quit();

		
	}

}
