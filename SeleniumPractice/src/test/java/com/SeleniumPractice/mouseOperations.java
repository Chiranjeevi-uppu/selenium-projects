package com.SeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class mouseOperations {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
        WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.get("https://www.orangehrm.com/");
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);
        //new code
        try {
            // Hover over 'Solutions'
            WebElement solutions = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Solutions']")));
            actions.moveToElement(solutions).perform();
            Thread.sleep(1000); // Small delay for menu to appear

            // Hover over 'Talent Management'
//            WebElement talentManagement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[normalize-space(text())='Talent Management']")));
            WebElement talentManagement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='secondary-menu']/child::ul/child::li/following-sibling::li[normalize-space(text()) ='Talent Management']")));
            actions.moveToElement(talentManagement).perform();
            Thread.sleep(3000);

            // Hover over 'Onboarding' and Click
            WebElement onboarding = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='platform-menu-title']/child::h6/following-sibling::h6/child::a[text()='Onboarding']")));

//            WebElement onboarding = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='platform-menu-title']/child::h6/following-sibling::h6/child::a[text()='Onboarding']")));
            actions.moveToElement(onboarding).click().perform();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } 
        
        
//        actions
//        .moveToElement(driver.findElement(By.xpath("//a[text() ='Solutions']")))
//        .moveToElement(driver.findElement(By.xpath("//li[normalize-space (text())='Talent Management']")))
//        .moveToElement(driver.findElement(By.xpath("//div[@class='platform-menu-title']/child::h6/following-sibling::h6/child::a[text() = 'Onboarding']")))
//
//        .click()
//        .perform();
        
        
      
        
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
//        
//        driver.findElement(By.name("password")).sendKeys("admin123");
//        Thread.sleep(2000);       
//        driver.findElement(By.xpath("//button[@type = 'submit']")).click();
	}


}
