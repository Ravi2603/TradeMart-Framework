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

public class TC_116 extends BaseClass1{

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
    public void Categorydropdown() throws InterruptedException {
    	test = extent.createTest("Category dropdown");

        
        // Category Section
        WebElement category = driver.findElement(By.xpath("//div[@id='headingTwo']//h4[@class='panel-title']"));
        category.click();
        Assert.assertTrue(category.getText().contains("Category"), "Category section not found!");
        WebElement catDropdown=driver.findElement(By.xpath("//select[@id='category']"));
        catDropdown.click();
        Select sc=new Select(catDropdown);
        sc.selectByValue("6");

    }


}
