package TestCases_958_966;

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

public class TC_959 extends BaseClass1{

	    @Test(priority = 1)
	    public void login() throws InterruptedException {
	    	test=extent.createTest("TC_959:  Edit Personal info link");
	        // Click on Log in
	        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//div[@class='loginform sigin_main']//input[@id='email']")).sendKeys("trademart02@yopmail.com");
	        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("123456789");
	        driver.findElement(By.xpath("//button[@id='submitLogin']")).click();
	       
	    }
	    @Test(priority=2)
	    public void personalinfo() {
	    	WebElement editbutton=driver.findElement(By.xpath("//a[normalize-space()='Edit Personal Info']"));
	    	editbutton.click();
	    	driver.findElement(By.xpath("//input[@id='contactNo']")).sendKeys("1234567890");
	    	driver.findElement(By.xpath("//input[@id='companyWebsite']")).sendKeys("www.Strigentech.com");
	    	driver.findElement(By.xpath("//textarea[@id='description']")).sendKeys("Testing the personal information details and edit the details of the person");
	    	driver.findElement(By.xpath("//button[@id='editProfile']")).click();
	    }



}
