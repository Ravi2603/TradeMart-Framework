package TestCases_946_957;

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

public class TC_950 extends BaseClass1{
	
    @Test(priority = 1)
    public void submenu() throws InterruptedException {
    	test=extent.createTest("TC_950: Price");
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        Thread.sleep(2000);
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }
    
    @Test(priority = 2)
    public void image() {
    	driver.findElement(By.xpath("//a[normalize-space()='Test']")).click();
    	WebElement cLink = driver.findElement(By.xpath("//div[@class='container container_main']//li[4]"));
    	System.out.println(cLink.getText());
    	//Assert.assertEquals(cLink.getText(), "$10.00 -  $15.00");

    }
  


}
