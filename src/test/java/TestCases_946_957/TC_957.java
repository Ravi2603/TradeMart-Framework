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

public class TC_957 extends BaseClass1 {

    @Test(priority = 1)
    public void submenu() throws InterruptedException {
    	test=extent.createTest("TC_957: Favorite list");
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        Thread.sleep(2000);
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }
    
    @Test(priority = 2)
    public void favour() {
    	driver.findElement(By.xpath("//a[normalize-space()='Test']")).click();
    	WebElement favour = driver.findElement(By.xpath("//div[@class='col-md-12 newbuying-wrapper']//i[1]"));
    	favour.click();

    }
  
}
