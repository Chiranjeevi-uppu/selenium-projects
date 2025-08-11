package com.SeleniumPractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HtmlControls {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		
		WebElement radM = driver.findElement(By.id("malerb")) ;
		WebElement radF = driver.findElement(By.id("femalerb")) ;
		WebElement checkEng = driver.findElement(By.id("englishchbx")) ;
		WebElement checkHin = driver.findElement(By.id("hindichbx")) ;
		
		if(radM.isSelected()) {
			Thread.sleep(2000);
			radF.click();
			Thread.sleep(2000);
			checkEng.click();
			Thread.sleep(2000);
			checkHin.click();
			Thread.sleep(2000);
			driver.findElement(By.linkText("Click here to navigate to the home page")).click();
			
		}

	}

}
