package TestCases_958_966;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_962 extends BaseClass1{
	
    @Test(priority = 1)
    public void login() throws InterruptedException {
    	test=extent.createTest("TC_962: Manage Buying requirement");
        // Click on Log in
        driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='loginform sigin_main']//input[@id='email']")).sendKeys("trademart02@yopmail.com");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("123456789");
        driver.findElement(By.xpath("//button[@id='submitLogin']")).click();
       
    }
    @Test(priority=2)
    public void userprofile() {
    	WebElement view=driver.findElement(By.xpath("//a[normalize-space()='Manage Buying Requirements']"));
    	view.click();
    	WebElement dropdown=driver.findElement(By.xpath("//select[@id='statusFilter']"));
    	
    	Select sc =new Select(dropdown);
    	sc.selectByVisibleText("Open");

    	
    	
    }


}
