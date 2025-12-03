package TestCases_106_126;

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

public class TC_119 extends BaseClass1{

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
    public void filterSections() throws InterruptedException 
    {
    	test=extent.createTest("Filter Sections");
        
        // Category Section
        WebElement location = driver.findElement(By.xpath("//body[1]/div[1]/div[3]/div[1]/div[3]/div[2]/div[1]/form[1]/div[3]/div[1]"));
        location.click();
        Assert.assertTrue(location.getText().contains("Location"), "Location section not found!");
        
        WebElement country=driver.findElement(By.xpath("//select[@id='countryid']"));
        country.click();
        Select sc=new Select(country);
        sc.selectByValue("8");
    }

}
