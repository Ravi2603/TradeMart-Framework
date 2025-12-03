package TestCases_106_126;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_106 extends BaseClass1{
	
	@Test	
	public void searchproduct() {
		test=extent.createTest("TC_106_Search Product");
        driver.findElement(By.xpath("//input[@id='q']")).sendKeys("Batteries");
        driver.findElement(By.xpath("//i[@class='fa fa-search']")).click();
	}

}
