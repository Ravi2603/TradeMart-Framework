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

public class TC_115 extends BaseClass1{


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
    public void Category() throws InterruptedException {
    	test = extent.createTest("Category");
        Thread.sleep(3000); // Wait for page load
        
        // Price Range Section
        WebElement priceRange = driver.findElement(By.xpath("//div[@id='headingOne']//h4[@class='panel-title']"));
        priceRange.click();
        Assert.assertTrue(priceRange.getText().contains("Price Range"), "Price Range section not found!");
        
        // Category Section
        WebElement category = driver.findElement(By.xpath("//div[@id='headingTwo']//h4[@class='panel-title']"));
        category.click();
        Assert.assertTrue(category.getText().contains("Category"), "Category section not found!");
    }


}
