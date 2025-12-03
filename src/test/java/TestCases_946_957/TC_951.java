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

import com.aventstack.extentreports.Status;

import Utility.BaseClass1;

public class TC_951 extends BaseClass1{

    @Test(priority = 1)
    public void submenu() throws InterruptedException {
    	test=extent.createTest("TC_941: Trade Information");
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }
    
    @Test(priority = 2)
    public void information() {
    	driver.findElement(By.xpath("//a[normalize-space()='Test']")).click();
    	WebElement header = driver.findElement(By.xpath("//h4[normalize-space()='Trade Information']"));
    	Assert.assertEquals(header.getText(), "Trade Information");
    	test.log(Status.INFO, header.getText());
    	
    	WebElement ordQuantity = driver.findElement(By.xpath("//div[@class='col-md-12 trade-info']//p[1]"));
    	Assert.assertEquals(ordQuantity.getText(), "Min. Order Quantity  :  5 Pieces");
    	test.log(Status.INFO, ordQuantity.getText());
    	
    	WebElement supplierAbility = driver.findElement(By.xpath("//div[@class='col-md-12 trade-info']//p[2]"));
    	Assert.assertEquals(supplierAbility.getText(), "Supplier Ability (Per Month)  :  12 Pieces");
    	test.log(Status.INFO, supplierAbility.getText());
    	
    	WebElement EDT = driver.findElement(By.xpath("//div[@class='col-md-12 trade-info']//p[3]"));
    	Assert.assertEquals(EDT.getText(), "Estimated Delivery Time  :  5 Days");
    	test.log(Status.INFO, EDT.getText());

    }



}
