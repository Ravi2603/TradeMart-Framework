package TestCases_93_105;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_96 extends BaseClass1{
	
	@Test	
	public void invalidlogin() {
		test=extent.createTest("TC_96: Login through Customer Details");
        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
		
		driver.findElement(By.xpath("//div[@class='loginform sigin_main']//input[@id='email']")).sendKeys("trademart01@yopmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("ravi8080@");
		driver.findElement(By.xpath("//button[@id='submitLogin']")).click();
		
		WebElement validation=driver.findElement(By.xpath("//span[@id='loginerr']"));
		//Assert.assertEquals(validation.getText(), "You have entered invalid username or password.");
		//Assert.assertEquals(validation.getText(), "You have entered invalid username or password");
		
	}
	

	}

