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

public class TC_113 extends BaseClass1 {

    @Test(priority = 1)
    public void submenu() throws InterruptedException {
    	test = extent.createTest("SubMenu");
        WebElement target = driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
        target.click();
        Thread.sleep(2000);
        WebElement target1 = driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
        target1.click();
    }

    @Test(priority = 2)
    public void pricerange() throws InterruptedException {
    	test = extent.createTest("Price Range");
        WebElement pricerange = driver.findElement(By.xpath("//div[@id='headingOne']//h4[@class='panel-title']"));
        pricerange.click();
        Assert.assertTrue(pricerange.getText().contains("Price Range"), "Price Range section not found!");
        test.log(Status.INFO,pricerange.getText() );
    }

}
