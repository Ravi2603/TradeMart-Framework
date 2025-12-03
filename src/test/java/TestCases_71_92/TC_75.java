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

public class TC_75 extends BaseClass1{

	@Test	
	public void businessonline() {
		
		test=extent.createTest("TC_75: Business Online");
		driver.findElement(By.xpath("//a[normalize-space()='Business Online']")).click();		
	}


}
