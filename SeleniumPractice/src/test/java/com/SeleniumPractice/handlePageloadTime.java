package com.SeleniumPractice;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlePageloadTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

		//max time i given for pageLoad is 1-minute 
        driver.manage().timeouts().pageLoadTimeout(1, TimeUnit.MINUTES);
        
        //pageLoad time starts here
        Instant startTime = Instant.now();
        System.out.println("start time ->" + startTime.toString());
        
        //browser opened
        driver.get("https://www.facebook.com/login/");
        
       //pageLoad time ends here 
       Instant endTime = Instant.now();
       System.out.println("start time ->" + endTime.toString());
       
       //calculation of duration between start time and end time 
       Duration duration = Duration.between(startTime, endTime);
       System.out.println("pageLoad time -->" + duration.toMillis());
       
       driver.quit();
        
//        try {
//            driver.get("https://www.facebook.com/login/");
//            System.out.println("successfully reached");
//        }
//        catch(TimeoutException e){
//        	System.out.println("time reached out");
//        }
	}

}
