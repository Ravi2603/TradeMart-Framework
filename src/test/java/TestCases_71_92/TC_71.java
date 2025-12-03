package TestCases_71_92;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utility.BaseClass1;

public class TC_71 extends BaseClass1
{
	
	@Test
	public void buynowLink(){
		test=extent.createTest("TC_71:Buy Now Link");
		driver.findElement(By.xpath("//a[@title='Buynow']")).click();
	}
	
}
