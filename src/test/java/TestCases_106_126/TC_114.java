package TestCases_106_126;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_114 extends BaseClass1{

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
	    public void pricerangeslider() throws InterruptedException {
	    	test = extent.createTest("Price Range Slider");
	    	
	        WebElement pricerange = driver.findElement(By.xpath("//div[@id='headingOne']//h4[@class='panel-title']"));
	        pricerange.click();
	        Assert.assertTrue(pricerange.getText().contains("Price Range"), "Price Range section not found!");
	      
	        WebElement beforesliding=driver.findElement(By.xpath("//input[@id='amount']"));
	        System.out.println(beforesliding.getText());
	        
	        Actions ac=new Actions(driver);
	        WebElement slider=driver.findElement(By.xpath("//div[@class='col-md-3 col-sm-4']//span[1]"));
	        ac.dragAndDropBy(slider, 20, 0).perform();
	        WebElement aftersliding=driver.findElement(By.xpath("//input[@id='amount']"));
	        System.out.println(aftersliding.getText());
	        
	    }


}
