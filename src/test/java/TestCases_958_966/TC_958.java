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

import com.aventstack.extentreports.Status;

import Utility.BaseClass1;

public class TC_958 extends BaseClass1{
   
    @Test(priority = 1)
    public void login() throws InterruptedException {
    	test=extent.createTest("TC_958: User Profile");
        // Click on Log in
        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='loginform sigin_main']//input[@id='email']")).sendKeys("trademart02@yopmail.com");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("123456789");
        driver.findElement(By.xpath("//button[@id='submitLogin']")).click();
       
    }
    @Test(priority=2)
    public void personalinfo() {
    	WebElement fName=driver.findElement(By.xpath("//div[@class='col-md-10 col-sm-10 col-xs-12']//li[1]"));
    	
    	System.out.println(fName.getText());
    	test.log(Status.INFO,fName.getText() );
    	//Assert.assertEquals(fName.getText(), "First name :Sambhangi");
    	
    	WebElement lName=driver.findElement(By.xpath("//div[@class='col-md-10 col-sm-10 col-xs-12']//li[2]"));
    	System.out.println(lName.getText());
    	test.log(Status.INFO,lName.getText() );
    	//Assert.assertEquals(lName.getText(), "Last name :Ravi Teja");
    	
    	WebElement email=driver.findElement(By.xpath("//div[@class='col-md-10 col-sm-10 col-xs-12']//li[3]"));
    	System.out.println(email.getText());
    	test.log(Status.INFO,email.getText() );
    	//Assert.assertEquals(email.getText(), "Email :trademart02@yopmail.com");
    	
    	WebElement userType=driver.findElement(By.xpath("//div[@class='col-md-10 col-sm-10 col-xs-12']//li[4]"));
    	System.out.println(userType.getText());
    	test.log(Status.INFO,userType.getText() );
    	//Assert.assertEquals(userType.getText(), "User Type :Buyer-Seller");
    	
    	WebElement contact=driver.findElement(By.xpath("//div[@class='col-md-10 col-sm-10 col-xs-12']//li[5]"));
    	System.out.println(contact.getText());
    	test.log(Status.INFO,contact.getText() );
    	//Assert.assertEquals(contact.getText(), "Contact :+");
    	
    	
    	}
    
    @Test(priority=3)
    public void companyInfo() {
    	WebElement info=driver.findElement(By.xpath("//ul[@class='pers-info comp-info']"));
    	
    	System.out.println(info.getText());
    	
    }
    	
}
