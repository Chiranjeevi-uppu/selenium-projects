package com.SeleniumPractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class handlingAlerts {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testpages.herokuapp.com/styled/alerts/alert-test.html");
		Thread.sleep(2000);
		
	//simple alert
//		driver.findElement(By.id("alertexamples")).click();
//		Thread.sleep(2000);
//		System.out.println(driver.switchTo().alert().getText());
//		Thread.sleep(2000);
//		driver.switchTo().alert().accept();
		
	//comfirmation alert
//		driver.findElement(By.id("confirmexample")).click();
//		Thread.sleep(2000);
//		System.out.println(driver.switchTo().alert().getText());
//		Thread.sleep(2000);
//		driver.switchTo().alert().accept();
//		Thread.sleep(2000);
	//dismiss alert
//		driver.findElement(By.id("confirmexample")).click();
//		Thread.sleep(2000);
//		System.out.println(driver.switchTo().alert().getText());
//		Thread.sleep(2000);
//		driver.switchTo().alert().dismiss();
		
	//prompt Alert
		driver.findElement(By.id("promptexample")).click();
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(2000);
		driver.switchTo().alert().sendKeys("Hello Chiru");
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		WebElement text = driver.findElement(By.id("promptexplanation"));
		Thread.sleep(2000);
		System.out.println("input text -->" + text.getText());
		Thread.sleep(2000);
		driver.quit();		

	}

}
