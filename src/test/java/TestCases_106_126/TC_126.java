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

import Utility.BaseClass1;

public class TC_126 extends BaseClass1{


    @Test(priority = 1)
    public void submenu() throws InterruptedException {
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        Thread.sleep(2000);
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }
    
    @Test(priority = 2)
    public void Wishlist() {
    	test=extent.createTest("Wishlist");
    	driver.findElement(By.xpath("//a[normalize-space()='Mobile battery']")).click();
    	WebElement wishlist = driver.findElement(By.xpath("//i[contains(@class,'fa-2x')]"));
    	wishlist.click();
    	

    }

}
