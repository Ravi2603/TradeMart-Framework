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

public class TC_107 extends BaseClass1{
			
			@Test	
			public void pricedropdown() {
				test=extent.createTest("Price Dropdown");
				
				WebElement target= driver.findElement(By.xpath("//a[normalize-space()='Electrical components']"));
				target.click();
				WebElement target1=driver.findElement(By.xpath("//a[normalize-space()='Batteries']"));
				target1.click();
				driver.findElement(By.xpath("//select[@id='psort']")).click();
			}

}
