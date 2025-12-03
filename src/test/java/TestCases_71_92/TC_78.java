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

public class TC_78 extends BaseClass1{

	@Test	
	public void twitter() {
		test=extent.createTest("TC_78:");
		driver.findElement(By.xpath("//a[@title='Twitter']")).click();
	}
	

}
