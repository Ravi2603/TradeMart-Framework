package TestCases_71_92;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_82 extends BaseClass1{
	@Test	
	public void search() throws Throwable {
		test=extent.createTest("TC_82");
		driver.findElement(By.id("q")).sendKeys("Batteries");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btn btn-default btn_red']")).click();
	}
	
	
	
}
