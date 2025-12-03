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

public class TC_124 extends BaseClass1{


    @Test(priority = 1)
    public void submenu() throws InterruptedException {
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        Thread.sleep(2000);
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }
    
    @Test(priority = 2)
    public void image() {
    	test=extent.createTest("Category Product");
    	driver.findElement(By.xpath("//a[normalize-space()='Mobile battery']")).click();
    	WebElement cProduct = driver.findElement(By.xpath("//div[@class='col-md-12 product-config']//a[contains(text(),'Electrical components')]"));
    	Assert.assertEquals(cProduct.getText(), "Electrical components");
    	test.log(Status.INFO, cProduct.getText());

    }
   
}
