package TestCases_106_126;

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

public class TC_125 extends BaseClass1{


    @Test(priority = 1)
    public void submenu() throws InterruptedException {
    	test=extent.createTest("SubMenu");
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        Thread.sleep(2000);
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }
    
    @Test(priority = 2)
    public void image() {
    	test=extent.createTest("Quantity Order");
    	driver.findElement(By.xpath("//a[normalize-space()='Mobile battery']")).click();
    	WebElement quantity = driver.findElement(By.xpath("//div[@class='col-md-12 trade-info']//p[1]"));
    	Assert.assertEquals(quantity.getText(), "Min. Order Quantity  :  50 Pieces");
    	test.log(Status.INFO,quantity.getText() );

    }



}
