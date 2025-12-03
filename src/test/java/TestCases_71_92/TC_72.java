package TestCases_71_92;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_72 extends BaseClass1
{
	
	
	@Test	
	public void about() {
		test=extent.createTest("TC_72:");
		driver.findElement(By.xpath("//a[@title='About']")).click();		
	}
	

}
