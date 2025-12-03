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

public class TC_93 extends BaseClass1{

	@Test	
	public void validlogin() throws Throwable {
		test=extent.createTest("TC_93: Login through Customer Details");
        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
		
		driver.findElement(By.xpath("//div[@class='loginform sigin_main']//input[@id='email']")).sendKeys("trademart01@yopmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("ravi8080@");
		driver.findElement(By.xpath("//button[@id='submitLogin']")).click();
		WebElement validation=driver.findElement(By.xpath("//span[@id='loginerr']"));
		System.out.println(validation.getText());
		//Assert.assertEquals(validation.getText(), "Your account is not activate yet. Please check your mail to activate.");
		//Assert.assertEquals(validation.getText(), "Your account is not activate yet. Please check your mail to activate.");
	}
	

	}


