package com.SeleniumPractice;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class SwiggyInsta {
	public static void main (String args[]) throws InterruptedException {
		WebDriver driver = new ChromeDriver() ;
		driver.get("https://www.swiggy.com/instamart");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@class = '_3VnBa']")).click();
		Thread.sleep(3000);
//		cancel.click();
		driver.findElement(By.xpath("//*[@class = '_1AaZg']")).click();
		Thread.sleep(3000);
		WebElement searchBox = driver.findElement(By.xpath("//*[@type = 'search']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String[] fruits = {"Baby Banana (Baalehannu)" , "Snacky Indian Apples" , "Jackfruit Bulb (Halasinahannu)"};
		
		for (String fruit : fruits) {
			
		    searchBox.click();
		    searchBox.clear();
		    searchBox.sendKeys(fruit);
		    Thread.sleep(2000); 
		    searchBox.submit();
		    Thread.sleep(3000);
		    
		    By fruitLocator = By.xpath("//*[text()='" + fruit + "']");
		    List<WebElement> foundFruits = driver.findElements(fruitLocator);

		    if (!foundFruits.isEmpty()) {
		        WebElement product = foundFruits.get(0);
		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);
		    
		        WebElement addBtn = driver.findElement(
		            By.xpath("//*[text()='" + fruit + "']/following-sibling::div[3]//div[text()='ADD']")
		        );
		        addBtn.click();
		        System.out.println("Clicked ADD for: " + fruit);

		    } else {
		        System.out.println("Fruit not found: " + fruit);
		    }
		
	}
	driver.findElement(By.xpath("//div[text() = 'Go to Cart']")).click();
	Thread.sleep(2000);
//	int count = 
//	if(fruits.length == ) {
//		
//	}

}
	
	public static WebElement scrollToElement(By locator, WebDriver driver) {
	    WebElement element = driver.findElement(locator);
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", element);
	    return element;
	}


}
